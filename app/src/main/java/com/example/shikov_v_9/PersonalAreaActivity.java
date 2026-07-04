package com.example.shikov_v_9;

import android.content.Intent;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Html;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PersonalAreaActivity extends AppCompatActivity {

    private TextView tvGreeting;
    private TextView tvQrCount;
    private TextView tvFavCount;
    private TextView tvBannerSubtitle;
    private ImageButton btnLogout;
    private ImageButton btnHistory;
    private Button btnScan;

    private String userName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.personal_area);

        userName = getIntent().getStringExtra("username");
        if (userName == null || userName.isEmpty()) {
            userName = "User";
        }

        tvGreeting = findViewById(R.id.tv_greeting);
        tvQrCount = findViewById(R.id.tv_qr_count);
        tvFavCount = findViewById(R.id.tv_fav_count);
        tvBannerSubtitle = findViewById(R.id.tv_banner_subtitle);
        btnLogout = findViewById(R.id.btn_logout);
        btnHistory = findViewById(R.id.btn_history);
        btnScan = findViewById(R.id.btn_scan);

        String greetingText = "Привет, <font color='#3498DB'>" + userName + "</font>!";
        tvGreeting.setText(Html.fromHtml(greetingText, Html.FROM_HTML_MODE_LEGACY));

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(PersonalAreaActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });

        btnHistory.setOnClickListener(v -> {
            Intent intent = new Intent(PersonalAreaActivity.this, SettingActivity.class);
            startActivity(intent);
        });

        btnScan.setOnClickListener(v -> {
            try {
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivity(intent);
            } catch (Exception e) {
                try {
                    Intent intentStill = new Intent(MediaStore.INTENT_ACTION_STILL_IMAGE_CAMERA);
                    startActivity(intentStill);
                } catch (Exception ex) {
                    Toast.makeText(this, "Не удалось открыть камеру: " + ex.getMessage(), Toast.LENGTH_LONG).show();
                }
            }
        });

        updateStats();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateStats();
    }

    private void updateStats() {
        tvQrCount.setText("20");
        tvFavCount.setText("47");
    }

}
