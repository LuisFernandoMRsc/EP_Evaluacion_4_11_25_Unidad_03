package com.example.ep_evaluacion_4_11_25_unidad_3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;


public class ActivityFragmentAcelerometro extends Fragment implements SensorEventListener {
    private SensorManager sensorManager;
    RecyclerView recicler;
    private  Sensor acelerometro, giroscopio;
    ValoresAcelerometro valores[];
    private  TextView txtValorA, txtValorB, txtValorC,txtMovimiento;
    @Override
    public void onAttach(@NonNull Context context){
        super.onAttach(context);
        sensorManager=(SensorManager) context.getSystemService(context.SENSOR_SERVICE);
        if(sensorManager !=null){
            acelerometro =sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
            giroscopio=sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE);
        }
    }

    @SuppressLint("MissingInflatedId")
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstance){
        View view =inflater.inflate(R.layout.fragment_activity_acelerometro,container, false);
        txtValorA=view.findViewById(R.id.txtValorA);
        txtValorB=view.findViewById(R.id.txtValorB);
        txtValorC=view.findViewById(R.id.txtValorC);
        txtMovimiento=view.findViewById(R.id.txtMovimiento);
        recicler=view.findViewById(R.id.recicler);
        return view;
    }
    @Override
    public void onResume(){
        super.onResume();
        if (acelerometro != null) {
            sensorManager.registerListener(this,acelerometro,SensorManager.SENSOR_DELAY_UI);
        }
    }
    @Override
    public void onPause() {
        super.onPause();
        // Detener el sensor cuando el fragment no está visible
        sensorManager.unregisterListener(this);
    }
    public void onSensorChanged(SensorEvent event){
        float  x=event.values[0];
        float y=event.values[1];
        float z=event.values[2  ];
        float v=(float)(9.8);
        txtValorA.setText(String.format("X: %.2f", x));
        txtValorB.setText(String.format("Y: %.2f", y));
        txtValorC.setText(String.format("Z: %.2f", z));

        float movimiento = ((float) Math.sqrt(x*x + y*y + z*z)-v);

            if (movimiento<=0.01){
                txtMovimiento.setText("movimiento suave "+movimiento);


            }
            else  {
                txtMovimiento.setText("movimiento Brusco "+movimiento);

            }


    }
    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }
}