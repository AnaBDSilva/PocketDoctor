package pt.ubi.pdm.pocketdoctor.utilizador;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import pt.ubi.pdm.pocketdoctor.Horario;
import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.utilizador.autenticação.LoginActivity;
import pt.ubi.pdm.pocketdoctor.utilizador.autenticação.RegistoActivity;
import pt.ubi.pdm.pocketdoctor.utilizador.classes.Medico;

public class MainActivity extends AppCompatActivity {

    private Button btnIrParaLogin;
    private Button btnIrParaRegisto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //enviarHospitaisParaFirestore();
//     enviarEspecialidadesParaFirestore();
        //enviarTudo();
        //carregarIconesEspecialidades();
        //enviarMedicosParaFirestore();

        FirebaseAuth auth = FirebaseAuth.getInstance();
        if(auth.getCurrentUser() != null){
            // ---------- SHARED PREFERENCES ----------
            SharedPreferences prefs = getSharedPreferences("USER_DATA", Context.MODE_PRIVATE);

            String tipoUser = prefs.getString("tipo", "NONE"); // default PACIENTE

            Intent intent;

            if(tipoUser.equals("PACIENTE")){
                intent = new Intent(MainActivity.this, MenuPacienteActivity.class);
            }else if(tipoUser.equals("MEDICO")){
                intent = new Intent(MainActivity.this, MenuMedicoActivity.class);
            }else{
                Toast.makeText(MainActivity.this, "NOT A PATIENT, NOT A DOCTOR", Toast.LENGTH_SHORT);
                return;
            }

            startActivity(intent);
            finish();
        }

        btnIrParaRegisto = findViewById(R.id.btnIrParaRegisto);
        btnIrParaLogin = findViewById(R.id.btnIrParaLogin);

