package pt.ubi.pdm.pocketdoctor;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MarcarconsultaFragment extends Fragment {

    private String MAPS_API_KEY;
    private HospitalAdapter hospitalAdapter;
    private FusedLocationProviderClient fusedLocationProviderClient;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_marcarconsulta, container, false);

        MAPS_API_KEY = getString(R.string.maps_api_key);

        RecyclerView rv = view.findViewById(R.id.rvHospitais);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));

        hospitalAdapter = new HospitalAdapter(new ArrayList<>(), hospital -> {
            Toast.makeText(requireContext(),
                    "Selecionou: " + hospital.getNome(), Toast.LENGTH_SHORT).show();
        });

        rv.setAdapter(hospitalAdapter);

        buscarHospitais();

        return view;
    }

    private void buscarHospitais() {

        fusedLocationProviderClient =
                LocationServices.getFusedLocationProviderClient(requireContext());

        if (ActivityCompat.checkSelfPermission(requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(requireActivity(),
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1001);

            return;
        }

        fusedLocationProviderClient.getLastLocation().addOnSuccessListener(location -> {

            if (location == null) {
                Toast.makeText(requireContext(),
                        "Não foi possível obter localização", Toast.LENGTH_SHORT).show();
                return;
            }

            double userLat = location.getLatitude();
            double userLng = location.getLongitude();

            Log.d("GPS", "Localização: " + userLat + "," + userLng);

            String url = "https://maps.googleapis.com/maps/api/place/nearbysearch/json?" +
                    "location=" + userLat + "," + userLng +
                    "&radius=2000" +
                    "&keyword=hospital+privado"+
                    "&key=" + MAPS_API_KEY;

            RequestQueue queue = Volley.newRequestQueue(requireContext());

            JsonObjectRequest request = new JsonObjectRequest(
                    Request.Method.GET,
                    url,
                    null,
                    response -> {

                        Log.d("GOOGLE_RESPONSE", response.toString()); // 👈 ADICIONADO

                        List<Hospital> lista = new ArrayList<>();

                        try {
                            JSONArray results = response.getJSONArray("results");

                            for (int i = 0; i < results.length(); i++) {
                                JSONObject obj = results.getJSONObject(i);

                                String placeId = obj.getString("place_id");
                                String nome = obj.optString("name", "Sem nome");
                                String morada = obj.optString("vicinity", "Sem morada");



                                JSONObject geometry = obj
                                        .getJSONObject("geometry")
                                        .getJSONObject("location");

                                double lat = geometry.getDouble("lat");
                                double lng = geometry.getDouble("lng");


                                float[] dist = new float[1];
                                Location.distanceBetween(userLat, userLng, lat, lng, dist);
                                double distanciaKm = dist[0] / 1000.0;

                                lista.add(new Hospital(
                                        placeId, nome, morada,
                                        lat, lng, distanciaKm
                                ));
                            }

                            hospitalAdapter.updateList(lista);

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    },
                    error -> {
                        Log.e("GOOGLE_ERROR", "Erro na API Places: " + error.toString()); // 👈 ADICIONADO
                        error.printStackTrace();
                    }
            );


            queue.add(request);
        });
    }
}
