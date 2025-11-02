package pt.ubi.pdm.pocketdoctor;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {

    private Button btnIrParaLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnIrParaRegisto = findViewById(R.id.btnIrParaRegisto);
        btnIrParaLogin=findViewById(R.id.btnIrParaLogin);




        btnIrParaRegisto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, RegistoActivity.class);
                startActivity(intent);
            }
        });

        btnIrParaLogin.setOnClickListener(v -> {
            Intent intent= new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
        });


    }
}