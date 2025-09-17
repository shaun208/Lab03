package com.example.lab03;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button bLeft, bRight;
    TextView tRight, tLeft;
    SeekBar seekBar;
    TextView[] views;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        bRight = findViewById(R.id.bottomRight_button);
        bLeft = findViewById(R.id.bottomLeft_button);
        tLeft = findViewById(R.id.topLeftTextView);
        tRight = findViewById(R.id.topRightTextView);
        seekBar = findViewById(R.id.seekBar);
        views = new TextView[]{bRight, bLeft, tLeft, tRight};
        bRight.setOnClickListener(this::onClick);
        bLeft.setOnClickListener(this::onClick);
        tLeft.setOnClickListener(this::onClick);
        tRight.setOnClickListener(this::onClick);
        setInitialValues();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void setInitialValues() {
        for(TextView x:views){x.setText("0");}
        seekBar.setProgress(30);
    }
    public void onClick(View v){

            TextView x = (TextView)v;
            x.setText(""+(Integer.parseInt(x.getText().toString())+1));
        }

}