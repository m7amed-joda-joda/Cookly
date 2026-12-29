package com.team.cookly;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.cloudinary.android.MediaManager;
import com.cloudinary.android.callback.ErrorInfo;
import com.cloudinary.android.callback.UploadCallback;
import com.team.cookly.databinding.FragmentRegisterBinding;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.team.cookly.utils.InputValidator;

import android.net.Uri;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.Fragment;

import java.util.HashMap;
import java.util.Map;

public class fragment_register extends Fragment {

    FragmentRegisterBinding binding;

    private FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
    private FirebaseFirestore firestore = FirebaseFirestore.getInstance();
    private Uri UriImageSelected = null;

    public fragment_register() {
    }

    public static fragment_register newInstance(String param1, String param2) {
        fragment_register fragment = new fragment_register();
        Bundle args = new Bundle();

        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentRegisterBinding.inflate(inflater, container, false);

        binding.uploadImageCL.setOnClickListener(v -> pickImage.launch("image/*"));
        binding.btnRegister.setOnClickListener(v -> onRegisterClicked());
        binding.youHaveAccount.setOnClickListener(v ->
                requireActivity().getSupportFragmentManager().popBackStack());

        return binding.getRoot();
    }

    private void onRegisterClicked() {
        String name = getTextFromEditText(binding.etName);
        String email = getTextFromEditText(binding.etEmail);
        String password = getTextFromEditText(binding.etPassword);
        String country = binding.spCountry.getSelectedItem().toString();

        if (!validate(name, email, password)) return;

        setLoading(true);
        uploadImage(name, email, password, country);
    }

    private boolean validate(String name, String email, String password) {
        binding.tilName.setError(null);
        binding.tilEmail.setError(null);
        binding.passwordCON.setError(null);

        if (InputValidator.isValidName(name)) {
            binding.tilName.setError("Name is required");
            return false;
        }
        if (InputValidator.isValidEmail(email)) {
            binding.tilEmail.setError("Enter a valid email");
            return false;
        }
        if (InputValidator.isValidPassword(password)) {
            binding.passwordCON.setError("At least 8 characters");
            return false;
        }
        if (binding.spCountry.getSelectedItemPosition() == 0) {
            Toast.makeText(getContext(), "Please select your country", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (UriImageSelected == null) {
            Toast.makeText(getContext(), "Please select a profile photo", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    private void uploadImage(String name, String email, String password, String country) {
        MediaManager.get().upload(UriImageSelected)
                .unsigned("unsigned_profiles")
                .callback(new UploadCallback() {
                    @Override
                    public void onStart(String id) {
                    }

                    @Override
                    public void onProgress(String id, long b, long t) {
                    }

                    @Override
                    public void onReschedule(String id, ErrorInfo e) {
                    }

                    @Override
                    public void onSuccess(String id, Map result) {
                        String url = (String) result.get("secure_url");
                        createAccount(name, email, password, country, url);
                    }

                    @Override
                    public void onError(String id, ErrorInfo error) {
                        if (!isAdded() || getContext() == null) return;
                        setLoading(false);
                        Toast.makeText(getContext(),
                                "Photo upload failed. Please try again.",
                                Toast.LENGTH_SHORT).show();
                    }
                }).dispatch();
    }

    private void createAccount(String name, String email, String password,
                               String country, String photoUrl) {
        firebaseAuth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener(result ->
                        saveUser(result.getUser(), name, email, country, photoUrl))
                .addOnFailureListener(e -> {
                    if (!isAdded() || getContext() == null) return;
                    setLoading(false);

                    if (e instanceof FirebaseAuthUserCollisionException) {
                        binding.tilEmail.setError("This email is already registered");
                    } else {
                        Toast.makeText(getContext(),
                                "Registration failed: " + e.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void saveUser(FirebaseUser user, String name, String email,
                          String country, String photoUrl) {
        Map<String, Object> userData = new HashMap<>();
        userData.put("id", user.getUid());
        userData.put("name", name);
        userData.put("email", email);
        userData.put("country", country);
        userData.put("imageUri", photoUrl);

        firestore.collection("users").document(user.getUid()).set(userData)
                .addOnSuccessListener(v -> {
                    setLoading(false);
                    Toast.makeText(getContext(),
                            "Account created successfully",
                            Toast.LENGTH_SHORT).show();

                    if (getActivity() != null) {
                        startActivity(new Intent(requireContext(), HomeScreen.class));
                        getActivity().finishAffinity();
                    }
                })
                .addOnFailureListener(e -> {
                    if (!isAdded() || binding == null) return;

                    if (user != null) {
                        user.delete();
                    }

                    setLoading(false);
                    Toast.makeText(getContext(),
                            "Could not save your data. Please try again.",
                            Toast.LENGTH_SHORT).show();
                });
    }

    private void setLoading(boolean loading) {
        binding.progressBarRegister.setVisibility(
                loading ? View.VISIBLE : View.GONE);
        binding.btnRegister.setEnabled(!loading);
    }

    private String getTextFromEditText(
            com.google.android.material.textfield.TextInputEditText et) {
        return et.getText() == null ? "" : et.getText().toString().trim();
    }

    private final ActivityResultLauncher<String> pickImage =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    UriImageSelected = uri;
                    binding.ivProfile.setImageURI(uri);
                }
            });

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}