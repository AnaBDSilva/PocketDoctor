package pt.ubi.pdm.pocketdoctor.utilizador;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

import pt.ubi.pdm.pocketdoctor.hospital.Especialidades;
import pt.ubi.pdm.pocketdoctor.hospital.Hospital;
import pt.ubi.pdm.pocketdoctor.R;

public class MainActivity extends AppCompatActivity {

    private Button btnIrParaLogin;
    private Button btnIrParaRegisto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

//      enviarHospitaisParaFirestore();
//        enviarEspecialidadesParaFirestore();

        btnIrParaRegisto = findViewById(R.id.btnIrParaRegisto);
        btnIrParaLogin = findViewById(R.id.btnIrParaLogin);

        btnIrParaRegisto.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegistoActivity.class);
            startActivity(intent);
        });

        btnIrParaLogin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
        });
    }


    private void enviarHospitaisParaFirestore() {

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        HashMap<String, Hospital> data = new HashMap<>();

        //Hospitais Públicos principais de cada distrito
        data.put("h_aveiro_01", new Hospital(
                "h_aveiro_01",
                "ULS da Região de Aveiro - Hospital Infante D. Pedro",
                "Aveiro", "Aveiro",
                "Av. Artur Ravara, Aveiro",
                "3810-164",
                true, false,
                "+351 234 378 300"));

        data.put("h_beja_01", new Hospital(
                "h_beja_01",
                "ULS do Baixo Alentejo - Hospital José Joaquim Fernandes",
                "Beja", "Beja",
                "Rua Dr. António Fernando Covas Lima, Beja",
                "7800-309",
                true, false,
                "+351 284 314 200"));

        data.put("h_braga_01", new Hospital(
                "h_braga_01",
                "Hospital de Braga, E.P.E.",
                "Braga", "Braga",
                "Sete Fontes, São Victor",
                "4710-243",
                true, false,
                "+351 253 104 000"));

        data.put("h_braganca_01", new Hospital(
                "h_braganca_01",
                "ULS do Nordeste - Unidade Hospitalar de Bragança",
                "Bragança", "Bragança",
                "Av. Abade Baçal, Bragança",
                "5301-852",
                true, false,
                "+351 273 310 100"));

        data.put("h_castelo_branco_01", new Hospital(
                "h_cb_01",
                "ULS de Castelo Branco - Hospital Amato Lusitano",
                "Castelo Branco", "Castelo Branco",
                "Av. Pedro Álvares Cabral",
                "6000-085",
                true, false,
                "+351 272 000 000"));

        data.put("h_coimbra_01", new Hospital(
                "h_coimbra_01",
                "CHUC - Hospitais da Universidade de Coimbra",
                "Coimbra", "Coimbra",
                "Praceta Mota Pinto",
                "3000-075",
                true, false,
                "+351 239 400 400"));

        data.put("h_evora_01", new Hospital(
                "h_evora_01",
                "ULS do Alentejo Central - Hospital do Espírito Santo",
                "Évora", "Évora",
                "Largo Senhor da Pobreza",
                "7000-811",
                true, false,
                "+351 266 740 100"));

        data.put("h_faro_01", new Hospital(
                "h_faro_01",
                "CHUA - Hospital de Faro",
                "Faro", "Faro",
                "Rua Leão Penedo",
                "8000-386",
                true, false,
                "+351 289 891 100"));

        data.put("h_guarda_01", new Hospital(
                "h_guarda_01",
                "ULS da Guarda - Hospital Sousa Martins",
                "Guarda", "Guarda",
                "Av. Rainha D. Amélia",
                "6300-035",
                true, false,
                "+351 271 210 200"));

        data.put("h_leiria_01", new Hospital(
                "h_leiria_01",
                "Centro Hospitalar de Leiria - Hospital de Santo André",
                "Leiria", "Leiria",
                "R. das Olhalvas",
                "2410-197",
                true, false,
                "+351 244 817 000"));

        data.put("h_lisboa_01", new Hospital(
                "h_lisboa_01",
                "CHULN - Hospital de Santa Maria",
                "Lisboa", "Lisboa",
                "Av. Professor Egas Moniz",
                "1649-035",
                true, false,
                "+351 217 930 200"));

        data.put("h_portalegre_01", new Hospital(
                "h_portalegre_01",
                "ULS do Norte Alentejano - Hospital Dr. Destino Marques",
                "Portalegre", "Portalegre",
                "R. de Santo António",
                "7301-853",
                true, false,
                "+351 245 330 200"));

        data.put("h_porto_01", new Hospital(
                "h_porto_01",
                "Centro Hospitalar Universitário de São João, E.P.E.",
                "Porto", "Porto",
                "Alameda Prof. Hernâni Monteiro",
                "4200-319",
                true, false,
                "+351 225 512 100"));

        data.put("h_santarem_01", new Hospital(
                "h_santarem_01",
                "Hospital Distrital de Santarém, E.P.E.",
                "Santarém", "Santarém",
                "Av. Bernardo Santareno",
                "2005-177",
                true, false,
                "+351 243 300 200"));

        data.put("h_setubal_01", new Hospital(
                "h_setubal_01",
                "Hospital de Setúbal - Hospital de São Bernardo",
                "Setúbal", "Setúbal",
                "Rua Camilo Castelo Branco",
                "2910-446",
                true, false,
                "+351 265 529 000"));

        data.put("h_viana_01", new Hospital(
                "h_viana_01",
                "ULS do Alto Minho - Hospital de Santa Luzia",
                "Viana do Castelo", "Viana do Castelo",
                "Estrada de Santa Luzia",
                "4901-858",
                true, false,
                "+351 258 800 200"));

        data.put("h_vilareal_01", new Hospital(
                "h_vilareal_01",
                "ULS de Trás-os-Montes e Alto Douro - Hospital de Vila Real",
                "Vila Real", "Vila Real",
                "Av. da Noruega",
                "5000-508",
                true, false,
                "+351 259 320 000"));

        data.put("h_viseu_01", new Hospital(
                "h_viseu_01",
                "ULS de Viseu Dão-Lafões - Hospital São Teotónio",
                "Viseu", "Viseu",
                "Av. Rei D. Duarte",
                "3504-509",
                true, false,
                "+351 232 420 500"));


        //Hospitais CUF
        data.put("cuf_arrifana_penafiel", new Hospital(
                "cuf_arrifana_penafiel",
                "Hospital CUF Arrifana de Sousa – Penafiel",
                "Porto", "Penafiel",
                "Rua Fonte do Carvalho, 4560-466",
                "4560-466",
                true, true,
                "+351 255 249 500"));

        data.put("cuf_cascais", new Hospital(
                "cuf_cascais",
                "Hospital CUF Cascais",
                "Lisboa", "Cascais",
                "Av. do Forte, nº 3, Edifício Suécia III",
                "2790-073",
                true, true,
                "+351 211 141 400"));

        data.put("cuf_coimbra", new Hospital(
                "cuf_coimbra",
                "Hospital CUF Coimbra",
                "Coimbra", "Coimbra",
                "Rua Camilo Pessanha, nº 1",
                "3000-600",
                true, true,
                "+351 239 700 720"));

        data.put("cuf_descobertas", new Hospital(
                "cuf_descobertas",
                "Hospital CUF Descobertas – Lisboa",
                "Lisboa", "Lisboa",
                "Rua Mário Botas, Parque das Nações",
                "1990-005",
                true, true,
                "+351 210 025 200"));

        data.put("cuf_porto", new Hospital(
                "cuf_porto",
                "Hospital CUF Porto",
                "Porto", "Porto",
                "Estrada Exterior da Circunvalação, Km 17",
                "4100-180",
                true, true,
                "+351 220 039 000"));

        data.put("cuf_santarem", new Hospital(
                "cuf_santarem",
                "Hospital CUF Santarém",
                "Santarém", "Santarém",
                "Rua Nova, Santarém",
                "2005-321",
                true, true,
                "+351 243 240 240"));

        data.put("cuf_sintra", new Hospital(
                "cuf_sintra",
                "Hospital CUF Sintra",
                "Lisboa", "Sintra",
                "Av. Raul Solnado 8 e 8A",
                "2710-204",
                true, true,
                "+351 211 144 850"));

        data.put("cuf_tejo", new Hospital(
                "cuf_tejo",
                "Hospital CUF Tejo – Lisboa",
                "Lisboa", "Lisboa",
                "Av. José de Manuel de Mello, nº 171",
                "1350-352",
                true, true,
                "+351 213 926 100"));

        data.put("cuf_torres_vedras", new Hospital(
                "cuf_torres_vedras",
                "Hospital CUF Torres Vedras",
                "Lisboa", "Torres Vedras",
                "Rua João Carlos Júnior, 5",
                "2560-253",
                true, true,
                "+351 261 008 000"));

        data.put("cuf_trindade_porto", new Hospital(
                "cuf_trindade_porto",
                "Hospital CUF Trindade",
                "Porto", "Porto",
                "Zona da Trindade",
                "",
                true, true,
                "+351 222 075 900"));

        data.put("cuf_viseu", new Hospital(
                "cuf_viseu",
                "Hospital CUF Viseu",
                "Viseu", "Viseu",
                "Rua do Belo Horizonte, nº 12 e 14",
                "3500-612",
                true, true,
                "+351 232 071 111"));


        //Hospitais da Luz
        data.put("luz_lisboa", new Hospital(
                "luz_lisboa",
                "Hospital da Luz Lisboa",
                "Lisboa", "Lisboa",
                "Avenida Lusíada, 100",
                "1500-650",
                true, true,
                "+351 217 104 400"));

        data.put("luz_arrabida", new Hospital(
                "luz_arrabida",
                "Hospital da Luz Arrábida",
                "Porto", "Vila Nova de Gaia",
                "PCT de Henrique Moreira 150, 4400-346 Vila Nova de Gaia",
                "4400-346",
                true, true,
                "+351 217 104 400"));

        data.put("luz_aveiro", new Hospital(
                "luz_aveiro",
                "Hospital da Luz Aveiro",
                "Aveiro", "Aveiro",
                "Rua do Brasil 21, Aveiro",
                "3800-009",
                true, true,
                "+351 217 104 400"));

        data.put("luz_coimbra", new Hospital(
                "luz_coimbra",
                "Hospital da Luz Coimbra",
                "Coimbra", "Coimbra",
                "Praceta Professor Robalo Cordeiro",
                "3020-479",
                true, true,
                "+351 217 104 400"));

        data.put("luz_funchal", new Hospital(
                "luz_funchal",
                "Hospital da Luz Funchal",
                "Madeira", "Funchal",
                "Funchal, ilha da Madeira",
                "",
                true, true,
                "+351 217 104 400"));

        data.put("luz_guimaraes", new Hospital(
                "luz_guimaraes",
                "Hospital da Luz Guimarães",
                "Braga", "Guimarães",
                "Alameda dos Desportos Santiago de Candoso",
                "4835-235",
                true, true,
                "+351 217 104 400"));

        data.put("luz_oeiras", new Hospital(
                "luz_oeiras",
                "Hospital da Luz Oeiras",
                "Lisboa", "Oeiras",
                "Oeiras (morada a confirmar)",
                "",
                true, true,
                "+351 217 104 400"));

        data.put("luz_povoa", new Hospital(
                "luz_povoa",
                "Hospital da Luz Póvoa de Varzim",
                "Porto", "Póvoa de Varzim",
                "R. de Dom Manuel I 183",
                "4490-592",
                true, true,
                "+351 217 104 400"));

        data.put("luz_setubal", new Hospital(
                "luz_setubal",
                "Hospital da Luz Setúbal",
                "Setúbal", "Setúbal",
                "EN10 km 37",
                "2900-722",
                true, true,
                "+351 217 104 400"));

        data.put("luz_vilareal", new Hospital(
                "luz_vilareal",
                "Hospital da Luz Vila Real",
                "Vila Real", "Vila Real",
                "Morada não indicada",
                "",
                true, true,
                "+351 217 104 400"));

        
        for (String key : data.keySet()) {
            db.collection("Hospital")
                    .document(key)
                    .set(data.get(key))
                    .addOnSuccessListener(a -> Log.d("FIRESTORE", key + " -> OK"))
                    .addOnFailureListener(e -> Log.e("FIRESTORE", key + " -> ERROR", e));
        }

        Toast.makeText(this, "Hospitais enviados para Firestore!", Toast.LENGTH_LONG).show();
    }


    public void enviarEspecialidadesParaFirestore() {
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        Map<String, Especialidades> data = new HashMap<>();

        data.put("cardiologia", new Especialidades("cardiologia", "Cardiologia"));
        data.put("dermatologia", new Especialidades("dermatologia", "Dermatologia"));
        data.put("endocrinologia", new Especialidades("endocrinologia", "Endocrinologia"));
        data.put("ginecologia", new Especialidades("ginecologia", "Ginecologia"));
        data.put("neurologia", new Especialidades("neurologia", "Neurologia"));
        data.put("oftalmologia", new Especialidades("oftalmologia", "Oftalmologia"));
        data.put("ortopedia", new Especialidades("ortopedia", "Ortopedia"));
        data.put("pediatria", new Especialidades("pediatria", "Pediatria"));
        data.put("psiquiatria", new Especialidades("psiquiatria", "Psiquiatria"));
        data.put("urologia", new Especialidades("urologia", "Urologia"));

        for (String key : data.keySet()) {
            db.collection("Especialidades")
                    .document(key)
                    .set(data.get(key))
                    .addOnSuccessListener(a -> Log.d("FIRESTORE", key + " -> OK"))
                    .addOnFailureListener(e -> Log.e("FIRESTORE", key + " -> ERROR", e));
        }

        Toast.makeText(this, "Especialidades enviadas para Firestore!", Toast.LENGTH_LONG).show();
    }

}
