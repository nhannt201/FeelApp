package btec.nextstep.ifeeldigital;

import android.Manifest;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.firebase.analytics.FirebaseAnalytics;


public class ScreenIntro extends AppCompatActivity {
    //TextView intro;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
         //       WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.screen_intro);
        //intro = findViewById(R.id.txtIntro);
        FirebaseAnalytics.getInstance(this);

        checkPermit();

    }


    private void checkPermit() {
        Thread myThread = new Thread(){
            @Override
            public void run() {
                try {
                    sleep(1000);
                    if(ContextCompat.checkSelfPermission(ScreenIntro.this, Manifest.permission.RECORD_AUDIO)
                            + ContextCompat.checkSelfPermission(
                            ScreenIntro.this,Manifest.permission.INTERNET)
                            != PackageManager.PERMISSION_GRANTED){

                        Intent intent2 = new Intent(getApplicationContext(), home_activity.class);
                        startActivity(intent2);
                        // Do something, when permissions not granted
                        if(ActivityCompat.shouldShowRequestPermissionRationale(
                                ScreenIntro.this,Manifest.permission.RECORD_AUDIO)
                                || ActivityCompat.shouldShowRequestPermissionRationale(
                                ScreenIntro.this,Manifest.permission.INTERNET)){

                            Intent intent = new Intent(getApplicationContext(), home_activity.class);
                            startActivity(intent);

                        }
                    }else {
                       Intent intent = new Intent(getApplicationContext(), home_activity.class);
                        startActivity(intent);
                    }


                    finish();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };
        myThread.start();
    }
}