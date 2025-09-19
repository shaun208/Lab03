package com.example.lab03;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {
    Button bLeft, bRight;
    final String TAG = "com.example.lab03.sharedprefs";
    TextView tRight, tLeft;
    SeekBar seekBar;
    TextView[] views;
    int lastProgress;
    long startTime, clicks;
    float cPS;
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;
    ConstraintLayout layout;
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
        for(TextView x : views){
            x.setOnClickListener(this::onClick);
        }

        layout = findViewById(R.id.activity_main);
        sharedPreferences = getSharedPreferences(TAG, MODE_PRIVATE);
        editor = sharedPreferences.edit();

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                for(TextView x:views){
                    x.setTextSize(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                lastProgress = seekBar.getProgress();
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                Snackbar snackbar = Snackbar.make(layout, seekBar.getProgress(), 0);

                snackbar.setAction("Undo", new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        seekBar.setProgress(lastProgress);
                        for(TextView x:views){
                            x.setTextSize(lastProgress);
                        }
                        snackbar.make(layout,lastProgress, 0);

                    }
                });
                snackbar.setActionTextColor(Color.BLUE);
                View snackView = snackbar.getView();
                TextView textView = snackView.findViewById(R.id.seekBar);
                textView.setTextColor(Color.WHITE);
                snackbar.show();

            }

        });
        layout.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                editor.clear().apply();
                setInitialValues();
                return false;
            }
        });
        setInitialValues();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.activity_main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void setInitialValues() {
        for(TextView x:views){
            x.setText(sharedPreferences.getString(""+x.getTag(),"0"));
        }
        seekBar.setProgress(30);
    }
    public void onClick(View v){

            TextView x = (TextView)v;
            x.setText(""+(Integer.parseInt(x.getText().toString())+1));
            editor.putString(""+x.getTag(),""+x.getText()).apply();
            cPS = ++clicks/((System.currentTimeMillis()-startTime)/1000);
        Toast.makeText(this, ""+cPS, Toast.LENGTH_SHORT).show();
        }
        @Override
    protected void onResume(){
        super.onResume();
        setInitialValues();
        }
}