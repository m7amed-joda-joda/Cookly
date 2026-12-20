package com.team.cookly;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.firebase.auth.FirebaseAuth;
import com.team.cookly.databinding.FragmentLoginBinding;


public class fragment_login extends Fragment {


    private FragmentLoginBinding binding;
    private FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();


    public fragment_login() {
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentLoginBinding.inflate(inflater, container, false);

        SharedPreferences prefs = requireActivity().getSharedPreferences("cookly", Context.MODE_PRIVATE);
        String savedEmail = prefs.getString("email", "");
        binding.etEmail.setText(savedEmail);
        binding.cbRemember.setChecked(!savedEmail.isEmpty());

        binding.btnSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                login();
            }
        });


//        binding.tvRegister.setOnClickListener(v -> {
//            requireActivity().getSupportFragmentManager().beginTransaction()
//                    .replace(R.id.container, new fragment_register())
//                    .addToBackStack(null)
//                    .commit();
//        });


        return binding.getRoot();
    }

    private void login() {

    }


    private void saveEmail(String email) {
        SharedPreferences prefs = requireActivity().getSharedPreferences("cookly", Context.MODE_PRIVATE);
        if (binding.cbRemember.isChecked()) {
            prefs.edit().putString("email", email).apply();
        } else {
            prefs.edit().remove("email").apply();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}