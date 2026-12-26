package com.team.cookly;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.team.cookly.databinding.FragmentLoginBinding;
import com.team.cookly.utils.InputValidator;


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
        String email = binding.etEmail.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();

        if (!InputValidator.isValidEmail(email)) {
            binding.etEmail.setError("Enter a valid email");
            return;
        }
        if (!InputValidator.isNotEmpty(password)) {
            binding.etPassword.setError("Password is required");
            return;
        }

        binding.progressBar.setVisibility(View.VISIBLE);
        binding.btnSignIn.setEnabled(false);

        firebaseAuth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener(result -> {
                    saveEmail(email);
                    binding.progressBar.setVisibility(View.GONE);
                    if (getActivity() != null) {
                        startActivity(new Intent(requireContext(), HomeScreen.class));
                        getActivity().finishAffinity();
                    }
                    Toast.makeText(requireActivity(), "Signed in successfully", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    binding.progressBar.setVisibility(View.GONE);
                    binding.btnSignIn.setEnabled(true);
                    Toast.makeText(requireActivity(), "Wrong email or password", Toast.LENGTH_SHORT).show();
                });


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