        btnIrParaRegisto.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegistoActivity.class);
            startActivity(intent);
            finish();
        });

        btnIrParaLogin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }


    /*private void enviarHospitaisParaFirestore() {

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        HashMap<String, Hospital> data = new HashMap<>();

        //Hospitais Públicos principais de cada distrito
        data.put("h_aveiro_01", new Hospital(
                "h_aveiro_01",
                "ULS da Região de Aveiro - Hospital Infante D. Pedro",
                "Aveiro", "Aveiro",
                "Av. Artur Ravara, Aveiro",
                "3810-164",
                40.63420955484137,
                -8.654714842259553,
                true, false,
                "+351 234 378 300"));

        data.put("h_beja_01", new Hospital(
                "h_beja_01",
                "ULS do Baixo Alentejo - Hospital José Joaquim Fernandes",
                "Beja", "Beja",
                "Rua Dr. António Fernando Covas Lima, Beja",
                "7800-309",
                38.01434001430276,
                -7.869765828788967,
                true, false,
                "+351 284 314 200"));

        data.put("h_braga_01", new Hospital(
                "h_braga_01",
                "Hospital de Braga, E.P.E.",
                "Braga", "Braga",
                "Sete Fontes, São Victor",
                "4710-243",
                41.568102231597116,
                -8.399054515289839,
                true, false,
                "+351 253 104 000"));

        data.put("h_braganca_01", new Hospital(
                "h_braganca_01",
                "ULS do Nordeste - Unidade Hospitalar de Bragança",
                "Bragança", "Bragança",
                "Av. Abade Baçal, Bragança",
                "5301-852",
                41.802584048891035,
                -6.767716228782916,
                true, false,
                "+351 273 310 100"));

        data.put("h_castelo_branco_01", new Hospital(
                "h_castelo_branco_01",
                "ULS de Castelo Branco - Hospital Amato Lusitano",
                "Castelo Branco", "Castelo Branco",
                "Av. Pedro Álvares Cabral",
                "6000-085",
                39.82269600196613,
                -7.499940844113866,
                true, false,
                "+351 272 000 000"));

        data.put("h_coimbra_01", new Hospital(
                "h_coimbra_01",
                "CHUC - Hospitais da Universidade de Coimbra",
                "Coimbra", "Coimbra",
                "Praceta Mota Pinto",
                "3000-075",
                40.22102193432095,
                -8.412853842288653,
                true, false,
                "+351 239 400 400"));

        data.put("h_evora_01", new Hospital(
                "h_evora_01",
                "ULS do Alentejo Central - Hospital do Espírito Santo",
                "Évora", "Évora",
                "Largo Senhor da Pobreza",
                "7000-811",
                38.56891515735268,
                -7.902899511609669,
                true, false,
                "+351 266 740 100"));

        data.put("h_faro_01", new Hospital(
                "h_faro_01",
                "CHUA - Hospital de Faro",
                "Faro", "Faro",
                "Rua Leão Penedo",
                "8000-386",
                37.02486593791164,
                -7.928920313456391,
                true, false,
                "+351 289 891 100"));

        data.put("h_guarda_01", new Hospital(
                "h_guarda_01",
                "ULS da Guarda - Hospital Sousa Martins",
                "Guarda", "Guarda",
                "Av. Rainha D. Amélia",
                "6300-035",
                40.53118716223163,
                -7.27660155760820,
                true, false,
                "+351 271 210 200"));

        data.put("h_leiria_01", new Hospital(
                "h_leiria_01",
                "Centro Hospitalar de Leiria - Hospital de Santo André",
                "Leiria", "Leiria",
                "R. das Olhalvas",
                "2410-197",
                39.74347749137227,
                -8.794303444134426,
                true, false,
                "+351 244 817 000"));

        data.put("h_lisboa_01", new Hospital(
                "h_lisboa_01",
                "CHULN - Hospital de Santa Maria",
                "Lisboa", "Lisboa",
                "Av. Professor Egas Moniz",
                "1649-035",
                38.748623983342654,
                -9.160570955753608,
                true, false,
                "+351 217 930 200"));

        data.put("h_portalegre_01", new Hospital(
                "h_portalegre_01",
                "ULS do Norte Alentejano - Hospital Dr. Destino Marques",
                "Portalegre", "Portalegre",
                "R. de Santo António",
                "7301-853",
                39.33166207798639,
                -7.445117482074526,
                true, false,
                "+351 245 330 200"));

        data.put("h_porto_01", new Hospital(
                "h_porto_01",
                "Centro Hospitalar Universitário de São João, E.P.E.",
                "Porto", "Porto",
                "Alameda Prof. Hernâni Monteiro",
                "4200-319",
                41.18165832208101,
                -8.601002899935468,
                true, false,
                "+351 225 512 100"));

        data.put("h_santarem_01", new Hospital(
                "h_santarem_01",
                "Hospital Distrital de Santarém, E.P.E.",
                "Santarém", "Santarém",
                "Av. Bernardo Santareno",
                "2005-177",
                39.241195078289856,
                -8.696885642273468,
                true, false,
                "+351 243 300 200"));

        data.put("h_setubal_01", new Hospital(
                "h_setubal_01",
                "Hospital de Setúbal - Hospital de São Bernardo",
                "Setúbal", "Setúbal",
                "Rua Camilo Castelo Branco",
                "2910-446",
                38.53088160677347,
                -8.880612293714735,
                true, false,
                "+351 265 529 000"));

        data.put("h_viana_01", new Hospital(
                "h_viana_01",
                "ULS do Alto Minho - Hospital de Santa Luzia",
                "Viana do Castelo", "Viana do Castelo",
                "Estrada de Santa Luzia",
                "4901-858",
                41.69755129367798,
                -8.832517186458514,
                true, false,
                "+351 258 800 200"));

        data.put("h_vilareal_01", new Hospital(
                "h_vilareal_01",
                "ULS de Trás-os-Montes e Alto Douro - Hospital de Vila Real",
                "Vila Real", "Vila Real",
                "Av. da Noruega",
                "5000-508",
                41.310935153035835,
                -7.759963853705399,
                true, false,
                "+351 259 320 000"));

        data.put("h_viseu_01", new Hospital(
                "h_viseu_01",
                "ULS de Viseu Dão-Lafões - Hospital São Teotónio",
                "Viseu", "Viseu",
                "Av. Rei D. Duarte",
                "3504-509",
                40.65056887898402,
                -7.905674171130408,
                true, false,
                "+351 232 420 500"));


        data.put("h_covilha_01", new Hospital(
                "h_covilha_01",
                "Hospital Pêro da Covilhã",
                "Covilhã", "Castelo Branco",
                "Alameda Pêro da Covilhã",
                "6200-251",
                40.2659803801761,
                -7.492390291502459,
                true, false,
                "+351 275 330 000"
        ));

        data.put("h_das_beiras_01", new Hospital(
                "h_das_beiras_01",
                "Hospital Privado das Beiras",
                "Covilhã", "Castelo Branco",
                "Rua Diamantino Alves da Costa, 4",
                "6200-803",
                40.27841344781696,
                -7.494392464448328,
                false, true,
                "+351 275 240 952"
        ));


        data.put("h_abrantes_01", new Hospital(
                "h_abrantes_01",
                "Hospital de Abrantes",
                "Abrantes", "Santarem",
                "Largo Eng. Bioucas",
                "2200-202",
                39.45628300924607,
                -8.199072230645458,
                true, false,
                "+351 241 360 700"
        ));


        data.put("h_portimao_01", new Hospital(
                "h_portimao_01",
                "Hospital de Portimão",
                "Portimão", "Faro",
                "R. Dr. Sousa Martins",
                "8500-338",
                37.15562056828397,
                -8.539477813444371,
                true, false,
                "+351 282 450 300"
        ));



        //Hospitais CUF
        data.put("cuf_arrifana_penafiel", new Hospital(
                "cuf_arrifana_penafiel",
                "Hospital CUF Arrifana de Sousa – Penafiel",
                "Penafiel", "Porto",
                "Rua Fonte do Carvalho, 4560-466",
                "4560-466",
                41.20880521493903,
                -8.284964245403954,
                true, true,
                "+351 255 249 500"));

        data.put("cuf_cascais", new Hospital(
                "cuf_cascais",
                "Hospital CUF Cascais",
                "Cascais", "Lisboa",
                "Av. do Forte, nº 3, Edifício Suécia III",
                "2790-073",
                38.709068617420435,
                -9.43220658968566,
                true, true,
                "+351 211 141 400"));

        data.put("cuf_coimbra", new Hospital(
                "cuf_coimbra",
                "Hospital CUF Coimbra",
                "Coimbra", "Coimbra",
                "Rua Camilo Pessanha, nº 1",
                "3000-600",
                40.222942119280646,
                -8.415617249231389,
                true, true,
                "+351 239 700 720"));

        data.put("cuf_descobertas", new Hospital(
                "cuf_descobertas",
                "Hospital CUF Descobertas – Lisboa",
                "Lisboa", "Lisboa",
                "Rua Mário Botas, Parque das Nações",
                "1990-005",
                38.75838304679016,
                -9.09949690311105,
                true, true,
                "+351 210 025 200"));

        data.put("cuf_porto", new Hospital(
                "cuf_porto",
                "Hospital CUF Porto",
                "Porto", "Porto",
                "Estrada Exterior da Circunvalação, Km 17",
                "4100-180",
                41.17643538252609,
                -8.669187784061899,
                true, true,
                "+351 220 039 000"));

        data.put("cuf_santarem", new Hospital(
                "cuf_santarem",
                "Hospital CUF Santarém",
                "Santarem", "Santarem",
                "Rua Nova, Santarém",
                "2005-321",
                39.242558893690564,
                -8.703679784622224,
                true, true,
                "+351 243 240 240"));


        data.put("cuf_tejo", new Hospital(
                "cuf_tejo",
                "Hospital CUF Tejo – Lisboa",
                "Lisboa", "Lisboa",
                "Av. José de Manuel de Mello, nº 171",
                "1350-352",
                38.703776353540185,
                -9.172458071119651,
                true, true,
                "+351 213 926 100"));

        data.put("cuf_torres_vedras", new Hospital(
                "cuf_torres_vedras",
                "Hospital CUF Torres Vedras",
                "Torres Vedras", "Lisboa",
                "Rua João Carlos Júnior, 5",
                "2560-253",
                39.08040828270612,
                -9.2586536319334,
                true, true,
                "+351 261 008 000"));


        data.put("cuf_viseu", new Hospital(
                "cuf_viseu",
                "Hospital CUF Viseu",
                "Viseu", "Viseu",
                "Rua do Belo Horizonte, nº 12 e 14",
                "3500-612",
                40.645424092537006,
                -7.911339742292768,
                true, true,
                "+351 232 071 111"));


        //Hospitais da Luz
        data.put("luz_lisboa", new Hospital(
                "luz_lisboa",
                "Hospital da Luz Lisboa",
                "Lisboa", "Lisboa",
                "Avenida Lusíada, 100",
                "1500-650",
                38.75643767718448,
                -9.192507861768675,
                true, true,
                "+351 217 104 400"));

        data.put("luz_arrabida", new Hospital(
                "luz_arrabida",
                "Hospital da Luz Arrábida",
                "Vila Nova de Gaia","Porto",
                "PCT de Henrique Moreira 150, 4400-346 Vila Nova de Gaia",
                "4400-346",
                41.14111871444919,
                -8.635430899943058,
                true, true,
                "+351 217 104 400"));

        data.put("luz_aveiro", new Hospital(
                "luz_aveiro",
                "Hospital da Luz Aveiro",
                "Aveiro", "Aveiro",
                "Rua do Brasil 21, Aveiro",
                "3800-009",
                40.63779971399297,
                -8.636400130169566,
                true, true,
                "+351 217 104 400"));

        data.put("luz_coimbra", new Hospital(
                "luz_coimbra",
                "Hospital da Luz Coimbra",
                "Coimbra", "Coimbra",
                "Praceta Professor Robalo Cordeiro",
                "3020-479",
                40.22491013280138,
                -8.422788142271886,
                true, true,
                "+351 217 104 400"));


        data.put("luz_funchal", new Hospital(
                "luz_funchal",
                "Hospital da Luz Funchal",
                "Funchal", "Ilha da Madeira",
                "Funchal, ilha da Madeira",
                "9000-216",
                32.65462622662376,
                -16.914105757608212,
                true, true,
                "+351 217 104 400"));

        data.put("luz_evora", new Hospital(
                "luz_evora",
                "Hospital da Misera de Évora",
                "Évora", "Évora",
                "Av. Sanches de Miranda 30",
                "9000-216",
                38.56343176428492,
                -7.914567831955594,
                true, true,
                "+351 266 760 630"));


        data.put("luz_guimaraes", new Hospital(
                "luz_guimaraes",
                "Hospital da Luz Guimarães",
                "Guimarães", "Braga",
                "Alameda dos Desportos Santiago de Candoso",
                "4835-235",
                41.429983870532276,
                -8.322172057634857,
                true, true,
                "+351 217 104 400"));


        data.put("luz_setubal", new Hospital(
                "luz_setubal",
                "Hospital da Luz Setúbal",
                "Setúbal", "Setúbal",
                "EN10 km 37",
                "2900-722",
                38.53409171488654,
                -8.909054363839818,
                true, true,
                "+351 217 104 400"));

        data.put("luz_vilareal", new Hospital(
                "luz_vilareal",
                "Hospital da Luz Vila Real",
                "Vila Real", "Vila Real",
                "AV. Carvalho Araújo",
                "5000-657",
                41.29650497953196,
                -7.746326385175138,
                true, true,
                "+351 217 104 400"));


        data.put("luz_tvedras", new Hospital(
                "luz_tvedras",
                "Hospital da Luz Torres Vedras",
                "Torres Vedras", "Lisboa",
                "Rua Fernando Vicente",
                "2560-017",
                38.75749919273992,
                -9.174836132996269,
                false, true,
                "+351 261 319 300"
        ));

        data.put("luz_covilha", new Hospital(
                "luz_covilha",
                "Hospital da Luz Clinica da Covilhã",
                "Covilhã", "Castelo Branco",
                " Alameda da Europa, Lote 13",
                "6200-546",
                40.271836876581425, -7.500991303069425,
                false, true,
                "+351  217 104 400"
        ));


        //Lusiadas

        data.put("lusiadas_lisboa", new Hospital(
                "lusiadas_lisboa",
                "Hospital Lusíadas Lisboa",
                "Lisboa", "Lisboa",
                "Rua Abílio Mendes",
                "1500-458",
                38.74979404814971,
                -9.179606944887832,
                true, true,
                "+351 210 025 200"
        ));

        data.put("lusiadas_braga", new Hospital(
                "lusiadas_braga",
                "Hospital Lusíadas Braga",
                "Braga", "Braga",
                "Rua Abílio Mendes",
                "1500-458",
                38.749710375333294,
                -9.17956402954239,
                true, true,
                "+351 210 025 200"
        ));



        data.put("lusiadas_albufeira", new Hospital(
                "lusiadas_albufeira",
                "Hospital Lusíadas Albufeira",
                "Albufeira", "Faro",
                "R. da Correeira",
                " 8200-112",
                37.10324703341872,
                -8.233311355768624,
                true, true,
                "+351 211v547 471"
        ));


        data.put("lusiadas_porto", new Hospital(
                "lusiadas_porto",
                "Hospital Lusíadas Porto",
                "Porto", "Porto",
                "Av. da Boavista 171",
                "4050-115",
                41.158020006194974,
                -8.625901131311265,
                true, true,
                "+351 226 070 900"
        ));




        for (String key : data.keySet()) {
            db.collection("Hospital")
                    .document(key)
                    .set(data.get(key))
                    //.set(data.get(key), SetOptions.merge())
                    .addOnSuccessListener(a -> Log.d("FIRESTORE", key + " -> OK"))
                    .addOnFailureListener(e -> Log.e("FIRESTORE", key + " -> ERROR", e));
        }

        Toast.makeText(this, "Hospitais enviados para Firestore!", Toast.LENGTH_LONG).show();
    }*/


    /*public void enviarTudo() {

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        // MAPA com hospital → lista de especialidades
        Map<String, List<String>> esp = new HashMap<>();

        esp.put("cuf_arrifana_penafiel", Arrays.asList(
                "Cirurgia Geral",
                "Dermatologia",
                "Gastrenterologia",
                "Hematologia",
                "Medicina Geral",
                "Neurologia",
                "Oftalmologia",
                "Oncologia Médica",
                "Ortopedia",
                "Urologia"
        ));

        esp.put("cuf_cascais", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Dermatologia",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Hematologia",
                "Neurocirurgia",
                "Neurologia",
                "Oncologia Médica",
                "Pediatria"


        ));

        esp.put("cuf_coimbra", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Dermatologia",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Oftalmologia",
                "Ortopedia",
                "Otorrinolaringologia",
                "Pediatria",
                "Pneumologia"


        ));

        esp.put("cuf_descobertas", Arrays.asList(
                "Anestesiologia",
                "Cardiologia",
                "Dermatologia",
                "Endocrinologia",
                "Estomatologia",
                "Ginecologia-Obstetrícia",
                "Medicina Geral",
                "Neurocirurgia",
                "Oftalmologia",
                "Otorrinolaringologia"


        ));

        esp.put("cuf_porto", Arrays.asList(
                "Anestesiologia",
                "Cardiologia",
                "Cirurgia Cardiaca",
                "Dermatologia",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Hematologia",
                "Medicina Geral",
                "Neurocirurgia",
                "Pediatria",
                "Urologia"


        ));

        esp.put("cuf_santarem", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Cirurgia Plática",
                "Ginecologia-Obstetrícia",
                "Hematologia",
                "Imagiologia",
                "Medicina Geral",
                "Neurocirurgia",
                "Neurologia",
                "Oftalmologia"
        ));


        esp.put("cuf_tejo", Arrays.asList(
                "Anestesiologia",
                "Cardiologia",
                "Cirurgia Geral",
                "Ginecologia-Obstetrícia",
                "Medicina Geral",
                "Neurocirurgia",
                "Neurologia",
                "Oncologia Médica",
                "Ortopedia",
                "Urologia"
        ));

        esp.put("cuf_torres_vedras", Arrays.asList(
                "Cirurgia Geral",
                "Cirurgia Plática",
                "Dermatologia",
                "Endocrinologia",
                "Gastrenterologia",
                "Ginecologia-Obstetrícia",
                "Medicina Geral",
                "Neurologia",
                "Psiquiatria",
                "Urologia"
        ));

        esp.put("cuf_viseu", Arrays.asList(
                "Anestesiologia",
                "Cardiologia",
                "Cirurgia Plática",
                "Dermatologia",
                "Endocrinologia",
                "Gastrenterologia",
                "Ginecologia-Obstetrícia",
                "Neurocirurgia",
                "Neurologia",
                "Oncologia Médica"

        ));

        esp.put("h_abrantes_01", Arrays.asList(
                "Cardiologia",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Hematologia",
                "Medicina Interna",
                "Neurocirurgia",
                "Oncologia Médica",
                "Ortopedia",
                "Otorrinolaringologia"
        ));


        esp.put("h_aveiro_01", Arrays.asList(
                "Anestesiologia",
                "Cardiologia",
                "Cirurgia Geral",
                "Neurocirurgia",
                "Neurologia",
                "Oncologia Médica",
                "Ortopedia",
                "Pediatria",
                "Psiquiatria"
        ));

        esp.put("h_beja_01", Arrays.asList(
                "Cirurgia Geral",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Medicina Interna",
                "Neurocirurgia",
                "Neurologia",
                "Oncologia Médica",
                "Ortopedia",
                "Pediatria"
        ));

        esp.put("h_braga_01", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Neurocirurgia",
                "Neurologia",
                "Oncologia Médica",
                "Psiquiatria",
                "Urologia"
        ));

        esp.put("h_braganca_01", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Dermatologia",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Otorrinolaringologia",
                "Pediatria",
                "Psiquiatria",
                "Urologia"
        ));

        esp.put("h_castelo_branco_01", Arrays.asList(
                "Anestesiologia",
                "Cardiologia",
                "Cirurgia Geral",
                "Ginecologia-Obstetrícia",
                "Imagiologia",
                "Medicina Interna",
                "Neurocirurgia",
                "Oftalmologia",
                "Oncologia Médica"
        ));


        esp.put("h_coimbra_01", Arrays.asList(
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Medicina Interna",
                "Neurocirurgia",
                "Neurologia",
                "Ortopedia",
                "Pediatria",
                "Psiquiatria",
                "Urologia"
        ));

        esp.put("h_covilha_01", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Dermatologia",
                "Endocrinologia",
                "Neurocirurgia",
                "Oncologia Médica",
                "Ortopedia",
                "Pediatria",
                "Urologia"
        ));

        esp.put("h_das_beiras_01", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Ginecologia-Obstetrícia",
                "Neurologia",
                "Ortopedia",
                "Pneumologia",
                "Pediatria",
                "Psiquiatria",
                "Psicologia"
        ));


        esp.put("h_evora_01", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Dermatologia",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Hematologia",
                "Medicina Interna",
                "Ortopedia",
                "Urologia"
        ));


        esp.put("h_faro_01", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Hematologia",
                "Medicina Interna",
                "Neurocirurgia",
                "Neurologia",
                "Oncologia Médica"
        ));

        esp.put("h_guarda_01", Arrays.asList(
                "Cardiologia",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Medicina Interna",
                "Neurologia",
                "Oncologia Médica",
                "Ortopedia",
                "Pediatria",
                "Urologia"
        ));

        esp.put("h_leiria_01", Arrays.asList(
                "Ginecologia-Obstetrícia",
                "Hematologia",
                "Medicina Interna",
                "Neurologia",
                "Oncologia Médica",
                "Ortopedia",
                "Otorrinolaringologia",
                "Pediatria",
                "Urologia"
        ));

        esp.put("h_lisboa_01", Arrays.asList(
                "Cardiologia",
                "Dermatologia",
                "Endocrinologia",
                "Oftalmologia",
                "Oncologia Médica",
                "Ortopedia",
                "Otorrinolaringologia",
                "Psiquiatria",
                "Urologia"
        ));



        esp.put("h_portalegre_01", Arrays.asList(
                "Cirurgia Geral",
                "Hematologia",
                "Medicina Interna",
                "Neurologia",
                "Ortopedia",
                "Otorrinolaringologia",
                "Pediatria",
                "Psiquiatria",
                "Urologia"
        ));

        esp.put("h_portimao_01", Arrays.asList(
                "Dermatologia",
                "Endocrinologia",
                "Gastrenterologia",
                "Ginecologia-Obstetrícia",
                "Hematologia",
                "Medicina Interna",
                "Neurologia",
                "Oncologia Médica",
                "Ortopedia"
        ));

        esp.put("h_porto_01", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Dermatologia",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Medicina Interna",
                "Neurocirurgia",
                "Oncologia Médica",
                "Pediatria"

        ));

        esp.put("h_santarem_01", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Hematologia",
                "Neurologia",
                "Oftalmologia",
                "Ortopedia",
                "Pediatria",
                "Psiquiatria",
                "Urologia"
        ));


        esp.put("h_setubal_01", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Hematologia",
                "Medicina Interna",
                "Neurologia",
                "Pediatria",
                "Urologia"
        ));


        esp.put("h_viana_01", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Ginecologia-Obstetrícia",
                "Neurologia",
                "Oftalmologia",
                "Oncologia Médica",
                "Ortopedia",
                "Pediatria",
                "Urologia"
        ));
        esp.put("h_vilareal_01", Arrays.asList(
                "Cirurgia Geral",
                "Dermatologia",
                "Endocrinologia",
                "Hematologia",
                "Medicina Interna",
                "Oftalmologia",
                "Oncologia Médica",
                "Ortopedia",
                "Pediatria"
        ));
        esp.put("h_viseu_01", Arrays.asList(
                "Cardiologia",
                "Dermatologia",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Medicina Interna",
                "Ortopedia",
                "Pediatria",
                "Psiquiatria",
                "Urologia"
        ));

        esp.put("lusiadas_albufeira", Arrays.asList(
                "Cirurgia Geral",
                "Dermatologia",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Medicina Interna",
                "Neurologia",
                "Ortopedia",
                "Pediatria",
                "Urologia"
        ));


        esp.put("lusiadas_braga", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Ginecologia-Obstetrícia",
                "Medicina Interna",
                "Neurologia",
                "Oncologia Médica",
                "Ortopedia",
                "Pediatria",
                "Urologia"

        ));


        esp.put("lusiadas_lisboa", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Dermatologia",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Medicina Interna",
                "Oncologia Médica",
                "Ortopedia",
                "Pediatria"
        ));

        esp.put("lusiadas_porto", Arrays.asList(
                "Cardiologia",
                "Dermatologia",
                "Endocrinologia",
                "Genética Médica",
                "Ginecologia-Obstetrícia",
                "Hematologia",
                "Medicina Interna",
                "Neurologia",
                "Oncologia Médica"
        ));


        esp.put("luz_arrabida", Arrays.asList(
                "Cardiologia",
                "Endocrinologia",
                "Genética Médica",
                "Ginecologia-Obstetrícia",
                "Hematologia",
                "Oncologia Médica",
                "Ortopedia",
                "Pediatria",
                "Urologia"
        ));

        esp.put("luz_aveiro", Arrays.asList(
                "Anestesiologia",
                "Cardiologia",
                "Cirurgia Geral",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Hematologia",
                "Oftalmologia",
                "Pediatria",
                "Psiquiatria"
        ));
        esp.put("luz_coimbra", Arrays.asList(
                "Cirurgia Plástica",
                "Dermatologia",
                "Endocrinologia",
                "Genética Médica",
                "Ginecologia-Obstetrícia",
                "Neurologia",
                "Ortopedia",
                "Pediatria",
                "Urologia"
        ));
        esp.put("luz_covilha", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Dermatologia",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Medicina Interna",
                "Neurologia",
                "Ortopedia",
                "Pediatria"

        ));

        esp.put("luz_evora", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Endocrinologia",
                "Ginecologia-Obstetrícia",
                "Medicina Interna",
                "Neurologia",
                "Oftalmologia",
                "Oncologia Médica",
                "Ortopedia"
        ));
        esp.put("luz_funchal", Arrays.asList(
                "Anestesiologia",
                "Cardiologia",
                "Cirurgia Geral",
                "Ginecologia-Obstetrícia",
                "Oftalmologia",
                "Oncologia Médica",
                "Pediatria",
                "Psiquiatria",
                "Urologia"
        ));
        esp.put("luz_guimaraes", Arrays.asList(
                "Anestesiologia",
                "Cardiologia",
                "Cirurgia Geral",
                "Dermatologia",
                "Genética Médica",
                "Otorrinolaringologia",
                "Pediatria",
                "Psiquiatria",
                "Urologia"
        ));
        esp.put("luz_lisboa", Arrays.asList(
                "Dermatologia",
                "Endocrinologia",
                "Genética Médica",
                "Ginecologia-Obstetrícia",
                "Medicina Interna",
                "Ortopedia",
                "Pediatria",
                "Psiquiatria",
                "Urologia"
        ));


        esp.put("luz_setubal", Arrays.asList(
                "Anestesiologia",
                "Cardiologia",
                "Cirurgia Geral",
                "Dermatologia",
                "Endocrinologia",
                "Genética Médica",
                "Ginecologia-Obstetrícia",
                "Hematologia",
                "Medicina Interna"
        ));
        esp.put("luz_tvedras", Arrays.asList(
                "Anestesiologia",
                "Cardiologia",
                "Cirurgia Geral",
                "Dermatologia",
                "Endocrinologia",
                "Neurologia",
                "Ortopedia",
                "Pediatria",
                "Urologia"
        ));

        esp.put("luz_vilareal", Arrays.asList(
                "Cardiologia",
                "Cirurgia Geral",
                "Genética Médica",
                "Ginecologia-Obstetrícia",
                "Medicina Interna",
                "Neurologia",
                "Oncologia Médica",
                "Pediatria",
                "Urologia"
        ));


//enviar para a bd
        for (String hospitalId : esp.keySet()) {

            List<String> lista = esp.get(hospitalId);

            for (String nomeEsp : lista) {

                String idEsp = nomeEsp.toLowerCase().replace(" ", "_");

                Especialidades especialidades = new Especialidades(idEsp, nomeEsp);

                db.collection("Hospital")
                        .document(hospitalId)
                        .collection("Especialidades")
                        .document(idEsp)
                        .set(especialidades)
                        .addOnSuccessListener(a ->
                                Log.d("ESP", hospitalId + " -> " + nomeEsp))
                        .addOnFailureListener(e ->
                                Log.e("ESP", "Erro em " + hospitalId, e));
            }
        }
    }*/


    /*public void enviarEspecialidadesParaFirestore() {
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
    }*/


    //corrsponder cada icone a uma especialidade
    private void carregarIconesEspecialidades() {

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        // MAPA ESPECIALIDADE -> URL ÍCONE
        Map<String, String> icones = new HashMap<>();
        icones.put("cardiologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/coracao.png?alt=media&token=49fd06f5-ebaa-44da-ad5e-444b333869b0");
        icones.put("cirurgia_geral", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/cirurgia.png?alt=media&token=2e75ac7c-7654-460d-a92d-1f1f577fd80c");
        icones.put("dermatologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/dermatologista.png?alt=media&token=c5ec882f-4389-4f81-9d82-5bef32146e3b");
        icones.put("endocrinologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/endocrinologia.png?alt=media&token=177ca20f-45ab-4f87-b65c-6f1a11b8df78");
        icones.put("ginecologia-obstetrícia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/feto.png?alt=media&token=12728984-18e3-4130-a248-3070a1c1d37e");
        icones.put("medicina_interna", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/orgaos.png?alt=media&token=72f29160-fad2-4c79-9950-3f5de5ee8487");
        icones.put("neurologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/neurologia.png?alt=media&token=b5f07245-e413-4d99-97a5-a4573d20c788");
        icones.put("oftalmologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/oftalmologia.png?alt=media&token=89442e59-b0e2-44e9-bd70-feb4be3c8ff4");
        icones.put("oncologia_médica", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/oncologia.png?alt=media&token=b05cce02-269a-4bd8-b946-ea42b3f815f0");
        icones.put("ortopedia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/ortopedia.png?alt=media&token=e9b59e12-a9f5-401f-99aa-3b434f675fa8");
        icones.put("pediatria", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/pediatria.png?alt=media&token=68398649-6576-45c0-997e-af8adb95e226");
        icones.put("anestesiologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/anestesiologia.png?alt=media&token=b8dc3007-8c9d-4f24-8ff9-c8136679751f");
        icones.put("urologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/urologia.png?alt=media&token=df733308-7b3e-4e02-b831-c0100631466b");
        icones.put("hematologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/sangue.png?alt=media&token=dd7f11ca-59ca-4254-af32-7676ad307044");
        icones.put("pneumologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/pneumologia.png?alt=media&token=7c3135a0-0e3b-4e9b-875d-d2e15974bebf");
        icones.put("psicologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/psicologia.png?alt=media&token=ac5e2f00-f27d-49bf-b927-0ffb16d6edc7");
        icones.put("psiquiatria", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/saude-mental.png?alt=media&token=a11c977a-d42c-43df-85eb-10febb43b056");
        icones.put("otorrinolaringologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/otorrinolaringologia.png?alt=media&token=1e6cde6f-b6dd-418f-b5af-04e0db8878f3");
        icones.put("imagiologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/imagiologia.png?alt=media&token=9b4d1051-499a-4701-8973-ecbc8b2a71c2");
        icones.put("gastrenterologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/estomago.png?alt=media&token=4b35f979-e62f-4746-b685-acd14a3b1e47");
        icones.put("medicina_geral", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/cuidados-de-saude.png?alt=media&token=204b24d3-ca3c-4529-908a-7c9b96c44fa5");
        icones.put("neurocirurgia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/neurocirurgia.png?alt=media&token=4fcf9693-ae5e-46ff-90a0-077ee5c3bffc");
        icones.put("genética_médica", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/dna.png?alt=media&token=3939e40c-43b7-4c86-955b-cd8f12461ab7");
        icones.put("cirurgia_plástica", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/cirurgia-plastica.png?alt=media&token=d6d2b8f9-6448-4936-9c68-49d7a10a8d85");
        icones.put("cirurgia_cardiaca", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/cirurgia-cardiaca.png?alt=media&token=683d005d-11d4-41b5-b01f-1c0945c22fa9");
        icones.put("estomatologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/dentista.png?alt=media&token=75aa1828-ae08-45f8-8224-5ea7a37690bb");


        db.collection("Hospital")
                .get()
                .addOnSuccessListener(hospitais -> {

                    for (DocumentSnapshot hospitalDoc : hospitais) {

                        String hospitalId = hospitalDoc.getId();

                        db.collection("Hospital")
                                .document(hospitalId)
                                .collection("Especialidades")
                                .get()
                                .addOnSuccessListener(esps -> {

                                    for (DocumentSnapshot espDoc : esps) {

                                        String espId = espDoc.getId(); // ex: "cardiologia"

                                        if (icones.containsKey(espId)) {

                                            String url = icones.get(espId);

                                            db.collection("Hospital")
                                                    .document(hospitalId)
                                                    .collection("Especialidades")
                                                    .document(espId)
                                                    .update("iconUrl", url)
                                                    .addOnSuccessListener(a ->
                                                            Log.d("ICONES", hospitalId + " / " + espId + " -> OK")
                                                    )
                                                    .addOnFailureListener(e ->
                                                            Log.e("ICONES", "Erro em " + espId, e)
                                                    );
                                        }
                                    }
                                });
                    }

                    Toast.makeText(MainActivity.this, "Ícones atualizados com sucesso!", Toast.LENGTH_LONG).show();
                });

    }

    private Horario gerarHorarioAleatorio(Set<String> diasOcupados) {

        List<String> todasHoras = Arrays.asList(
                "08:00","09:00","10:00","11:00","12:00",
                "13:00","14:00","15:00","16:00","17:00",
                "18:00","19:00","20:00"
        );

        List<String> diasSemana = new ArrayList<>(Arrays.asList(
                "segunda", "terça", "quarta", "quinta", "sexta", "sábado"
        ));

        // remover os dias já usados por outros hospitais
        diasSemana.removeAll(diasOcupados);

        Map<String, List<String>> dias = new HashMap<>();
        Random random = new Random();

        // ⚠️ Se só resta 1 dia, obrigatoriamente esse dia vai para este hospital
        if (diasSemana.size() == 1) {
            String dia = diasSemana.get(0);

            Collections.shuffle(todasHoras);
            int numHoras = 2 + random.nextInt(4);

            List<String> horas = new ArrayList<>(todasHoras.subList(0, numHoras));
            Collections.sort(horas);

            dias.put(dia, horas);
            diasOcupados.add(dia);

            return new Horario(dias);
        }

        // 🎯 Gerar entre 1 e 2 dias, mas nunca mais do que os disponíveis
        int maxDiasPossiveis = Math.min(2, diasSemana.size());
        int numDias = 1 + random.nextInt(maxDiasPossiveis);

        Collections.shuffle(diasSemana);

        for (int i = 0; i < numDias; i++) {

            String diaEscolhido = diasSemana.get(i);

            Collections.shuffle(todasHoras);
            int numHoras = 2 + random.nextInt(4);

            List<String> horas = new ArrayList<>(todasHoras.subList(0, numHoras));
            Collections.sort(horas);

            dias.put(diaEscolhido, horas);

            // marcar este dia como ocupado
            diasOcupados.add(diaEscolhido);
        }

        return new Horario(dias);
    }


    int telmovelCount = 1;

    private String gerarTelefone() {
        String numero = "+351 91" + String.format("%07d", telmovelCount);
        telmovelCount++;
        return numero;
    }


    public void enviarMedicosParaFirestore() {

        FirebaseFirestore db = FirebaseFirestore.getInstance();
        Map<String, Medico> data = new HashMap<>();

        int ordem = 1001;



//anesteseologia

        {
            List<String> h = Arrays.asList("cuf_descobertas", "cuf_tejo", "luz_tvedras");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_anest_lisboa_01", new Medico(
                    "med_anest_lisboa_01",
                    "Paula Ferreira",
                    "OM" + (ordem++),
                    hor,
                    "anestesiologia",
                    h,
                    "paula.ferreira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("cuf_descobertas", "cuf_tejo");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_anest_lisboa_02", new Medico(
                    "med_anest_lisboa_02",
                    "Carlos Matos",
                    "OM" + (ordem++),
                    hor,
                    "anestesiologia",
                    h,
                    "carlos.matos@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("cuf_porto");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_anest_porto_01", new Medico(
                    "med_anest_porto_01",
                    "Diogo Fonseca",
                    "OM" + (ordem++),
                    hor,
                    "anestesiologia",
                    h,
                    "diogo.fonseca@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("cuf_viseu");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_anest_viseu_01", new Medico(
                    "med_anest_viseu_01",
                    "Joana Ribeiro",
                    "OM" + (ordem++),
                    hor,
                    "anestesiologia",
                    h,
                    "joana.ribeiro@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_aveiro_01", "luz_aveiro");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_anest_aveiro_01", new Medico(
                    "med_anest_aveiro_01",
                    "Marisa Duarte",
                    "OM" + (ordem++),
                    hor,
                    "anestesiologia",
                    h,
                    "marisa.duarte@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_castelo_branco_01");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_anest_castelobranco_01", new Medico(
                    "med_anest_castelobranco_01",
                    "Helena Almeida",
                    "OM" + (ordem++),
                    hor,
                    "anestesiologia",
                    h,
                    "helena.almeida@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("luz_funchal");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_anest_madeira_01", new Medico(
                    "med_anest_madeira_01",
                    "Paulo Gouveia",
                    "OM" + (ordem++),
                    hor,
                    "anestesiologia",
                    h,
                    "paulo.gouveia@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("luz_guimaraes");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_anest_braga_01", new Medico(
                    "med_anest_braga_01",
                    "Sofia Mendes",
                    "OM" + (ordem++),
                    hor,
                    "anestesiologia",
                    h,
                    "sofia.mendes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("luz_setubal");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_anest_setubal_01", new Medico(
                    "med_anest_setubal_01",
                    "Nuno Marques",
                    "OM" + (ordem++),
                    hor,
                    "anestesiologia",
                    h,
                    "nuno.marques@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        // ============================
//         CARDIOLOGIA
// ============================

        {
            List<String> h = Arrays.asList(
                    "cuf_cascais",
                    "cuf_descobertas",
                    "cuf_tejo"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_lisboa_01", new Medico(
                    "med_cardio_lisboa_01",
                    "Ricardo Costa",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "ricardo.costa@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "h_lisboa_01",
                    "lusiadas_lisboa",
                    "luz_tvedras"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_lisboa_02", new Medico(
                    "med_cardio_lisboa_02",
                    "Sara Oliveira",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "sara.oliveira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "cuf_porto",
                    "h_porto_01",
                    "lusiadas_porto"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_porto_01", new Medico(
                    "med_cardio_porto_01",
                    "Miguel Santos",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "miguel.santos@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "h_porto_01",
                    "lusiadas_porto",
                    "luz_arrabida"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_porto_02", new Medico(
                    "med_cardio_porto_02",
                    "Patrícia Gomes",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "patricia.gomes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "h_braga_01",
                    "luz_guimaraes"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_braga_01", new Medico(
                    "med_cardio_braga_01",
                    "André Carvalho",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "andre.carvalho@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "h_braga_01",
                    "lusiadas_braga",
                    "luz_guimaraes"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_braga_02", new Medico(
                    "med_cardio_braga_02",
                    "Carla Azevedo",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "carla.azevedo@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "h_aveiro_01",
                    "luz_aveiro"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_aveiro_01", new Medico(
                    "med_cardio_aveiro_01",
                    "João Figueiredo",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "joao.figueiredo@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "h_castelo_branco_01",
                    "h_das_beiras_01"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_cbranco_01", new Medico(
                    "med_cardio_cbranco_01",
                    "Helder Martins",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "helder.martins@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "h_castelo_branco_01",
                    "h_covilha_01",
                    "luz_covilha"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_cbranco_02", new Medico(
                    "med_cardio_cbranco_02",
                    "Inês Rodrigues",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "ines.rodrigues@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "h_santarem_01",
                    "h_abrantes_01"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_santarem_01", new Medico(
                    "med_cardio_santarem_01",
                    "Luís Antunes",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "luis.antunes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "cuf_santarem",
                    "h_santarem_01",
                    "h_abrantes_01"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_santarem_02", new Medico(
                    "med_cardio_santarem_02",
                    "Rita Moreira",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "rita.moreira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "cuf_viseu",
                    "h_viseu_01"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_viseu_01", new Medico(
                    "med_cardio_viseu_01",
                    "Bruno Neves",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "bruno.neves@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "h_evora_01",
                    "luz_evora"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_evora_01", new Medico(
                    "med_cardio_evora_01",
                    "Sílvia Ramos",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "silvia.ramos@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "h_setubal_01",
                    "luz_setubal"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_setubal_01", new Medico(
                    "med_cardio_setubal_01",
                    "Nuno Carvalho",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "nuno.carvalho@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("cuf_coimbra");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_coimbra_01", new Medico(
                    "med_cardio_coimbra_01",
                    "Tiago Rocha",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "tiago.rocha@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_braganca_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_braganca_01", new Medico(
                    "med_cardio_braganca_01",
                    "Joana Esteves",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "joana.esteves@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_faro_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_faro_01", new Medico(
                    "med_cardio_faro_01",
                    "Rui Almeida",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "rui.almeida@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_guarda_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_guarda_01", new Medico(
                    "med_cardio_guarda_01",
                    "Ana Pombo",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "ana.pombo@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_viana_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_viana_01", new Medico(
                    "med_cardio_viana_01",
                    "Ricardo Lima",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "ricardo.lima@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("luz_funchal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_madeira_01", new Medico(
                    "med_cardio_madeira_01",
                    "Paulo Vieira",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "paulo.vieira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("luz_vilareal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cardio_vilareal_01", new Medico(
                    "med_cardio_vilareal_01",
                    "Cláudia Ferreira",
                    "OM" + (ordem++),
                    hor,
                    "cardiologia",
                    h,
                    "claudia.ferreira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// ============================
//       CIRURGIA GERAL
// ============================

        {
            List<String> h = Arrays.asList("h_castelo_branco_01", "h_covilha_01", "h_das_beiras_01");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_castelobranco_01", new Medico(
                    "med_cirurgia_geral_castelobranco_01",
                    "João Ventura",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "joao.ventura@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_castelo_branco_01", "h_covilha_01");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_castelobranco_02", new Medico(
                    "med_cirurgia_geral_castelobranco_02",
                    "Carla Nogueira",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "carla.nogueira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("luz_covilha");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_castelobranco_03", new Medico(
                    "med_cirurgia_geral_castelobranco_03",
                    "Francisca Paz",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "francisca.paz@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("cuf_cascais", "lusiadas_lisboa");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_lisboa_01", new Medico(
                    "med_cirurgia_geral_lisboa_01",
                    "Mário Carvalho",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "mario.carvalho@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("cuf_torres_vedras", "luz_tvedras");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_tvedras_01", new Medico(
                    "med_cirurgia_geral_tvedras_01",
                    "André Lopes",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "andre.lopes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_aveiro_01", "luz_aveiro");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_aveiro_01", new Medico(
                    "med_cirurgia_geral_aveiro_01",
                    "Sílvia Rocha",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "silvia.rocha@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_braga_01", "lusiadas_braga", "luz_guimaraes");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_braga_01", new Medico(
                    "med_cirurgia_geral_braga_01",
                    "Ricardo Mota",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "ricardo.mota@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_braga_01", "lusiadas_braga");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_braga_02", new Medico(
                    "med_cirurgia_geral_braga_02",
                    "Filipa Mendes",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "filipa.mendes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_vilareal_01", "luz_vilareal");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_vilareal_01", new Medico(
                    "med_cirurgia_geral_vilareal_01",
                    "Tiago Santos",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "tiago.santos@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_setubal_01", "luz_setubal");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_setubal_01", new Medico(
                    "med_cirurgia_geral_setubal_01",
                    "Marco Ribeiro",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "marco.ribeiro@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_evora_01", "luz_evora");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_evora_01", new Medico(
                    "med_cirurgia_geral_evora_01",
                    "Pedro Fonseca",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "pedro.fonseca@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("cuf_arrifana_penafiel", "h_porto_01");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_cuf_arrifana_penafiel_01", new Medico(
                    "med_cirurgia_geral_cuf_arrifana_penafiel_01",
                    "Ana Moreira",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "ana.moreira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("cuf_coimbra");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_cuf_coimbra_01", new Medico(
                    "med_cirurgia_geral_cuf_coimbra_01",
                    "Joao Correia",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "joao.correia@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("cuf_santarem", "h_santarem_01");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_cuf_santarem_01", new Medico(
                    "med_cirurgia_geral_cuf_santarem_01",
                    "Maria Fonseca",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "maria.fonseca@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("cuf_tejo");
            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_cuf_tejo_01", new Medico(
                    "med_cirurgia_geral_cuf_tejo_01",
                    "Pedro Vieira",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "pedro.vieira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_beja_01");
            Set<String> diasOcupados = new HashSet<>();
            Map<String,Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_h_beja_01", new Medico(
                    "med_cirurgia_geral_h_beja_01",
                    "Luís Duarte",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "luis.duarte@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_braganca_01");
            Set<String> diasOcupados = new HashSet<>();
            Map<String,Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_h_braganca_01", new Medico(
                    "med_cirurgia_geral_h_braganca_01",
                    "Sónia Matos",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "sonia.matos@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_portalegre_01");
            Set<String> diasOcupados = new HashSet<>();
            Map<String,Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_h_portalegre_01", new Medico(
                    "med_cirurgia_geral_h_portalegre_01",
                    "Inês Ramos",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "ines.ramos@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_viana_01");
            Set<String> diasOcupados = new HashSet<>();
            Map<String,Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_h_viana_01", new Medico(
                    "med_cirurgia_geral_h_viana_01",
                    "Tiago Pinto",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "tiago.pinto@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("lusiadas_albufeira", "h_faro_01");
            Set<String> diasOcupados = new HashSet<>();
            Map<String,Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_lusiadas_albufeira_01", new Medico(
                    "med_cirurgia_geral_lusiadas_albufeira_01",
                    "Marta Gomes",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "marta.gomes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("luz_funchal");
            Set<String> diasOcupados = new HashSet<>();
            Map<String,Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_cirurgia_geral_luz_funchal_01", new Medico(
                    "med_cirurgia_geral_luz_funchal_01",
                    "Carlota Freitas",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_geral",
                    h,
                    "carlota.freitas@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


        // ============================
//        DERMATOLOGIA
// ============================

        {
            List<String> h = Arrays.asList(
                    "cuf_cascais",
                    "cuf_descobertas"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_derma_lisboa_01", new Medico(
                    "med_derma_lisboa_01",
                    "Ana Figueiredo",
                    "OM" + (ordem++),
                    hor,
                    "dermatologia",
                    h,
                    "ana.figueiredo@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "cuf_torres_vedras",
                    "h_lisboa_01",
                    "lusiadas_lisboa"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_derma_lisboa_02", new Medico(
                    "med_derma_lisboa_02",
                    "João Sousa",
                    "OM" + (ordem++),
                    hor,
                    "dermatologia",
                    h,
                    "joao.sousa@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "luz_lisboa",
                    "luz_tvedras"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_derma_lisboa_03", new Medico(
                    "med_derma_lisboa_03",
                    "Tiago Carvalho",
                    "OM" + (ordem++),
                    hor,
                    "dermatologia",
                    h,
                    "tiago.carvalho@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "cuf_arrifana_penafiel",
                    "cuf_porto"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_derma_porto_01", new Medico(
                    "med_derma_porto_01",
                    "Ricardo Teixeira",
                    "OM" + (ordem++),
                    hor,
                    "dermatologia",
                    h,
                    "ricardo.teixeira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "h_porto_01",
                    "lusiadas_porto"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_derma_porto_02", new Medico(
                    "med_derma_porto_02",
                    "Matilde Rodrigues",
                    "OM" + (ordem++),
                    hor,
                    "dermatologia",
                    h,
                    "matilde.rodrigues@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "cuf_coimbra",
                    "luz_coimbra"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_derma_coimbra_01", new Medico(
                    "med_derma_coimbra_01",
                    "Paula Nunes",
                    "OM" + (ordem++),
                    hor,
                    "dermatologia",
                    h,
                    "paula.nunes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "cuf_viseu",
                    "h_viseu_01"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_derma_viseu_01", new Medico(
                    "med_derma_viseu_01",
                    "Carla Sousa",
                    "OM" + (ordem++),
                    hor,
                    "dermatologia",
                    h,
                    "carla.sousa@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "h_covilha_01",
                    "luz_covilha"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_derma_castelobranco_01", new Medico(
                    "med_derma_castelobranco_01",
                    "Hugo Pinto",
                    "OM" + (ordem++),
                    hor,
                    "dermatologia",
                    h,
                    "hugo.pinto@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "h_portimao_01",
                    "lusiadas_albufeira"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_derma_faro_01", new Medico(
                    "med_derma_faro_01",
                    "Inês Pires",
                    "OM" + (ordem++),
                    hor,
                    "dermatologia",
                    h,
                    "ines.pires@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_braganca_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_derma_braganca_01", new Medico(
                    "med_derma_braganca_01",
                    "Teresa Costa",
                    "OM" + (ordem++),
                    hor,
                    "dermatologia",
                    h,
                    "teresa.costa@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_evora_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_derma_evora_01", new Medico(
                    "med_derma_evora_01",
                    "Miguel Romao",
                    "OM" + (ordem++),
                    hor,
                    "dermatologia",
                    h,
                    "miguel.romao@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("h_vilareal_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_derma_vilareal_01", new Medico(
                    "med_derma_vilareal_01",
                    "Patricia Lopes",
                    "OM" + (ordem++),
                    hor,
                    "dermatologia",
                    h,
                    "patricia.lopes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("luz_guimaraes");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_derma_braga_01", new Medico(
                    "med_derma_braga_01",
                    "Andre Goncalves",
                    "OM" + (ordem++),
                    hor,
                    "dermatologia",
                    h,
                    "andre.goncalves@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList("luz_setubal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();

            for (String hospital : h) {
                hor.put(hospital, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_derma_setubal_01", new Medico(
                    "med_derma_setubal_01",
                    "Raquel Freitas",
                    "OM" + (ordem++),
                    hor,
                    "dermatologia",
                    h,
                    "raquel.freitas@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


        // AVEIRO – luz_aveiro
        // ============================
//      ENDOCRINOLOGIA
// ============================

// AVEIRO – luz_aveiro
        {
            List<String> h = Arrays.asList("luz_aveiro");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_aveiro_01", new Medico(
                    "med_endo_aveiro_01",
                    "Dinis Teixeira",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "dinis.teixeira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BEJA – h_beja_01
        {
            List<String> h = Arrays.asList("h_beja_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_beja_01", new Medico(
                    "med_endo_beja_01",
                    "Ana Barbosa",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "ana.barbosa@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGA – h_braga_01
        {
            List<String> h = Arrays.asList("h_braga_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_braga_01", new Medico(
                    "med_endo_braga_01",
                    "Manuel Carreira",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "manuel.carreira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGANÇA – h_braganca_01
        {
            List<String> h = Arrays.asList("h_braganca_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_braganca_01", new Medico(
                    "med_endo_braganca_01",
                    "Joana Dinis",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "joana.dinis@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// CASTELO BRANCO – h_covilha_01, luz_covilha
        {
            List<String> h = Arrays.asList("h_covilha_01", "luz_covilha");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_cbranco_01", new Medico(
                    "med_endo_cbranco_01",
                    "Luis Matos",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "luis.matos@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// COIMBRA – cuf_coimbra, h_coimbra_01, luz_coimbra
        {
            List<String> h = Arrays.asList("cuf_coimbra", "h_coimbra_01", "luz_coimbra");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_coimbra_01", new Medico(
                    "med_endo_coimbra_01",
                    "Maria Faria",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "maria.faria@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// ÉVORA – h_evora_01, luz_evora
        {
            List<String> h = Arrays.asList("h_evora_01", "luz_evora");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_evora_01", new Medico(
                    "med_endo_evora_01",
                    "Sérgio Martins",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "sergio.martins@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// FARO – h_faro_01, lusiadas_albufeira
        {
            List<String> h = Arrays.asList("h_faro_01", "lusiadas_albufeira");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_faro_01", new Medico(
                    "med_endo_faro_01",
                    "Beatriz Moreira",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "beatriz.moreira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// GUARDA – h_guarda_01
        {
            List<String> h = Arrays.asList("h_guarda_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_guarda_01", new Medico(
                    "med_endo_guarda_01",
                    "Rafael Pinto",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "rafael.pinto@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – cuf_cascais, cuf_descobertas, h_lisboa_01
        {
            List<String> h = Arrays.asList(
                    "cuf_cascais",
                    "cuf_descobertas",
                    "h_lisboa_01"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_lisboa_01", new Medico(
                    "med_endo_lisboa_01",
                    "Teresa Alvim",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "teresa.alvim@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – h_lisboa_01, lusiadas_lisboa, luz_lisboa
        {
            List<String> h = Arrays.asList(
                    "h_lisboa_01",
                    "lusiadas_lisboa",
                    "luz_lisboa"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_lisboa_02", new Medico(
                    "med_endo_lisboa_02",
                    "Martha Luz",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "martha.luz@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTO – cuf_porto, h_porto_01
        {
            List<String> h = Arrays.asList(
                    "cuf_porto",
                    "h_porto_01"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_porto_01", new Medico(
                    "med_endo_porto_01",
                    "Hugo Amaral",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "hugo.amaral@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTO – lusiadas_porto, luz_arrabida
        {
            List<String> h = Arrays.asList(
                    "lusiadas_porto",
                    "luz_arrabida"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_porto_02", new Medico(
                    "med_endo_porto_02",
                    "Marco Amaral",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "marco.amaral@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SANTARÉM – h_abrantes_01
        {
            List<String> h = Arrays.asList("h_abrantes_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_santarem_01", new Medico(
                    "med_endo_santarem_01",
                    "Patrícia Duarte",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "patricia.duarte@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SETÚBAL – h_setubal_01, luz_setubal
        {
            List<String> h = Arrays.asList("h_setubal_01", "luz_setubal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_setubal_01", new Medico(
                    "med_endo_setubal_01",
                    "Raquel Farias",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "raquel.farias@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VILA REAL – h_vilareal_01
        {
            List<String> h = Arrays.asList("h_vilareal_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_vilareal_01", new Medico(
                    "med_endo_vilareal_01",
                    "Rodrigo Matos",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "rodrigo.matos@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VISEU – cuf_viseu, h_viseu_01
        {
            List<String> h = Arrays.asList("cuf_viseu", "h_viseu_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_viseu_01", new Medico(
                    "med_endo_viseu_01",
                    "Sofia Andrade",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "sofia.andrade@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// TORRES VEDRAS – cuf_torres_vedras, luz_tvedras (CORRIGIDO!)
        {
            List<String> h = Arrays.asList("cuf_torres_vedras", "luz_tvedras");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String hospital : h) hor.put(hospital, gerarHorarioAleatorio(diasOcupados));

            data.put("med_endo_tvedras_01", new Medico(
                    "med_endo_tvedras_01",
                    "Diogo Salgado",
                    "OM" + (ordem++),
                    hor,
                    "endocrinologia",
                    h,
                    "diogo.salgado@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// ============================
//   GINECOLOGIA-OBSTETRÍCIA
// ============================

// AVEIRO – luz_aveiro
        {
            List<String> h = Arrays.asList("luz_aveiro");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_aveiro_01", new Medico(
                    "med_gineco_aveiro_01",
                    "Ana  Marques",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "ana.marques@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BEJA – h_beja_01
        {
            List<String> h = Arrays.asList("h_beja_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_beja_01", new Medico(
                    "med_gineco_beja_01",
                    "Andreia Lopes",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "andreia.lopes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGA – h_braga_01, lusiadas_braga
        {
            List<String> h = Arrays.asList("h_braga_01", "lusiadas_braga");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_braga_01", new Medico(
                    "med_gineco_braga_01",
                    "Sofia Monteiro",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "sofia.monteiro@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGANÇA – h_braganca_01
        {
            List<String> h = Arrays.asList("h_braganca_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_braganca_01", new Medico(
                    "med_gineco_braganca_01",
                    "Joana Cardoso",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "joana.cardoso@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// CASTELO BRANCO – h_castelo_branco_01, luz_covilha, h_das_beiras_01
        {
            List<String> h = Arrays.asList("h_castelo_branco_01", "luz_covilha", "h_das_beiras_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_castelobranco_01", new Medico(
                    "med_gineco_castelobranco_01",
                    "Marta Rodrigues",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "marta.rodrigues@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// COIMBRA – cuf_coimbra, h_coimbra_01, luz_coimbra
        {
            List<String> h = Arrays.asList("cuf_coimbra", "h_coimbra_01", "luz_coimbra");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_coimbra_01", new Medico(
                    "med_gineco_coimbra_01",
                    "Bianca Figueiredo",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "bianca.figueiredo@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// ÉVORA – h_evora_01, luz_evora
        {
            List<String> h = Arrays.asList("h_evora_01", "luz_evora");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_evora_01", new Medico(
                    "med_gineco_evora_01",
                    "Carla Matos",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "carla.matos@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// FARO – h_faro_01, lusiadas_albufeira, h_portimao_01
        {
            List<String> h = Arrays.asList("h_faro_01", "lusiadas_albufeira", "h_portimao_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_faro_01", new Medico(
                    "med_gineco_faro_01",
                    "Beatriz Serrano",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "beatriz.serrano@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// GUARDA – h_guarda_01
        {
            List<String> h = Arrays.asList("h_guarda_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_guarda_01", new Medico(
                    "med_gineco_guarda_01",
                    "Rita Sousa",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "rita.sousa@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LEIRIA – h_leiria_01
        {
            List<String> h = Arrays.asList("h_leiria_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_leiria_01", new Medico(
                    "med_gineco_leiria_01",
                    "Daniela Martins",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "daniela.martins@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – lusiadas_lisboa, luz_lisboa
        {
            List<String> h = Arrays.asList(
                    "lusiadas_lisboa",
                    "luz_lisboa"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_lisboa_01", new Medico(
                    "med_gineco_lisboa_01",
                    "Manuela Alvim",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "manuela.alvim@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – cuf_cascais, cuf_descobertas, cuf_tejo
        {
            List<String> h = Arrays.asList(
                    "cuf_cascais",
                    "cuf_descobertas",
                    "cuf_tejo"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_lisboa_02", new Medico(
                    "med_gineco_lisboa_02",
                    "Leonor Pires",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "leonor.pires@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// MADEIRA – luz_funchal
        {
            List<String> h = Arrays.asList("luz_funchal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_madeira_01", new Medico(
                    "med_gineco_madeira_01",
                    "Júlia Freire",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "julia.freire@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTO – lusiadas_porto, luz_arrabida
        {
            List<String> h = Arrays.asList(
                    "lusiadas_porto",
                    "luz_arrabida"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_porto_01", new Medico(
                    "med_gineco_porto_01",
                    "Filipa Correia",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "filipa.correia@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTO – cuf_porto, h_porto_01
        {
            List<String> h = Arrays.asList(
                    "cuf_porto",
                    "h_porto_01"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_porto_02", new Medico(
                    "med_gineco_porto_02",
                    "Maria Cunha",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "maria.cunha@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SANTARÉM – h_abrantes_01, cuf_santarem
        {
            List<String> h = Arrays.asList("h_abrantes_01", "cuf_santarem");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_santarem_01", new Medico(
                    "med_gineco_santarem_01",
                    "Benedita Duarte",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "benedita.duarte@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SETÚBAL – h_setubal_01, luz_setubal
        {
            List<String> h = Arrays.asList("h_setubal_01", "luz_setubal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_setubal_01", new Medico(
                    "med_gineco_setubal_01",
                    "Carla Nunes",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "carla.nunes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VIANA DO CASTELO – h_viana_01
        {
            List<String> h = Arrays.asList("h_viana_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_viana_01", new Medico(
                    "med_gineco_viana_01",
                    "Inês Carvalho",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "ines.carvalho@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VILA REAL – luz_vilareal
        {
            List<String> h = Arrays.asList("luz_vilareal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_vilareal_01", new Medico(
                    "med_gineco_vilareal_01",
                    "Joana Remísio",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "joana.remisio@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VISEU – cuf_viseu, h_viseu_01
        {
            List<String> h = Arrays.asList("cuf_viseu", "h_viseu_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gineco_viseu_01", new Medico(
                    "med_gineco_viseu_01",
                    "Sílvia Andrade",
                    "OM" + (ordem++),
                    hor,
                    "ginecologia-obstetrícia",
                    h,
                    "silvia.andrade@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }
// ============================
//      MEDICINA INTERNA
// ============================

// SANTARÉM – h_abrantes_01
        {
            List<String> h = Arrays.asList("h_abrantes_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_medint_santarem_01", new Medico(
                    "med_medint_santarem_01",
                    "Miguel Alvarenga",
                    "OM" + (ordem++),
                    hor,
                    "medicina_interna",
                    h,
                    "miguel.alvarenga@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BEJA – h_beja_01
        {
            List<String> h = Arrays.asList("h_beja_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_medint_beja_01", new Medico(
                    "med_medint_beja_01",
                    "João Pires",
                    "OM" + (ordem++),
                    hor,
                    "medicina_interna",
                    h,
                    "joao.pires@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGA – lusiadas_braga
        {
            List<String> h = Arrays.asList("lusiadas_braga");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_medint_braga_01", new Medico(
                    "med_medint_braga_01",
                    "Daniela Moreira",
                    "OM" + (ordem++),
                    hor,
                    "medicina_interna",
                    h,
                    "daniela.moreira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// CASTELO BRANCO – h_castelo_branco_01, luz_covilha
        {
            List<String> h = Arrays.asList("h_castelo_branco_01", "luz_covilha");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_medint_castelobranco_01", new Medico(
                    "med_medint_castelobranco_01",
                    "Rui Figueiredo",
                    "OM" + (ordem++),
                    hor,
                    "medicina_interna",
                    h,
                    "rui.figueiredo@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// COIMBRA – h_coimbra_01
        {
            List<String> h = Arrays.asList("h_coimbra_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_medint_coimbra_01", new Medico(
                    "med_medint_coimbra_01",
                    "António Mendes",
                    "OM" + (ordem++),
                    hor,
                    "medicina_interna",
                    h,
                    "antonio.mendes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// ÉVORA – h_evora_01, luz_evora
        {
            List<String> h = Arrays.asList("h_evora_01", "luz_evora");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_medint_evora_01", new Medico(
                    "med_medint_evora_01",
                    "Antonia Luz",
                    "OM" + (ordem++),
                    hor,
                    "medicina_interna",
                    h,
                    "antonia.luz@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// FARO – h_faro_01, lusiadas_albufeira, h_portimao_01
        {
            List<String> h = Arrays.asList("h_faro_01", "lusiadas_albufeira", "h_portimao_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_medint_faro_01", new Medico(
                    "med_medint_faro_01",
                    "Ricardo Palma",
                    "OM" + (ordem++),
                    hor,
                    "medicina_interna",
                    h,
                    "ricardo.palma@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// GUARDA – h_guarda_01
        {
            List<String> h = Arrays.asList("h_guarda_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_medint_guarda_01", new Medico(
                    "med_medint_guarda_01",
                    "Helena Branco",
                    "OM" + (ordem++),
                    hor,
                    "medicina_interna",
                    h,
                    "helena.branco@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LEIRIA – h_leiria_01
        {
            List<String> h = Arrays.asList("h_leiria_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_medint_leiria_01", new Medico(
                    "med_medint_leiria_01",
                    "Susana Teixeira",
                    "OM" + (ordem++),
                    hor,
                    "medicina_interna",
                    h,
                    "susana.teixeira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – lusiadas_lisboa, luz_lisboa
        {
            List<String> h = Arrays.asList("lusiadas_lisboa", "luz_lisboa");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_medint_lisboa_01", new Medico(
                    "med_medint_lisboa_01",
                    "Eduardo Sampaio",
                    "OM" + (ordem++),
                    hor,
                    "medicina_interna",
                    h,
                    "eduardo.sampaio@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTALEGRE – h_portalegre_01
        {
            List<String> h = Arrays.asList("h_portalegre_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_medint_portalegre_01", new Medico(
                    "med_medint_portalegre_01",
                    "Jose Rosado",
                    "OM" + (ordem++),
                    hor,
                    "medicina_interna",
                    h,
                    "jose.rosado@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTO – h_porto_01, lusiadas_porto
        {
            List<String> h = Arrays.asList("h_porto_01", "lusiadas_porto");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_medint_porto_01", new Medico(
                    "med_medint_porto_01",
                    "Catarina Leite",
                    "OM" + (ordem++),
                    hor,
                    "medicina_interna",
                    h,
                    "catarina.leite@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SETÚBAL – h_setubal_01, luz_setubal
        {
            List<String> h = Arrays.asList("h_setubal_01", "luz_setubal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_medint_setubal_01", new Medico(
                    "med_medint_setubal_01",
                    "Paulo Moreira",
                    "OM" + (ordem++),
                    hor,
                    "medicina_interna",
                    h,
                    "paulo.moreira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VILA REAL – h_vilareal_01, luz_vilareal
        {
            List<String> h = Arrays.asList("h_vilareal_01", "luz_vilareal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_medint_vilareal_01", new Medico(
                    "med_medint_vilareal_01",
                    "Nuno Silveira",
                    "OM" + (ordem++),
                    hor,
                    "medicina_interna",
                    h,
                    "nuno.silveira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VISEU – h_viseu_01
        {
            List<String> h = Arrays.asList("h_viseu_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_medint_viseu_01", new Medico(
                    "med_medint_viseu_01",
                    "Luísa Andrade",
                    "OM" + (ordem++),
                    hor,
                    "medicina_interna",
                    h,
                    "luisa.andrade@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        // ============================
//          NEUROLOGIA
// ============================

// AVEIRO – h_aveiro_01
        {
            List<String> h = Arrays.asList("h_aveiro_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_aveiro_01", new Medico(
                    "med_neuro_aveiro_01",
                    "Helena Marques",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "helena.marques@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BEJA – h_beja_01
        {
            List<String> h = Arrays.asList("h_beja_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_beja_01", new Medico(
                    "med_neuro_beja_01",
                    "André Lopes",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "andre.lopes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGA – h_braga_01, lusiadas_braga
        {
            List<String> h = Arrays.asList("h_braga_01", "lusiadas_braga");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_braga_01", new Medico(
                    "med_neuro_braga_01",
                    "Sofia Monteiro",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "sofia.monteiro@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// CASTELO BRANCO – h_das_beiras_01, luz_covilha
        {
            List<String> h = Arrays.asList("h_das_beiras_01", "luz_covilha");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_castelobranco_01", new Medico(
                    "med_neuro_castelobranco_01",
                    "Carla Rodrigues",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "carla.rodrigues@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// COIMBRA – h_coimbra_01, luz_coimbra
        {
            List<String> h = Arrays.asList("h_coimbra_01", "luz_coimbra");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_coimbra_01", new Medico(
                    "med_neuro_coimbra_01",
                    "Gabriel Figueiredo",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "gabriel.figueiredo@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// ÉVORA – luz_evora
        {
            List<String> h = Arrays.asList("luz_evora");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_evora_01", new Medico(
                    "med_neuro_evora_01",
                    "Carla Matos",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "carla.matos@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// FARO – h_faro_01, lusiadas_albufeira, h_portimao_01
        {
            List<String> h = Arrays.asList("h_faro_01", "lusiadas_albufeira", "h_portimao_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_faro_01", new Medico(
                    "med_neuro_faro_01",
                    "Madalena Serrano",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "madalena.serrano@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// GUARDA – h_guarda_01
        {
            List<String> h = Arrays.asList("h_guarda_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_guarda_01", new Medico(
                    "med_neuro_guarda_01",
                    "Helena Couto",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "helena.couto@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LEIRIA – h_leiria_01
        {
            List<String> h = Arrays.asList("h_leiria_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_leiria_01", new Medico(
                    "med_neuro_leiria_01",
                    "Susana Batista",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "susana.batista@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – luz_tvedras, cuf_torres_vedras
        {
            List<String> h = Arrays.asList(
                    "luz_tvedras",
                    "cuf_torres_vedras"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_lisboa_01", new Medico(
                    "med_neuro_lisboa_01",
                    "Lidia Vaz",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "lidia.vaz@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – cuf_cascais, cuf_tejo
        {
            List<String> h = Arrays.asList(
                    "cuf_cascais",
                    "cuf_tejo"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_lisboa_02", new Medico(
                    "med_neuro_lisboa_02",
                    "Ariana Pereira",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "ariana.pereira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTALEGRE – h_portalegre_01
        {
            List<String> h = Arrays.asList("h_portalegre_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_portalegre_01", new Medico(
                    "med_neuro_portalegre_01",
                    "Filipe Domingues",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "filipe.domingues@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTO – lusiadas_porto, cuf_arrifana_penafiel
        {
            List<String> h = Arrays.asList("lusiadas_porto", "cuf_arrifana_penafiel");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_porto_01", new Medico(
                    "med_neuro_porto_01",
                    "Catarina Leite",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "catarina.leite@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SANTARÉM – cuf_santarem, h_santarem_01
        {
            List<String> h = Arrays.asList("cuf_santarem", "h_santarem_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_santarem_01", new Medico(
                    "med_neuro_santarem_01",
                    "Patricia Ramos",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "patricia.ramos@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SETÚBAL – h_setubal_01
        {
            List<String> h = Arrays.asList("h_setubal_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_setubal_01", new Medico(
                    "med_neuro_setubal_01",
                    "Carla Nunes",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "carla.nunes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VIANA DO CASTELO – h_viana_01
        {
            List<String> h = Arrays.asList("h_viana_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_viana_01", new Medico(
                    "med_neuro_viana_01",
                    "Ines Carvalho",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "ines.carvalho@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VILA REAL – luz_vilareal
        {
            List<String> h = Arrays.asList("luz_vilareal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_vilareal_01", new Medico(
                    "med_neuro_vilareal_01",
                    "Joana Remísio",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "joana.remisio@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VISEU – cuf_viseu
        {
            List<String> h = Arrays.asList("cuf_viseu");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neuro_viseu_01", new Medico(
                    "med_neuro_viseu_01",
                    "Sílvia Paredes",
                    "OM" + (ordem++),
                    hor,
                    "neurologia",
                    h,
                    "silvia.paredes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }
// ============================
//        OFTALMOLOGIA
// ============================

// AVEIRO – luz_aveiro
        {
            List<String> h = Arrays.asList("luz_aveiro");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oftalmo_aveiro_01", new Medico(
                    "med_oftalmo_aveiro_01",
                    "Marina Duarte",
                    "OM" + (ordem++),
                    hor,
                    "oftalmologia",
                    h,
                    "marina.duarte@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTO – cuf_arrifana_penafiel
        {
            List<String> h = Arrays.asList("cuf_arrifana_penafiel");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oftalmo_porto_01", new Medico(
                    "med_oftalmo_porto_01",
                    "Gabriel Veloso",
                    "OM" + (ordem++),
                    hor,
                    "oftalmologia",
                    h,
                    "gabriel.veloso@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// CASTELO BRANCO – h_castelo_branco_01
        {
            List<String> h = Arrays.asList("h_castelo_branco_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oftalmo_castelobranco_01", new Medico(
                    "med_oftalmo_castelobranco_01",
                    "Sara Peixoto",
                    "OM" + (ordem++),
                    hor,
                    "oftalmologia",
                    h,
                    "sara.peixoto@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// COIMBRA – cuf_coimbra
        {
            List<String> h = Arrays.asList("cuf_coimbra");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oftalmo_coimbra_01", new Medico(
                    "med_oftalmo_coimbra_01",
                    "Leonor Almeida",
                    "OM" + (ordem++),
                    hor,
                    "oftalmologia",
                    h,
                    "leonor.almeida@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// ÉVORA – luz_evora
        {
            List<String> h = Arrays.asList("luz_evora");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oftalmo_evora_01", new Medico(
                    "med_oftalmo_evora_01",
                    "Catarina Esteves",
                    "OM" + (ordem++),
                    hor,
                    "oftalmologia",
                    h,
                    "catarina.esteves@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – cuf_descobertas, h_lisboa_01
        {
            List<String> h = Arrays.asList("cuf_descobertas", "h_lisboa_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oftalmo_lisboa_01", new Medico(
                    "med_oftalmo_lisboa_01",
                    "Mariana Queiroz",
                    "OM" + (ordem++),
                    hor,
                    "oftalmologia",
                    h,
                    "mariana.queiroz@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// MADEIRA – luz_funchal
        {
            List<String> h = Arrays.asList("luz_funchal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oftalmo_madeira_01", new Medico(
                    "med_oftalmo_madeira_01",
                    "Tiago Rebelo",
                    "OM" + (ordem++),
                    hor,
                    "oftalmologia",
                    h,
                    "tiago.rebelo@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SANTARÉM – cuf_santarem, h_santarem_01
        {
            List<String> h = Arrays.asList("cuf_santarem", "h_santarem_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oftalmo_santarem_01", new Medico(
                    "med_oftalmo_santarem_01",
                    "João Paiva",
                    "OM" + (ordem++),
                    hor,
                    "oftalmologia",
                    h,
                    "joao.paiva@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VIANA DO CASTELO – h_viana_01
        {
            List<String> h = Arrays.asList("h_viana_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oftalmo_viana_01", new Medico(
                    "med_oftalmo_viana_01",
                    "Victoria Reis",
                    "OM" + (ordem++),
                    hor,
                    "oftalmologia",
                    h,
                    "victoria.reis@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VILA REAL – h_vilareal_01
        {
            List<String> h = Arrays.asList("h_vilareal_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oftalmo_vilareal_01", new Medico(
                    "med_oftalmo_vilareal_01",
                    "Rita Morais",
                    "OM" + (ordem++),
                    hor,
                    "oftalmologia",
                    h,
                    "rita.morais@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


        // ============================
//      ONCOLOGIA MÉDICA
// ============================

// SANTARÉM – h_abrantes_01
        {
            List<String> h = Arrays.asList("h_abrantes_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_santarem_01", new Medico(
                    "med_onco_santarem_01",
                    "Clara Mendonça",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "clara.mendonca@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// AVEIRO – h_aveiro_01
        {
            List<String> h = Arrays.asList("h_aveiro_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_aveiro_01", new Medico(
                    "med_onco_aveiro_01",
                    "Sofia Laranjeira",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "sofia.laranjeira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BEJA – h_beja_01
        {
            List<String> h = Arrays.asList("h_beja_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_beja_01", new Medico(
                    "med_onco_beja_01",
                    "Joana Carrilho",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "joana.carrilho@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGA – h_braga_01, lusiadas_braga
        {
            List<String> h = Arrays.asList("h_braga_01", "lusiadas_braga");

            Set<String> diasOcupados = new HashSet<>();
            Map<String,Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_braga_01", new Medico(
                    "med_onco_braga_01",
                    "Laura Capelo",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "laura.capelo@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// CASTELO BRANCO – h_castelo_branco_01, h_covilha_01
        {
            List<String> h = Arrays.asList("h_castelo_branco_01", "h_covilha_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_castelobranco_01", new Medico(
                    "med_onco_castelobranco_01",
                    "Helena Salvador",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "helena.salvador@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// ÉVORA – luz_evora
        {
            List<String> h = Arrays.asList("luz_evora");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_evora_01", new Medico(
                    "med_onco_evora_01",
                    "Renata Godinho",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "renata.godinho@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// FARO – h_faro_01, h_portimao_01
        {
            List<String> h = Arrays.asList("h_faro_01", "h_portimao_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_faro_01", new Medico(
                    "med_onco_faro_01",
                    "Cristina Faria",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "cristina.faria@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// GUARDA – h_guarda_01
        {
            List<String> h = Arrays.asList("h_guarda_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_guarda_01", new Medico(
                    "med_onco_guarda_01",
                    "Mafalda Henriques",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "mafalda.henriques@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LEIRIA – h_leiria_01
        {
            List<String> h = Arrays.asList("h_leiria_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_leiria_01", new Medico(
                    "med_onco_leiria_01",
                    "Tânia Gomes",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "tania.gomes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – cuf_cascais, cuf_tejo, h_lisboa_01
        {
            List<String> h = Arrays.asList(
                    "cuf_cascais",
                    "cuf_tejo",
                    "h_lisboa_01"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_lisboa_01", new Medico(
                    "med_onco_lisboa_01",
                    "Carina Moreto",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "carina.moreto@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        {
            List<String> h = Arrays.asList(
                    "h_lisboa_01",
                    "lusiadas_lisboa",
                    "luz_arrabida"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_lisboa_02", new Medico(
                    "med_onco_lisboa_02",
                    "Catia Moreno",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "catia.moreno@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// MADEIRA – luz_funchal
        {
            List<String> h = Arrays.asList("luz_funchal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_madeira_01", new Medico(
                    "med_onco_madeira_01",
                    "Diana Nóbrega",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "diana.nobrega@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTO – h_porto_01, lusiadas_porto, cuf_arrifana_penafiel
        {
            List<String> h = Arrays.asList(
                    "h_porto_01",
                    "lusiadas_porto",
                    "cuf_arrifana_penafiel"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_porto_01", new Medico(
                    "med_onco_porto_01",
                    "Samuel Freire",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "samuel.freire@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VIANA – h_viana_01
        {
            List<String> h = Arrays.asList("h_viana_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_viana_01", new Medico(
                    "med_onco_viana_01",
                    "Helena Vilar",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "helena.vilar@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VILA REAL – h_vilareal_01, luz_vilareal
        {
            List<String> h = Arrays.asList("h_vilareal_01", "luz_vilareal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_vilareal_01", new Medico(
                    "med_onco_vilareal_01",
                    "Renato Peixoto",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "renato.peixoto@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VISEU – cuf_viseu
        {
            List<String> h = Arrays.asList("cuf_viseu");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_onco_viseu_01", new Medico(
                    "med_onco_viseu_01",
                    "Sílvia Romão",
                    "OM" + (ordem++),
                    hor,
                    "oncologia_médica",
                    h,
                    "silvia.romao@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

/// ============================
//          ORTOPEDIA
// ============================

// SANTARÉM – h_abrantes_01, h_santarem_01
        {
            List<String> h = Arrays.asList("h_abrantes_01", "h_santarem_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_santarem_01", new Medico(
                    "med_orto_santarem_01",
                    "Lucas Freire",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "lucas.freire@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// AVEIRO – h_aveiro_01
        {
            List<String> h = Arrays.asList("h_aveiro_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_aveiro_01", new Medico(
                    "med_orto_aveiro_01",
                    "Nuno Serrano",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "nuno.serrano@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BEJA – h_beja_01
        {
            List<String> h = Arrays.asList("h_beja_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_beja_01", new Medico(
                    "med_orto_beja_01",
                    "Ricardo Frias",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "ricardo.frias@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGA – lusiadas_braga
        {
            List<String> h = Arrays.asList("lusiadas_braga");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_braga_01", new Medico(
                    "med_orto_braga_01",
                    "Fábio Araújo",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "fabio.araujo@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// CASTELO BRANCO – h_covilha_01, h_das_beiras_01
        {
            List<String> h = Arrays.asList("h_covilha_01", "h_das_beiras_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_castelobranco_01", new Medico(
                    "med_orto_castelobranco_01",
                    "Mário Caetano",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "mario.caetano@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// CASTELO BRANCO – luz_covilha, h_das_beiras_01
        {
            List<String> h = Arrays.asList("luz_covilha", "h_das_beiras_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_castelobranco_02", new Medico(
                    "med_orto_castelobranco_02",
                    "João Miguel",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "joao.miguel@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// COIMBRA – cuf_coimbra, h_coimbra_01, luz_coimbra
        {
            List<String> h = Arrays.asList("cuf_coimbra", "h_coimbra_01", "luz_coimbra");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_coimbra_01", new Medico(
                    "med_orto_coimbra_01",
                    "Tiago Matias",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "tiago.matias@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// ÉVORA – h_evora_01, luz_evora
        {
            List<String> h = Arrays.asList("h_evora_01", "luz_evora");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_evora_01", new Medico(
                    "med_orto_evora_01",
                    "Rafael Moura",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "rafael.moura@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// FARO – lusiadas_albufeira, h_portimao_01
        {
            List<String> h = Arrays.asList("lusiadas_albufeira", "h_portimao_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_faro_01", new Medico(
                    "med_orto_faro_01",
                    "Bruno Reis",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "bruno.reis@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// GUARDA – h_guarda_01
        {
            List<String> h = Arrays.asList("h_guarda_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_guarda_01", new Medico(
                    "med_orto_guarda_01",
                    "Paulo Simões",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "paulo.simoes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LEIRIA – h_leiria_01
        {
            List<String> h = Arrays.asList("h_leiria_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_leiria_01", new Medico(
                    "med_orto_leiria_01",
                    "Hugo Botelho",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "hugo.botelho@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – cuf_tejo, h_lisboa_01, lusiadas_lisboa
        {
            List<String> h = Arrays.asList(
                    "cuf_tejo",
                    "h_lisboa_01",
                    "lusiadas_lisboa"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_lisboa_01", new Medico(
                    "med_orto_lisboa_01",
                    "Vasco Couto",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "vasco.couto@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – luz_arrabida, luz_lisboa, luz_tvedras
        {
            List<String> h = Arrays.asList(
                    "luz_arrabida",
                    "luz_lisboa",
                    "luz_tvedras"
            );

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_lisboa_02", new Medico(
                    "med_orto_lisboa_02",
                    "Luis Couto",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "luis.couto@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTALEGRE – h_portalegre_01
        {
            List<String> h = Arrays.asList("h_portalegre_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_portalegre_01", new Medico(
                    "med_orto_portalegre_01",
                    "Daniel Rosado",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "daniel.rosado@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTO – cuf_arrifana_penafiel
        {
            List<String> h = Arrays.asList("cuf_arrifana_penafiel");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_porto_01", new Medico(
                    "med_orto_porto_01",
                    "Gonçalo Taveira",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "goncalo.taveira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VIANA DO CASTELO – h_viana_01
        {
            List<String> h = Arrays.asList("h_viana_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_viana_01", new Medico(
                    "med_orto_viana_01",
                    "João Serpa",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "joao.serpa@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VILA REAL – h_vilareal_01
        {
            List<String> h = Arrays.asList("h_vilareal_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_vilareal_01", new Medico(
                    "med_orto_vilareal_01",
                    "Rui Machado",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "rui.machado@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VISEU – h_viseu_01
        {
            List<String> h = Arrays.asList("h_viseu_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_orto_viseu_01", new Medico(
                    "med_orto_viseu_01",
                    "Miguel Paredes",
                    "OM" + (ordem++),
                    hor,
                    "ortopedia",
                    h,
                    "miguel.paredes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        // ============================
//          PEDIATRIA
// ============================

// AVEIRO – h_aveiro_01, luz_aveiro
        {
            List<String> h = Arrays.asList("h_aveiro_01", "luz_aveiro");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_aveiro_01", new Medico(
                    "med_pedia_aveiro_01",
                    "Mariana Salgado",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "mariana.salgado@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BEJA – h_beja_01
        {
            List<String> h = Arrays.asList("h_beja_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_beja_01", new Medico(
                    "med_pedia_beja_01",
                    "Raquel Morgado",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "raquel.morgado@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGA – lusiadas_braga, luz_guimaraes
        {
            List<String> h = Arrays.asList("lusiadas_braga", "luz_guimaraes");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_braga_01", new Medico(
                    "med_pedia_braga_01",
                    "Vera Lencastre",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "vera.lencastre@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGANÇA – h_braganca_01
        {
            List<String> h = Arrays.asList("h_braganca_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_braganca_01", new Medico(
                    "med_pedia_braganca_01",
                    "Claudia Montez",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "claudia.montez@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// CASTELO BRANCO – h_covilha_01, h_das_beiras_01, luz_covilha
        {
            List<String> h = Arrays.asList("h_covilha_01", "h_das_beiras_01", "luz_covilha");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_castelobranco_01", new Medico(
                    "med_pedia_castelobranco_01",
                    "Diana Correia",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "diana.correia@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// COIMBRA – cuf_coimbra, h_coimbra_01
        {
            List<String> h = Arrays.asList("cuf_coimbra", "h_coimbra_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_coimbra_01", new Medico(
                    "med_pedia_coimbra_01",
                    "Bruna Catela",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "bruna.catela@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// COIMBRA – cuf_coimbra, luz_coimbra
        {
            List<String> h = Arrays.asList("cuf_coimbra", "luz_coimbra");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_coimbra_02", new Medico(
                    "med_pedia_coimbra_02",
                    "Amanda Silva",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "amanda.silva@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// FARO – lusiadas_albufeira
        {
            List<String> h = Arrays.asList("lusiadas_albufeira");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_faro_01", new Medico(
                    "med_pedia_faro_01",
                    "Beatriz Carvalhais",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "beatriz.carvalhais@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// GUARDA – h_guarda_01
        {
            List<String> h = Arrays.asList("h_guarda_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_guarda_01", new Medico(
                    "med_pedia_guarda_01",
                    "Samuel Peixão",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "samuel.peixao@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LEIRIA – h_leiria_01
        {
            List<String> h = Arrays.asList("h_leiria_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_leiria_01", new Medico(
                    "med_pedia_leiria_01",
                    "Ana Estrela",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "ana.estrela@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – cuf_cascais, luz_lisboa
        {
            List<String> h = Arrays.asList("cuf_cascais", "luz_lisboa");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_lisboa_01", new Medico(
                    "med_pedia_lisboa_01",
                    "Tiago Amado",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "tiago.amado@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – lusiadas_lisboa, luz_arrabida, luz_tvedras
        {
            List<String> h = Arrays.asList("lusiadas_lisboa", "luz_arrabida", "luz_tvedras");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_lisboa_02", new Medico(
                    "med_pedia_lisboa_02",
                    "Alexandra Melo",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "alexandra.melo@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// MADEIRA – luz_funchal
        {
            List<String> h = Arrays.asList("luz_funchal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_madeira_01", new Medico(
                    "med_pedia_madeira_01",
                    "Helder Brandão",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "helder.brandao@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTALEGRE – h_portalegre_01
        {
            List<String> h = Arrays.asList("h_portalegre_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_portalegre_01", new Medico(
                    "med_pedia_portalegre_01",
                    "Rui Neves",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "rui.neves@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTO – cuf_porto, h_porto_01
        {
            List<String> h = Arrays.asList("cuf_porto", "h_porto_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_porto_01", new Medico(
                    "med_pedia_porto_01",
                    "Nelson Ramalho",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "nelson.ramalho@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SANTARÉM – h_santarem_01
        {
            List<String> h = Arrays.asList("h_santarem_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_santarem_01", new Medico(
                    "med_pedia_santarem_01",
                    "Luís Fragoso",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "luis.fragoso@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SETÚBAL – h_setubal_01
        {
            List<String> h = Arrays.asList("h_setubal_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_setubal_01", new Medico(
                    "med_pedia_setubal_01",
                    "João Valença",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "joao.valenca@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VIANA DO CASTELO – h_viana_01
        {
            List<String> h = Arrays.asList("h_viana_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_viana_01", new Medico(
                    "med_pedia_viana_01",
                    "Miguel Custódio",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "miguel.custodio@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VILA REAL – h_vilareal_01, luz_vilareal
        {
            List<String> h = Arrays.asList("h_vilareal_01", "luz_vilareal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_vilareal_01", new Medico(
                    "med_pedia_vilareal_01",
                    "Hélder Morgado",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "helder.morgado@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VISEU – h_viseu_01
        {
            List<String> h = Arrays.asList("h_viseu_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pedia_viseu_01", new Medico(
                    "med_pedia_viseu_01",
                    "Carlos Manso",
                    "OM" + (ordem++),
                    hor,
                    "pediatria",
                    h,
                    "carlos.manso@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        // ============================
//          UROLOGIA
// ============================

// BRAGA – h_braga_01, lusiadas_braga, luz_guimaraes
        {
            List<String> h = Arrays.asList("h_braga_01", "lusiadas_braga", "luz_guimaraes");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_braga_01", new Medico(
                    "med_uro_braga_01",
                    "Rafael Montenegro",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "rafael.montenegro@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGANÇA – h_braganca_01
        {
            List<String> h = Arrays.asList("h_braganca_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_braganca_01", new Medico(
                    "med_uro_braganca_01",
                    "Diogo Estevão",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "diogo.estevao@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// CASTELO BRANCO – h_covilha_01
        {
            List<String> h = Arrays.asList("h_covilha_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_castelobranco_01", new Medico(
                    "med_uro_castelobranco_01",
                    "Gustavo Farinha",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "gustavo.farinha@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// COIMBRA – h_coimbra_01, luz_coimbra
        {
            List<String> h = Arrays.asList("h_coimbra_01", "luz_coimbra");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_coimbra_01", new Medico(
                    "med_uro_coimbra_01",
                    "Pedro Madureira",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "pedro.madureira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// ÉVORA – h_evora_01
        {
            List<String> h = Arrays.asList("h_evora_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_evora_01", new Medico(
                    "med_uro_evora_01",
                    "Tomás Vale",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "tomas.vale@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// FARO – lusiadas_albufeira
        {
            List<String> h = Arrays.asList("lusiadas_albufeira");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_faro_01", new Medico(
                    "med_uro_faro_01",
                    "Ricardo Meireles",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "ricardo.meireles@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// GUARDA – h_guarda_01
        {
            List<String> h = Arrays.asList("h_guarda_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_guarda_01", new Medico(
                    "med_uro_guarda_01",
                    "Miguel Taveira",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "miguel.taveira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LEIRIA – h_leiria_01
        {
            List<String> h = Arrays.asList("h_leiria_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_leiria_01", new Medico(
                    "med_uro_leiria_01",
                    "Joel Barcelos",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "joel.barcelos@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – cuf_tejo, h_lisboa_01, luz_arrabida
        {
            List<String> h = Arrays.asList("cuf_tejo", "h_lisboa_01", "luz_arrabida");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_lisboa_01", new Medico(
                    "med_uro_lisboa_01",
                    "Henrique Valente",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "henrique.valente@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – luz_lisboa, luz_tvedras, cuf_torres_vedras
        {
            List<String> h = Arrays.asList("luz_lisboa", "luz_tvedras", "cuf_torres_vedras");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_lisboa_02", new Medico(
                    "med_uro_lisboa_02",
                    "Gonçalo Martins",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "goncalo.martins@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// MADEIRA – luz_funchal
        {
            List<String> h = Arrays.asList("luz_funchal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_madeira_01", new Medico(
                    "med_uro_madeira_01",
                    "Daniel Afonso",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "daniel.afonso@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTALEGRE – h_portalegre_01
        {
            List<String> h = Arrays.asList("h_portalegre_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_portalegre_01", new Medico(
                    "med_uro_portalegre_01",
                    "Marco Coelho",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "marco.coelho@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTO – cuf_arrifana_penafiel, cuf_porto
        {
            List<String> h = Arrays.asList("cuf_arrifana_penafiel", "cuf_porto");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_porto_01", new Medico(
                    "med_uro_porto_01",
                    "Rui Valongo",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "rui.valongo@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SANTARÉM – h_santarem_01
        {
            List<String> h = Arrays.asList("h_santarem_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_santarem_01", new Medico(
                    "med_uro_santarem_01",
                    "André Mourato",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "andre.mourato@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SETÚBAL – h_setubal_01
        {
            List<String> h = Arrays.asList("h_setubal_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_setubal_01", new Medico(
                    "med_uro_setubal_01",
                    "Fernando Mota",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "fernando.mota@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VIANA DO CASTELO – h_viana_01
        {
            List<String> h = Arrays.asList("h_viana_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_viana_01", new Medico(
                    "med_uro_viana_01",
                    "Alexandre Serra",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "alexandre.serra@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VILA REAL – luz_vilareal
        {
            List<String> h = Arrays.asList("luz_vilareal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_vilareal_01", new Medico(
                    "med_uro_vilareal_01",
                    "Maurício Moreira",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "mauricio.moreira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VISEU – h_viseu_01
        {
            List<String> h = Arrays.asList("h_viseu_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_uro_viseu_01", new Medico(
                    "med_uro_viseu_01",
                    "Eduardo Rosário",
                    "OM" + (ordem++),
                    hor,
                    "urologia",
                    h,
                    "eduardo.rosario@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        // ============================
//         HEMATOLOGIA
// ============================


// AVEIRO – luz_aveiro
        {
            List<String> h = Arrays.asList("luz_aveiro");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_hema_aveiro_01", new Medico(
                    "med_hema_aveiro_01",
                    "Beatriz Candeias",
                    "OM" + (ordem++),
                    hor,
                    "hematologia",
                    h,
                    "beatriz.candeias@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


// ÉVORA – h_evora_01
        {
            List<String> h = Arrays.asList("h_evora_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_hema_evora_01", new Medico(
                    "med_hema_evora_01",
                    "Leonor Barreto",
                    "OM" + (ordem++),
                    hor,
                    "hematologia",
                    h,
                    "leonor.barreto@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


// FARO – h_faro_01, h_portimao_01
        {
            List<String> h = Arrays.asList("h_faro_01", "h_portimao_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_hema_faro_01", new Medico(
                    "med_hema_faro_01",
                    "Eduarda Monteiro",
                    "OM" + (ordem++),
                    hor,
                    "hematologia",
                    h,
                    "eduarda.monteiro@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


// LEIRIA – h_leiria_01
        {
            List<String> h = Arrays.asList("h_leiria_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_hema_leiria_01", new Medico(
                    "med_hema_leiria_01",
                    "Patrícia Vilarinho",
                    "OM" + (ordem++),
                    hor,
                    "hematologia",
                    h,
                    "patricia.vilarinho@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


// LISBOA – cuf_cascais, luz_arrabida
        {
            List<String> h = Arrays.asList("cuf_cascais", "luz_arrabida");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_hema_lisboa_01", new Medico(
                    "med_hema_lisboa_01",
                    "Renata Silveira",
                    "OM" + (ordem++),
                    hor,
                    "hematologia",
                    h,
                    "renata.silveira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


// PORTALEGRE – h_portalegre_01
        {
            List<String> h = Arrays.asList("h_portalegre_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_hema_portalegre_01", new Medico(
                    "med_hema_portalegre_01",
                    "César Valente",
                    "OM" + (ordem++),
                    hor,
                    "hematologia",
                    h,
                    "cesar.valente@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


// PORTO – cuf_porto, lusiadas_porto, cuf_arrifana_penafiel
        {
            List<String> h = Arrays.asList("cuf_porto", "lusiadas_porto", "cuf_arrifana_penafiel");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_hema_porto_01", new Medico(
                    "med_hema_porto_01",
                    "Tiago Mendes",
                    "OM" + (ordem++),
                    hor,
                    "hematologia",
                    h,
                    "tiago.mendes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


// SANTARÉM – cuf_santarem, h_abrantes_01, h_santarem_01
        {
            List<String> h = Arrays.asList("cuf_santarem", "h_abrantes_01", "h_santarem_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_hema_santarem_01", new Medico(
                    "med_hema_santarem_01",
                    "Fábio Travassos",
                    "OM" + (ordem++),
                    hor,
                    "hematologia",
                    h,
                    "fabio.travassos@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


// SETÚBAL – h_setubal_01, luz_setubal
        {
            List<String> h = Arrays.asList("h_setubal_01", "luz_setubal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_hema_setubal_01", new Medico(
                    "med_hema_setubal_01",
                    "Hugo Carvalheira",
                    "OM" + (ordem++),
                    hor,
                    "hematologia",
                    h,
                    "hugo.carvalheira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


// VILA REAL – h_vilareal_01
        {
            List<String> h = Arrays.asList("h_vilareal_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_hema_vilareal_01", new Medico(
                    "med_hema_vilareal_01",
                    "Gonçalo Furtado",
                    "OM" + (ordem++),
                    hor,
                    "hematologia",
                    h,
                    "goncalo.furtado@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


        // ============================
//        PNEUMOLOGIA
// ============================


// COIMBRA – cuf_coimbra
        {
            List<String> h = Arrays.asList("cuf_coimbra");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pneumo_coimbra_01", new Medico(
                    "med_pneumo_coimbra_01",
                    "Vera Baptista",
                    "OM" + (ordem++),
                    hor,
                    "pneumologia",
                    h,
                    "vera.baptista@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


// CASTELO BRANCO – h_das_beiras_01
        {
            List<String> h = Arrays.asList("h_das_beiras_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_pneumo_cbranco_01", new Medico(
                    "med_pneumo_cbranco_01",
                    "Rita Sampaio",
                    "OM" + (ordem++),
                    hor,
                    "pneumologia",
                    h,
                    "rita.sampaio@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        // CASTELO BRANCO – h_das_beiras_01
        {
            List<String> h = Arrays.asList("h_das_beiras_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) {
                hor.put(x, gerarHorarioAleatorio(diasOcupados));
            }

            data.put("med_psico_cbranco_01", new Medico(
                    "med_psico_cbranco_01",
                    "Cláudia Moura",
                    "OM" + (ordem++),
                    hor,
                    "psicologia",
                    h,
                    "claudia.moura@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// AVEIRO – h_aveiro_01, luz_aveiro
        {
            List<String> h = Arrays.asList("h_aveiro_01", "luz_aveiro");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_psiq_aveiro_01", new Medico(
                    "med_psiq_aveiro_01",
                    "Vítor Mendonça",
                    "OM" + (ordem++),
                    hor,
                    "psiquiatria",
                    h,
                    "vitor.mendonca@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGA – h_braga_01, luz_guimaraes
        {
            List<String> h = Arrays.asList("h_braga_01", "luz_guimaraes");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_psiq_braga_01", new Medico(
                    "med_psiq_braga_01",
                    "Helena Craveiro",
                    "OM" + (ordem++),
                    hor,
                    "psiquiatria",
                    h,
                    "helena.craveiro@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGANÇA – h_braganca_01
        {
            List<String> h = Arrays.asList("h_braganca_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_psiq_braganca_01", new Medico(
                    "med_psiq_braganca_01",
                    "Eduardo Simas",
                    "OM" + (ordem++),
                    hor,
                    "psiquiatria",
                    h,
                    "eduardo.simas@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// CASTELO BRANCO – h_das_beiras_01
        {
            List<String> h = Arrays.asList("h_das_beiras_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_psiq_cbranco_01", new Medico(
                    "med_psiq_cbranco_01",
                    "Célia Arantes",
                    "OM" + (ordem++),
                    hor,
                    "psiquiatria",
                    h,
                    "celia.arantes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// COIMBRA – h_coimbra_01
        {
            List<String> h = Arrays.asList("h_coimbra_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_psiq_coimbra_01", new Medico(
                    "med_psiq_coimbra_01",
                    "Luís Andrade",
                    "OM" + (ordem++),
                    hor,
                    "psiquiatria",
                    h,
                    "luis.andrade@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – h_lisboa_01, luz_lisboa, cuf_torres_vedras
        {
            List<String> h = Arrays.asList("h_lisboa_01", "luz_lisboa", "cuf_torres_vedras");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_psiq_lisboa_01", new Medico(
                    "med_psiq_lisboa_01",
                    "Mariana Ventura",
                    "OM" + (ordem++),
                    hor,
                    "psiquiatria",
                    h,
                    "mariana.ventura@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// MADEIRA – luz_funchal
        {
            List<String> h = Arrays.asList("luz_funchal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_psiq_madeira_01", new Medico(
                    "med_psiq_madeira_01",
                    "Leonardo Vasques",
                    "OM" + (ordem++),
                    hor,
                    "psiquiatria",
                    h,
                    "leonardo.vasques@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTALEGRE – h_portalegre_01
        {
            List<String> h = Arrays.asList("h_portalegre_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_psiq_portalegre_01", new Medico(
                    "med_psiq_portalegre_01",
                    "Rui Castanho",
                    "OM" + (ordem++),
                    hor,
                    "psiquiatria",
                    h,
                    "rui.castanho@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SANTARÉM – h_santarem_01
        {
            List<String> h = Arrays.asList("h_santarem_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_psiq_santarem_01", new Medico(
                    "med_psiq_santarem_01",
                    "Sandra Rosário",
                    "OM" + (ordem++),
                    hor,
                    "psiquiatria",
                    h,
                    "sandra.rosario@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VISEU – h_viseu_01
        {
            List<String> h = Arrays.asList("h_viseu_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_psiq_viseu_01", new Medico(
                    "med_psiq_viseu_01",
                    "Isabel Nóbrega",
                    "OM" + (ordem++),
                    hor,
                    "psiquiatria",
                    h,
                    "isabel.nobrega@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        // COIMBRA – cuf_coimbra
        {
            List<String> h = Arrays.asList("cuf_coimbra");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oto_coimbra_01", new Medico(
                    "med_oto_coimbra_01",
                    "Laura Estevão",
                    "OM" + (ordem++),
                    hor,
                    "otorrinolaringologia",
                    h,
                    "laura.estevao@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – cuf_descobertas, h_lisboa_01
        {
            List<String> h = Arrays.asList("cuf_descobertas", "h_lisboa_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oto_lisboa_01", new Medico(
                    "med_oto_lisboa_01",
                    "Ricardo Teles",
                    "OM" + (ordem++),
                    hor,
                    "otorrinolaringologia",
                    h,
                    "ricardo.teles@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SANTARÉM – h_abrantes_01
        {
            List<String> h = Arrays.asList("h_abrantes_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oto_santarem_01", new Medico(
                    "med_oto_santarem_01",
                    "Sílvia Montez",
                    "OM" + (ordem++),
                    hor,
                    "otorrinolaringologia",
                    h,
                    "silvia.montez@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGANÇA – h_braganca_01
        {
            List<String> h = Arrays.asList("h_braganca_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oto_braganca_01", new Medico(
                    "med_oto_braganca_01",
                    "André Morgado",
                    "OM" + (ordem++),
                    hor,
                    "otorrinolaringologia",
                    h,
                    "andre.morgado@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LEIRIA – h_leiria_01
        {
            List<String> h = Arrays.asList("h_leiria_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oto_leiria_01", new Medico(
                    "med_oto_leiria_01",
                    "Vasco Carapeto",
                    "OM" + (ordem++),
                    hor,
                    "otorrinolaringologia",
                    h,
                    "vasco.carapeto@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTALEGRE – h_portalegre_01
        {
            List<String> h = Arrays.asList("h_portalegre_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oto_portalegre_01", new Medico(
                    "med_oto_portalegre_01",
                    "Luís Frazão",
                    "OM" + (ordem++),
                    hor,
                    "otorrinolaringologia",
                    h,
                    "luis.frazao@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGA – luz_guimaraes
        {
            List<String> h = Arrays.asList("luz_guimaraes");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_oto_braga_01", new Medico(
                    "med_oto_braga_01",
                    "Rita Fonseca",
                    "OM" + (ordem++),
                    hor,
                    "otorrinolaringologia",
                    h,
                    "rita.fonseca@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        // SANTARÉM – cuf_santarem
        {
            List<String> h = Arrays.asList("cuf_santarem");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_imag_santarem_01", new Medico(
                    "med_imag_santarem_01",
                    "Carolina Frazão",
                    "OM" + (ordem++),
                    hor,
                    "imagiologia",
                    h,
                    "carolina.frazao@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// CASTELO BRANCO – h_castelo_branco_01
        {
            List<String> h = Arrays.asList("h_castelo_branco_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_imag_castelobranco_01", new Medico(
                    "med_imag_castelobranco_01",
                    "Nádia Raposo",
                    "OM" + (ordem++),
                    hor,
                    "imagiologia",
                    h,
                    "nadia.raposo@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        // PORTO – cuf_arrifana_penafiel
        {
            List<String> h = Arrays.asList("cuf_arrifana_penafiel");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gastro_porto_01", new Medico(
                    "med_gastro_porto_01",
                    "Nuno Ferraz",
                    "OM" + (ordem++),
                    hor,
                    "gastrenterologia",
                    h,
                    "nuno.ferraz@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – cuf_torres_vedras
        {
            List<String> h = Arrays.asList("cuf_torres_vedras");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gastro_lisboa_01", new Medico(
                    "med_gastro_lisboa_01",
                    "Marcos Vieira",
                    "OM" + (ordem++),
                    hor,
                    "gastrenterologia",
                    h,
                    "marcos.vieira@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VISEU – cuf_viseu
        {
            List<String> h = Arrays.asList("cuf_viseu");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gastro_viseu_01", new Medico(
                    "med_gastro_viseu_01",
                    "João Patrício",
                    "OM" + (ordem++),
                    hor,
                    "gastrenterologia",
                    h,
                    "joao.patricio@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// FARO – h_portimao_01
        {
            List<String> h = Arrays.asList("h_portimao_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gastro_faro_01", new Medico(
                    "med_gastro_faro_01",
                    "Catarina Fialho",
                    "OM" + (ordem++),
                    hor,
                    "gastrenterologia",
                    h,
                    "catarina.fialho@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }
// PORTO – cuf_arrifana_penafiel, cuf_porto
        {
            List<String> h = Arrays.asList("cuf_arrifana_penafiel", "cuf_porto");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_mg_porto_01", new Medico(
                    "med_mg_porto_01",
                    "Paulo Trindade",
                    "OM" + (ordem++),
                    hor,
                    "medicina_geral",
                    h,
                    "paulo.trindade@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – cuf_descobertas, cuf_tejo, cuf_torres_vedras
        {
            List<String> h = Arrays.asList("cuf_descobertas", "cuf_tejo", "cuf_torres_vedras");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_mg_lisboa_01", new Medico(
                    "med_mg_lisboa_01",
                    "Rogério Cunha",
                    "OM" + (ordem++),
                    hor,
                    "medicina_geral",
                    h,
                    "rogerio.cunha@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SANTARÉM – cuf_santarem
        {
            List<String> h = Arrays.asList("cuf_santarem");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_mg_santarem_01", new Medico(
                    "med_mg_santarem_01",
                    "Elisa Correia",
                    "OM" + (ordem++),
                    hor,
                    "medicina_geral",
                    h,
                    "elisa.correia@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

        // LISBOA – cuf_cascais, cuf_descobertas, cuf_tejo
        {
            List<String> h = Arrays.asList("cuf_cascais", "cuf_descobertas", "cuf_tejo");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neurocir_lisboa_01", new Medico(
                    "med_neurocir_lisboa_01",
                    "Sérgio Matias",
                    "OM" + (ordem++),
                    hor,
                    "neurocirurgia",
                    h,
                    "sergio.matias@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// PORTO – cuf_porto, h_porto_01
        {
            List<String> h = Arrays.asList("cuf_porto", "h_porto_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neurocir_porto_01", new Medico(
                    "med_neurocir_porto_01",
                    "Mateus Ribeiro",
                    "OM" + (ordem++),
                    hor,
                    "neurocirurgia",
                    h,
                    "mateus.ribeiro@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SANTARÉM – cuf_santarem, h_abrantes_01
        {
            List<String> h = Arrays.asList("cuf_santarem", "h_abrantes_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neurocir_santarem_01", new Medico(
                    "med_neurocir_santarem_01",
                    "Hélder Carrizo",
                    "OM" + (ordem++),
                    hor,
                    "neurocirurgia",
                    h,
                    "helder.carrizo@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VISEU – cuf_viseu
        {
            List<String> h = Arrays.asList("cuf_viseu");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neurocir_viseu_01", new Medico(
                    "med_neurocir_viseu_01",
                    "Gonçalo Pires",
                    "OM" + (ordem++),
                    hor,
                    "neurocirurgia",
                    h,
                    "goncalo.pires@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// AVEIRO – h_aveiro_01
        {
            List<String> h = Arrays.asList("h_aveiro_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neurocir_aveiro_01", new Medico(
                    "med_neurocir_aveiro_01",
                    "César Magalhães",
                    "OM" + (ordem++),
                    hor,
                    "neurocirurgia",
                    h,
                    "cesar.magalhaes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BEJA – h_beja_01
        {
            List<String> h = Arrays.asList("h_beja_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neurocir_beja_01", new Medico(
                    "med_neurocir_beja_01",
                    "Rui Barradas",
                    "OM" + (ordem++),
                    hor,
                    "neurocirurgia",
                    h,
                    "rui.barradas@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGA – h_braga_01
        {
            List<String> h = Arrays.asList("h_braga_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neurocir_braga_01", new Medico(
                    "med_neurocir_braga_01",
                    "Mário Azevedo",
                    "OM" + (ordem++),
                    hor,
                    "neurocirurgia",
                    h,
                    "mario.azevedo@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// CASTELO BRANCO – h_castelo_branco_01, h_covilha_01
        {
            List<String> h = Arrays.asList("h_castelo_branco_01", "h_covilha_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neurocir_cbranco_01", new Medico(
                    "med_neurocir_cbranco_01",
                    "Ana Beirante",
                    "OM" + (ordem++),
                    hor,
                    "neurocirurgia",
                    h,
                    "ana.beirante@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// COIMBRA – h_coimbra_01
        {
            List<String> h = Arrays.asList("h_coimbra_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neurocir_coimbra_01", new Medico(
                    "med_neurocir_coimbra_01",
                    "Ricardo Pombal",
                    "OM" + (ordem++),
                    hor,
                    "neurocirurgia",
                    h,
                    "ricardo.pombal@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// FARO – h_faro_01
        {
            List<String> h = Arrays.asList("h_faro_01");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_neurocir_faro_01", new Medico(
                    "med_neurocir_faro_01",
                    "Alexandre Toscano",
                    "OM" + (ordem++),
                    hor,
                    "neurocirurgia",
                    h,
                    "alexandre.toscano@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


        // PORTO – lusiadas_porto
        {
            List<String> h = Arrays.asList("lusiadas_porto");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gen_porto_01", new Medico(
                    "med_gen_porto_01",
                    "Inês Vasconcelos",
                    "OM" + (ordem++),
                    hor,
                    "genética_médica",
                    h,
                    "ines.vasconcelos@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// LISBOA – luz_arrabida, luz_lisboa
        {
            List<String> h = Arrays.asList("luz_arrabida", "luz_lisboa");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gen_lisboa_01", new Medico(
                    "med_gen_lisboa_01",
                    "Sofia Flores",
                    "OM" + (ordem++),
                    hor,
                    "genética_médica",
                    h,
                    "sofia.flores@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// COIMBRA – luz_coimbra
        {
            List<String> h = Arrays.asList("luz_coimbra");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gen_coimbra_01", new Medico(
                    "med_gen_coimbra_01",
                    "Sara Bragança",
                    "OM" + (ordem++),
                    hor,
                    "genética_médica",
                    h,
                    "sara.braganca@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// BRAGA – luz_guimaraes
        {
            List<String> h = Arrays.asList("luz_guimaraes");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gen_braga_01", new Medico(
                    "med_gen_braga_01",
                    "Helena Paredes",
                    "OM" + (ordem++),
                    hor,
                    "genética_médica",
                    h,
                    "helena.paredes@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// SETÚBAL – luz_setubal
        {
            List<String> h = Arrays.asList("luz_setubal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gen_setubal_01", new Medico(
                    "med_gen_setubal_01",
                    "Patrícia Salgado",
                    "OM" + (ordem++),
                    hor,
                    "genética_médica",
                    h,
                    "patricia.salgado@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// VILA REAL – luz_vilareal
        {
            List<String> h = Arrays.asList("luz_vilareal");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_gen_vilareal_01", new Medico(
                    "med_gen_vilareal_01",
                    "Leonor Andrade",
                    "OM" + (ordem++),
                    hor,
                    "genética_médica",
                    h,
                    "leonor.andrade@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }

// COIMBRA – luz_coimbra (Cirurgia Plástica)
        {
            List<String> h = Arrays.asList("luz_coimbra");

            Set<String> diasOcupados = new HashSet<>();
            Map<String, Horario> hor = new HashMap<>();
            for (String x : h) hor.put(x, gerarHorarioAleatorio(diasOcupados));

            data.put("med_cplast_coimbra_01", new Medico(
                    "med_cplast_coimbra_01",
                    "Mafalda Henriques",
                    "OM" + (ordem++),
                    hor,
                    "cirurgia_plástica",
                    h,
                    "mafalda.henriques@pocketdoctor.pt",
                    gerarTelefone()
            ));
        }


        //enviar para a bd
        for (String key : data.keySet()) {
            db.collection("Medico")
                    .document(key)
                    //.set(data.get(key), SetOptions.merge())
                    .set(data.get(key))
                    .addOnSuccessListener(a -> Log.d("MEDICO", key + " enviado"))
                    .addOnFailureListener(e -> Log.e("MEDICO", key + " erro", e));
        }

        Toast.makeText(this, "Médicos enviados!", Toast.LENGTH_LONG).show();
    }



}

