package com.maxall.algeon;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.GoogleAuthProvider;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.DatabaseReference;
import com.maxall.algeon.R;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class P2 extends AppCompatActivity {

    private static final String TAG = "P2";
    private TextView registro, login;
    private GoogleSignInClient mGoogleSignInClient;
    private FirebaseAuth mAuth;
    private ActivityResultLauncher<Intent> googleSignInLauncher;
    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.p2);

        registro = findViewById(R.id.alco1);
        login = findViewById(R.id.alco2);

        FirebaseApp.initializeApp(this);
        mAuth = FirebaseAuth.getInstance();

        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(getString(R.string.default_web_client_id))
                .requestEmail()
                .build();

        mGoogleSignInClient = GoogleSignIn.getClient(this, gso);

        googleSignInLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        try {
                            GoogleSignInAccount account = GoogleSignIn.getSignedInAccountFromIntent(result.getData())
                                    .getResult(ApiException.class);
                            if (account != null) {
                                checkIfUserExists(account);
                            }
                        } catch (ApiException e) {
                            Log.e(TAG, "Google sign in failed", e);
                            Toast.makeText(this, "Error al iniciar sesión con Google: " + e.getStatusCode(), Toast.LENGTH_LONG).show();
                        }
                    } else {
                        Toast.makeText(this, "Cancelado o sin datos de Google", Toast.LENGTH_SHORT).show();
                    }
                }
        );

        registro.setOnClickListener(v -> signInWithGoogle());
        login.setOnClickListener(v -> signInWithGoogle());
    }

    private void signInWithGoogle() {
        Intent signInIntent = mGoogleSignInClient.getSignInIntent();
        googleSignInLauncher.launch(signInIntent);
    }

    private void checkIfUserExists(GoogleSignInAccount account) {
        final String correo = account.getEmail();
        if (correo == null) {
            Toast.makeText(this, "No se pudo obtener el correo de Google", Toast.LENGTH_SHORT).show();
            return;
        }
        final String correoKey = correo.replace("@", ";").replace(".", ",");

        FirebaseDatabase.getInstance("https://algeon-75777-default-rtdb.firebaseio.com/")
                .getReference("Usuarios").child(correoKey)
                .get().addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        DataSnapshot snapshot = task.getResult();
                        if (snapshot.exists()) {
                            // Usuario ya existe, solo login
                            firebaseAuthWithGoogle(account, true);
                        } else {
                            // Usuario nuevo, solicitar datos
                            fetchAndConvertPhoto(account);
                        }
                    } else {
                        Toast.makeText(this, "Error al verificar usuario", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void fetchAndConvertPhoto(GoogleSignInAccount account) {
        final String nombre = account.getDisplayName();
        final String correo = (account.getEmail() != null) ? account.getEmail() : "sin_correo";
        String fotoUrl = (account.getPhotoUrl() != null) ? account.getPhotoUrl().toString() : null;

        if (fotoUrl != null) {
            new ConvertPhotoTask(base64 -> solicitarDatosExtra(nombre, correo, base64)).execute(fotoUrl);
        } else {
            solicitarDatosExtra(nombre, correo, ""); // No tiene foto
        }
    }

    private static class ConvertPhotoTask extends AsyncTask<String, Void, String> {
        interface Callback { void onResult(String base64); }
        private final Callback callback;

        ConvertPhotoTask(Callback callback) { this.callback = callback; }

        @Override
        protected String doInBackground(String... urls) {
            try {
                URL url = new URL(urls[0]);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setDoInput(true);
                connection.connect();
                InputStream input = connection.getInputStream();
                Bitmap original = BitmapFactory.decodeStream(input);
                Bitmap resized = Bitmap.createScaledBitmap(original, 500, 500, true);
                java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
                resized.compress(Bitmap.CompressFormat.JPEG, 90, baos);
                return Base64.encodeToString(baos.toByteArray(), Base64.DEFAULT);
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }

        @Override
        protected void onPostExecute(String base64) { callback.onResult(base64); }
    }

    private void firebaseAuthWithGoogle(GoogleSignInAccount acct, boolean isExistingUser) {
        AuthCredential credential = GoogleAuthProvider.getCredential(acct.getIdToken(), null);
        mAuth.signInWithCredential(credential)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        if (isExistingUser) {
                            Toast.makeText(this, "Login exitoso", Toast.LENGTH_SHORT).show();
                            goToP4();
                        }
                    } else {
                        Log.e(TAG, "Fallo autenticación Firebase", task.getException());
                        Toast.makeText(this, "Fallo en la autenticación de Firebase", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void solicitarDatosExtra(final String nombre, final String correo, final String fotoBase64) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Selecciona tu profesión")
                .setItems(new String[]{"Docente", "Estudiante"}, (dialog, which) -> {
                    String profesion = (which == 0) ? "Docente" : "Estudiante";
                    dialog.dismiss();
                    mostrarPlan(nombre, correo, fotoBase64, profesion);
                });
        builder.show();
    }

    private void mostrarPlan(final String nombre, final String correo, final String fotoBase64, final String profesion) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Selecciona tu plan")
                .setItems(new String[]{"Gratis", "Platino", "Premium"}, (dialog, which) -> {
                    String plan = (which == 0) ? "Gratis" : (which == 1) ? "Platino" : "Premium";
                    dialog.dismiss();
                    solicitarEdad(nombre, correo, fotoBase64, profesion, plan);
                });
        builder.show();
    }

    private void solicitarEdad(final String nombre, final String correo, final String fotoBase64, final String profesion, final String plan) {
        EditText inputEdad = new EditText(this);
        inputEdad.setHint("Ingresa tu edad");

        new AlertDialog.Builder(this)
                .setTitle("Edad del usuario")
                .setView(inputEdad)
                .setPositiveButton("Guardar", (dialog, which) -> {
                    String edad = inputEdad.getText().toString().trim();
                    guardarEnFirebase(nombre, correo, fotoBase64, profesion, plan, edad);
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void guardarEnFirebase(String nombre, String correo, String fotoBase64, String profesion, String plan, String edad) {
        final String correoKey = correo.replace("@", ";").replace(".", ",");

        FirebaseDatabase database = FirebaseDatabase.getInstance("https://algeon-75777-default-rtdb.firebaseio.com/");
        DatabaseReference ref = database.getReference("Usuarios").child(correoKey);

        Map<String, Object> datos = new HashMap<>();
        datos.put("Contraseña", "USUARIODEGOOGLE");
        datos.put("Nombre", nombre);
        datos.put("Personalidad", "0");
        datos.put("Foto del perfil", fotoBase64);
        datos.put("Monedas", "0");
        datos.put("Mascota", "sinprocesar");
        datos.put("Profesion", profesion);
        datos.put("Edad", edad);
        datos.put("Planes", plan);

        ref.setValue(datos)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Usuario registrado correctamente", Toast.LENGTH_SHORT).show();
                    goToP4();
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Error al guardar datos: " + e.getMessage(), Toast.LENGTH_LONG).show());
    }

    private void goToP4() {
        // Guardar en SharedPreferences que el usuario ya se ha logueado
        sharedPreferences = getSharedPreferences("AlgeonPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("loggedIn", true);
        editor.apply();

        // Ir a P4
        Intent intent = new Intent(P2.this, P4.class);
        startActivity(intent);
        finish();
    }

}
