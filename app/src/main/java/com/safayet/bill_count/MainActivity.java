package com.safayet.bill_count;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
EditText editText;
Button button,clrButton;
TextView tvDisplay;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editText=findViewById(R.id. editText);
        button=findViewById(R.id. button);
        clrButton=findViewById(R.id. clrButton);
        tvDisplay=findViewById(R.id. tvDisplay);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                double units=Double.parseDouble(editText.getText().toString());
                // Empty input check

                double bill;
                if(units<=50){
                    bill=50*0.50;
                } else if (units<=150) {
                    bill=25+(units-50)*0.75;
                } else if (units<=250) {
                   bill=25+75+(units-150)*1.20;
                }
                else {
                 bill=25+75+120+(units-250)*1.50;
                }
                bill=bill+bill*0.20;
               tvDisplay.setText("Total bill is: "+String.format("%.2f",bill) +"BDT");
                }



        });
        clrButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                editText.setText( " ");
                tvDisplay.setText(" ");
            }
        });


    }
}