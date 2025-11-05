package com.example.intencje;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ThirdActivity extends AppCompatActivity {

    private Button Szukaj, Stop;
    private TextView Szerokosc, Dlugosc;
    private LocationManager locManager;
    private LocationListener listener;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_third);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Szukaj = findViewById(R.id.Szukaj);
        Stop = findViewById(R.id.Stop);
        Szerokosc = findViewById(R.id.Szerokosc);
        Dlugosc = findViewById(R.id.Dlugosc);
        locManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);


        listener = new LocationListener() {
            @Override
            public void onLocationChanged(@NonNull Location location) {
                String szer = String.valueOf(location.getLatitude());
                String dlug = String.valueOf(location.getLongitude());

                Szerokosc.setText("Szerokość: " + szer);
                Dlugosc.setText("Długość: " + dlug);
            }
        };
        Szukaj.setOnClickListener(v -> {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                    != PackageManager.PERMISSION_GRANTED &&
                    ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                            != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 100);
                return;
            }
            locManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 2000, 1, listener);
            Szukaj.setEnabled(false);
            Stop.setEnabled(true);
        });


        Stop.setOnClickListener(v -> {
            locManager.removeUpdates(listener);
            Szukaj.setEnabled(true);
            Stop.setEnabled(false);
        });


        Stop.setEnabled(false);
    }
}
