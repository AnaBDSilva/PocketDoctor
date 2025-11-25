package pt.ubi.pdm.pocketdoctor.utilizador;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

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

     //enviarHospitaisParaFirestore();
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
                "h_cb_01",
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

        data.put("h_ponte_lima_01", new Hospital(
                "h_ponte_lima_01",
                "Hospital Conde de Bertiandos",
                "Ponte de Lima", "Viana do Castelo",
                "Rua do Hospital",
                "4990-078",
                41.76740608486002, -8.579314198901638,
                true, false,
                "+351 258 909 500"
        ));
        data.put("h_fafe_01", new Hospital(
                "h_fafe_01",
                "Hospital São José de Fafe",
                "Fafe", "Braga",
                "Rua 1º de Dezembro",
                "4820-139",
                41.45014469882038, -8.169357878003138,
                true, false,
                "+351 253 700 130"
        ));

        data.put("h_amarante_01", new Hospital(
                "h_amarante_01",
                "Hospital De São Gonçalo - Unidade Local de Saúde Tâmega e Sousa",
                "Amarante", "Porto",
                "Rua da Lama 76",
                "4600-758",
                41.262598, -8.082624,
                true, false,
                "+351 255 410 500"
        ));

        data.put("h_chaves_01", new Hospital(
                "h_chaves_01",
                "Unidade Hospitalar de Chaves",
                "Chaves", "Vila Real",
                "AV. Francisco Sá Carneiro",
                "5400-673",
                41.743314674191645, -7.476736855819101,
                true, false,
                "+351 276 340 500"
        ));

        data.put("h_lamego_01", new Hospital(
                "h_lamego_01",
                "Unidade Hospitalar de Lamego",
                "Lamego", "Viseu",
                "Lamego",
                "",
                41.08340353360362, -7.795296364521813,
                true, false,
                "+351 254 609 500"
        ));

        data.put("h_mirandela_01", new Hospital(
                "h_mirandela_01",
                "Unidade Hospitalar de Mirandela",
                "Mirandela", "Bragança",
                "Av. Nossa Senhora do Amparo",
                "5370-210",
                41.485078720271815, -7.189672637582394,
                true, false,
                "+351 278 260 500"
        ));

        data.put("h_pedro_hispano_01", new Hospital(
                "h_pedro_hispano_01",
                "Hospital Pedro Hispano",
                "Matosinhos", "Porto",
                "Rua Dr. Eduardo Torres",
                "4464-513",
                41.18158339565233, -8.66331276452855,
                true, false,
                "+351 229 391 000"
        ));

        data.put("h_gaia_01", new Hospital(
                "h_gaia_01",
                "Hospital Eduardo Santos Silva",
                "Vila Nova de Gaia", "Porto",
                "Rua Conceição Fernandes",
                "4434-502",
                41.106479637715935, -8.591781293921548,
                true, false,
                "+351 227 865 100"
        ));


        data.put("h_espinho_01", new Hospital(
                "h_espinho_01",
                "Centro Hospitalar de Vila Nova de Gaia/Espinho (antigo Hospital Nossa Senhora da Ajuda)",
                "Espinho", "Aveiro",
                "Rua 37",
                "4500-328",
                41.0141002412912, -8.635809496133641,
                true, false,
                "+351 227 335 900"
        ));
        data.put("h_tondela_01", new Hospital(
                "h_tondela_01",
                "Hospital de Cândido de Figueiredo",
                "Tondela", "Viseu",
                "Av. Geral Humberto Delgado",
                "3460-525",
                40.51710790505229, -8.082833820316035,
                true, false,
                "+351 232 819 060"
        ));


        data.put("h_seia_01", new Hospital(
                "h_seia_01",
                "Hospital de Seia",
                "Seia", "Guarda",
                "Av. Dona Alexandrina F. Albergaria 22",
                "6270-464",
                40.42116898932501, -7.696110164500831,
                true, false,
                "+351 238 310 100"
        ));

        data.put("h_covilha_01", new Hospital(
                "h_covilha_01",
                "Hospital Pêro da Covilhã",
                "Covilhã", "Castelo Branco",
                "Alameda Pêro da Covilhã",
                "6200-251",
                40.2659803801761, -7.492390291502459,
                true, false,
                "+351 275 330 000"
        ));

        data.put("h_das_beiras_01", new Hospital(
                "h_das_beiras_01",
                "Hospital Privado das Beiras",
                "Covilhã", "Castelo Branco",
                "Rua Diamantino Alves da Costa, 4",
                "6200-803",
                40.27841344781696, -7.494392464448328,
                false, true,
                "+351 275 240 952"
        ));


        data.put("h_fundao_01", new Hospital(
                "h_fundao_01",
                "Hospital do Fundão",
                "Fundão", "Castelo Branco",
                "Rua Doutor Adolfo Portela, Av. Adolfo Portela 32",
                "6230-288",
                40.135106554803244, -7.5007911710946,
                true, false,
                "+351 275 779 000"
        ));

        data.put("h_abrantes_01", new Hospital(
                "h_abrantes_01",
                "Hospital de Abrantes",
                "Abrantes", "Santarém",
                "Largo Eng. Bioucas",
                "2200-202",
                39.45628300924607, -8.199072230645458,
                true, false,
                "+351 241 360 700"
        ));

        data.put("h_abrantes_02", new Hospital(
                "h_abrantes_01",
                "Hospital Doutor Manoel Constâncio",
                "Abrantes", "Santarém",
                "",
                "2200-202",
                39.456254396353124, -8.19848756923307,
                true, false,
                "+351 241 360 700"
        ));


        data.put("h_tomar_01", new Hospital(
                "h_tomar_01",
                "Hospital Nossa Senhora da Graça - Tomar",
                "Tomar", "Santarém",
                "Av. Maria de Lourdes Mello e Castro",
                "2300-625",
                39.61017217562763, -8.39538026927198,
                true, false,
                "+351 249 329 100"
        ));

        data.put("h_entruncamento_01", new Hospital(
                "h_entroncamento_01",
                "Hospital São João Baptista",
                "Entroncamento", "Santarem",
                "Av. Maria de Lourdes Mello e Castro",
                "2300-625",
                39.61017217562763, -8.39538026927198,
                true, false,
                "+351 249 329 100"
        ));


        data.put("h_portimao_01", new Hospital(
                "h_portimao_01",
                "Hospital de Portimão",
                "Portimão", "Faro",
                "R. Dr. Sousa Martins",
                "8500-338",
                37.15562056828397, -8.539477813444371,
                true, false,
                "+351 282 450 300"
        ));




        data.put("h_lagos_01", new Hospital(
                "h_lagos_01",
                "Hospital de Lagos",
                "Lagos", "Faro",
                "Av. Dom Sebastião",
                "8600-65",
                37.09814673421505, -8.682037142282956,
                true, false,
                "+351 282 770 100"
        ));



        //Hospitais CUF
        data.put("cuf_arrifana_penafiel", new Hospital(
                "cuf_arrifana_penafiel",
                "Hospital CUF Arrifana de Sousa – Penafiel",
                "Porto", "Penafiel",
                "Rua Fonte do Carvalho, 4560-466",
                "4560-466",

                41.20880521493903,

                -8.284964245403954,
                true, true,
                "+351 255 249 500"));

        data.put("cuf_cascais", new Hospital(
                "cuf_cascais",
                "Hospital CUF Cascais",
                "Lisboa", "Cascais",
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
                "Santarém", "Santarém",
                "Rua Nova, Santarém",
                "2005-321",

                39.242558893690564,

                -8.703679784622224,
                true, true,
                "+351 243 240 240"));

        data.put("cuf_sintra", new Hospital(
                "cuf_sintra",
                "Hospital CUF Sintra",
                "Lisboa", "Sintra",
                "Av. Raul Solnado 8 e 8A",
                "2710-204",

                38.78130488985915,

                -9.353065671138314,
                true, true,
                "+351 211 144 850"));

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
                "Lisboa", "Torres Vedras",
                "Rua João Carlos Júnior, 5",
                "2560-253",
                39.08043329629075,

                39.08043329629075,
                true, true,
                "+351 261 008 000"));

        data.put("cuf_trindade_porto", new Hospital(
                "cuf_trindade_porto",
                "Hospital CUF Trindade",
                "Porto", "Porto",
                "Zona da Trindade",
                "",
                41.151821562199586,

                -8.609734984623495,
                true, true,
                "+351 222 075 900"));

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


        data.put("cuf_açores_01", new Hospital(
                "cuf_açores_01",
                "Hospital CUF Açores",
                "Lagoa, São Miguel,", "Açores",
                "Alameda do Conhecimento 3",
                "9560-421",
                37.749354364300636, -25.58293554226018,
                false, true,
                "+351 210 003 900"
        ));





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
                "Vila Nova de Gaia"," Porto",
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
                "Ilha da Madeira", "Funchal",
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
                32.65462622662376,

                -16.914105757608212,
                true, true,
                "+351 266 760 630"));



        data.put("luz_guimaraes", new Hospital(
                "luz_guimaraes",
                "Hospital da Luz Guimarães",
                "Guimarães", "Braga",
                "Alameda dos Desportos Santiago de Candoso",
                "4835-235",
                41.429983870532276, -8.322172057634857,
                true, true,
                "+351 217 104 400"));

        data.put("luz_oeiras", new Hospital(
                "luz_oeiras",
                "Hospital da Luz Oeiras",
                "Oeiras", "Lisboa",
                "R. Coro Santo Amaro Oeiras",
                "2780-379",
                38.70204106468522, -9.305498586488607,
                true, true,
                "+351 217 104 400"));

        data.put("luz_oia", new Hospital(
                "luz_oia",
                "Hospital da Luz Oiã",
                "Oia", "Aveiro",
                "Rua Dr. Ângelo Graça",
                "3770-908",
                40.54341610954545, -8.537342024332546,
                true, true,
                "+351 217 104 400"));



        data.put("luz_povoa", new Hospital(
                "luz_povoa",
                "Hospital da Luz Póvoa de Varzim",
                "Porto", "Póvoa de Varzim",
                "R. de Dom Manuel I 183",
                "4490-592",
                41.39484051472013, -8.763881915794999,
                true, true,
                "+351 217 104 400"));

        data.put("luz_setubal", new Hospital(
                "luz_setubal",
                "Hospital da Luz Setúbal",
                "Setúbal", "Setúbal",
                "EN10 km 37",
                "2900-722",
                38.53409171488654, -8.909054363839818,
                true, true,
                "+351 217 104 400"));

        data.put("luz_vilareal", new Hospital(
                "luz_vilareal",
                "Hospital da Luz Vila Real",
                "Vila Real", "Vila Real",
                "AV. Carvalho Araújo",
                "5000-657",
                41.29650497953196, -7.746326385175138,
                true, true,
                "+351 217 104 400"));




        data.put("luz_torres_vedras_01", new Hospital(
                "luz_tvedras_01",
                "Hospital da Luz Torres Vedras",
                "Torres Vedras", "Lisboa",
                "Rua Fernando Vicente",
                "2560-017",
                38.75749919273992, -9.174836132996269,
                false, true,
                "+351 261 319 300"
        ));


        data.put("luz_povoa_01", new Hospital(
                "luz_povoa_01",
                "Hospital da Luz Póvoa de Varzim",
                "Póvoa de Varzim", "Porto",
                "Rua Dom Manuel 1",
                "44490-592",
                41.394325870619184, -8.763956971094542,
                false, true,
                "+351 252 298 400"
        ));


        //Lusiadas

        data.put("lusiadas_lisboa_01", new Hospital(
                "lusiadas_lisboa_01",
                "Hospital Lusíadas Lisboa",
                "Lisboa", "Lisboa",
                "Rua Abílio Mendes",
                "1500-458",
                38.74979404814971, -9.179606944887832,
                true, true,
                "+351 210 025 200"
        ));

        data.put("lusiadas_braga_01", new Hospital(
                "lusiadas_braga_01",
                "Hospital Lusíadas Braga",
                "Braga", "Braga",
                "Rua Abílio Mendes",
                "1500-458",
                38.749710375333294, -9.17956402954239,
                true, true,
                "+351 210 025 200"
        ));

        data.put("lusiadas_porto_01", new Hospital(
                "lusiadas_porto_01",
                "Hospital Lusíadas Porto",
                "Porto", "Porto",
                "Av. da Boavista,",
                "4050-115",
                41.236662301636336, -8.618102877850287,
                true, true,
                "+351 210 025 200"
        ));

        data.put("lusiadas_santa_maria_01", new Hospital(
                "lusiadas_santa_maria_01",
                "Hospital Lusíadas Santa Maria da Feira",
                "Santa Maria da Feira", "Porto",
                "Rua Prof. Doutor Serafim Pinto Guimarães,",
                "4520-103",
                40.928405878765474, -8.572109842256369,
                true, true,
                "+351 226 085 580"
        ));

        data.put("lusiadas_paços_de_ferreira_01", new Hospital(
                "lusiadas_paços_de_ferreira_01",
                "Hospital Lusíadas Paços de Ferreira",
                "Paços de Ferreira", "Porto",
                "R. Ferrara Plaza",
                " 4590-073",
                41.284687910728614, -8.3600710158745,
                true, true,
                "+351 226 085 580"
        ));

        data.put("lusiadas_maia_01", new Hospital(
                "lusiadas_maia_01",
                "Hospital Lusíadas Maia",
                "Maia", "Porto",
                "Estr. Real nº 95, Lugar das Guardeiras",
                " 4470-274",
                41.256417052759126, -8.65311004658579,
                true, true,
                "+351 226 085 580"
        ));

        data.put("lusiadas_amadora_01", new Hospital(
                "lusiadas_amadora_01",
                "Hospital Lusíadas Amadora",
                "Amadora", "Lisboa",
                "Av. dos Hospitais Civis de Lisboa 8",
                " 2724-002",
                38.74873828759696, -9.229520728793691,
                true, true,
                "+351 214 999 380"
        ));

        data.put("lusiadas_campera_01", new Hospital(
                "lusiadas_campera_01",
                "Hospital Lusíadas Amadora",
                "Carregado", "Lisboa",
                "Estr. Nacional 3",
                " 2580-491",
                39.02883536987781, -8.967212709537183,
                true, true,
                "+351 211v547 471"
        ));

        data.put("lusiadas_albufeira_01", new Hospital(
                "lusiadas_albufeira_01",
                "Hospital Lusíadas Albufeira",
                "Albufeira", "Algarve",
                "R. da Correeira",
                " 8200-112",
                37.10324703341872, -8.233311355768624,
                true, true,
                "+351 211v547 471"
        ));



        data.put("lusiadas_porto_01", new Hospital(
                "lusiadas_porto_01",
                "Hospital Lusíadas Porto",
                "Porto", "Porto",
                "Av. da Boavista 171",
                "4050-115",
                41.158020006194974, -8.625901131311265,
                true, true,
                "+351 226 070 900"
        ));




        for (String key : data.keySet()) {
            db.collection("Hospital")
                    .document(key)
                    //.set(data.get(key))
                    .set(data.get(key), SetOptions.merge())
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
