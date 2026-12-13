package com.example.cpp_projrct;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import android.Manifest;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.util.Random;

public class OTP extends AppCompatActivity {
    Button login,send;
    EditText mobile,otp;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp);
        login=(Button)findViewById(R.id.login);
        send=(Button)findViewById(R.id.send);
        mobile=(EditText) findViewById(R.id.mobile);
        otp=(EditText)findViewById(R.id.otp);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(OTP.this,Login.class);
                startActivity(intent);
            }
        });
        if (checkPermission(android.Manifest.permission.SEND_SMS))
        {
            send.setEnabled(true);
        }
        else
        {
            ActivityCompat.requestPermissions(OTP.this, new String[]{Manifest.permission.SEND_SMS},1);
        }
        send.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String m=mobile.getText().toString();
                Random r=new Random();
                int no=r.nextInt(100);
                String message="OTP for smart city login is->"+no;
                Intent intent=new Intent(OTP.this,OTP.class);
                PendingIntent pi=PendingIntent.getActivity(OTP.this,0,intent,PendingIntent.FLAG_MUTABLE);
                SmsManager sms= SmsManager.getDefault();
                sms.sendTextMessage(m,null,message,pi,null);
                Toast.makeText(OTP.this,"Message Sent Successfully",Toast.LENGTH_LONG).show();
            }
        });
    }
    public boolean checkPermission(String permission) {
        int check = ContextCompat.checkSelfPermission(this, permission);
        return (check == PackageManager.PERMISSION_GRANTED);
    }
}