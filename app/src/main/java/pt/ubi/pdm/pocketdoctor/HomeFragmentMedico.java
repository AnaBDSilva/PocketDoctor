package pt.ubi.pdm.pocketdoctor;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

public class HomeFragmentMedico extends Fragment {

    private static final String ARG_USER_ID = "user_id01";
    private String userId;
    TextView TVinicio;
    Button ButHoje;
    Button ButSemana;
}