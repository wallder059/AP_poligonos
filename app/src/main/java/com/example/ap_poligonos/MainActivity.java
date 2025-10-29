package com.example.ap_poligonos;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback { private GoogleMap myMap;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_distancias);

        SupportMapFragment mapFragment =(SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        myMap = googleMap;

        LatLng SantaCruz= new LatLng(-17.78629,-63.18117);
        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(SantaCruz,20));

        //cordenadas del poligono
        LatLng punto1 = new LatLng(-17.7850,-63.1830);
        LatLng punto2 = new LatLng(-17.7850,-63.1790);
        LatLng punto3 = new LatLng(-17.7880,-63.1790);
        LatLng punto4 = new LatLng(-17.7880,-63.1830);

        //dibujar poligono
        PolygonOptions polygonOptions = new PolygonOptions()
                .add(punto1,punto2,punto3,punto4)
                .strokeColor(0xFFFF0000)
                .fillColor(0x7FF0000)
                .strokeWidth(5);
        myMap.addPolygon(polygonOptions);

        //agregar marcador a cada vertice
        agregarMarcador(punto1, "ubicacion1");
        agregarMarcador(punto2, "ubicacion2");
        agregarMarcador(punto3, "ubicacion3");
        agregarMarcador(punto4, "ubicacion4");


    }

    private void agregarMarcador(LatLng posicion,String titulo) {
        myMap.addMarker(new MarkerOptions()
                .position(posicion)
                .title(titulo)
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_CYAN)));

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }
}