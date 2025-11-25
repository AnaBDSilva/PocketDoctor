package pt.ubi.pdm.pocketdoctor;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import java.util.ArrayList;
import java.util.Date;

public class HomeFragment extends Fragment {
    private static final String ARG_USER_ID = "user_id01";
    private String userId;

    public HomeFragment() {
        // Required empty public constructor
    }
    public static HomeFragment newInstance(String userId) {
        HomeFragment fragment = new HomeFragment();
        Bundle args = new Bundle();
        args.putString(ARG_USER_ID, userId );
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            userId = getArguments().getString(ARG_USER_ID);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        Button BTconsult = (Button) view.findViewById(R.id.BTconsult);
        Button BTexam = (Button) view.findViewById(R.id.BTexam);
        Button BTmedicine = (Button) view.findViewById(R.id.BTmedicine);

        BTconsult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setCurrentFragment(CurrConsultFragment.newInstance(userId));
            }
        });

        BTexam.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setCurrentFragment(CurrExamFragment.newInstance(userId));
            }
        });

        BTmedicine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //CHANGEEEEE TO THE MEDICINE THING WHEN IT EXISTS
                setCurrentFragment(new CurrConsultFragment());
            }
        });

        return view;
    }

    //mudar do fragmento atual para o certo
    private void setCurrentFragment(Fragment fragment) {
        getParentFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }
}