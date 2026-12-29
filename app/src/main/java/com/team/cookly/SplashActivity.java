package com.team.cookly;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.firebase.auth.FirebaseAuth;
import com.team.cookly.databinding.ActivitySplashBinding;
import com.team.cookly.utils.SplashRouter;

public class SplashActivity extends AppCompatActivity {
    private ActivitySplashBinding binding;
    private static final long SPLASH_DELAY_MS = 1500;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable navigateRunnable = this::navigate;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivitySplashBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        handler.postDelayed(navigateRunnable, SPLASH_DELAY_MS);
 }

    private void navigate() {
        boolean signedIn = FirebaseAuth.getInstance().getCurrentUser() != null;

        switch (SplashRouter.decide(signedIn)) {
            case HOME:
                // الإنتقال للشاشة الرئيسية عند تجهيزها
//                startActivity(new Intent(this, HomeScreen.class));
                break;
            case LOGIN:
            default:
                startActivity(new Intent(this, MainActivity.class));
                break;
        }
        finish();
    }
    @Override
    protected void onDestroy() {
        handler.removeCallbacks(navigateRunnable);
        super.onDestroy();
    }
}