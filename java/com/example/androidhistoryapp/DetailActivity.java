package com.example.androidhistoryapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    // INAYOS DITO: Idinagdag ang "onCreate(" na nawala kanina
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ImageView detailImage = findViewById(R.id.detailImage);
        TextView detailTitle = findViewById(R.id.detailTitle);
        TextView detailDescription = findViewById(R.id.detailDescription);

        // Kuhanin ang data na ipinasa mula sa MainActivity gamit ang Intent
        String name = getIntent().getStringExtra("version_name");
        String description = getIntent().getStringExtra("version_desc");
        int imageId = getIntent().getIntExtra("version_image", R.mipmap.ic_launcher);

        // I-set ang nakuuhang data sa mga Views
        detailTitle.setText(name);
        detailDescription.setText(description);
        detailImage.setImageResource(imageId);

        // Opsyonal: Palitan ang pangalan ng Toolbar sa taas base sa pinindot
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(name);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Back button
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish(); // Isara ang activity na ito kapag pinindot ang back sa toolbar
        return true;
    }
}