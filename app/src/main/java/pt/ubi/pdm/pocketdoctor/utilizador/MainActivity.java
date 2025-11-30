package pt.ubi.pdm.pocketdoctor.utilizador;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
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

        //enviarHospitaisParaFirestore();
//     enviarEspecialidadesParaFirestore();
        //enviarTudo();
        //carregarIconesEspecialidades();

        FirebaseAuth auth = FirebaseAuth.getInstance();
        if(auth.getCurrentUser() != null){
            Intent intent = new Intent(MainActivity.this, MainMenuActivity.class);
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
}

