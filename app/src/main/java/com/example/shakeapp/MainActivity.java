package com.example.shakeapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.graphics.Color;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.widget.RelativeLayout;
import android.view.View;
import java.util.Random;
public class MainActivity extends AppCompatActivity implements SensorEventListener{
    SensorManager sensormanager;
    Sensor sensor;
    RelativeLayout routlayout;
    private float lastx,lasty,lastz;
    private int threshold = 500 ;
    private long lasttime;
    private Random random;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        routlayout=findViewById(R.id.main);
        sensormanager=(SensorManager) getSystemService(SENSOR_SERVICE);
        if (sensormanager!=null){
            sensor = sensormanager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);

        }
    }
    @Override
    public void onResume(){
        super.onResume();
        if(sensor !=null){
            sensormanager.registerListener(this, sensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }
    @Override
    public void onPause(){
        super.onPause();
        sensormanager.unregisterListener(this);
    }
    @Override
    public void onSensorChanged(SensorEvent event){
        long current_time = System.currentTimeMillis();
        if((current_time - lasttime) > 100){
            long dif_time = current_time - lasttime;
            lasttime = current_time;
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];
            float speed =Math.abs(x+y+z - lastx - lasty -lastz)/dif_time * 10000;
            if(speed>threshold){
                changeBackgroundColor();
            }
            lastx=x;
            lasty=y;
            lastz=z;
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int i) {

    }

    void changeBackgroundColor(){
        random=new Random();
        int color = Color.rgb(random.nextInt(256),random.nextInt(256),random.nextInt(256));
        routlayout.setBackgroundColor(color);

    }
}