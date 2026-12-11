package com.example.prac3;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText text;
    Button one,two,three,four,five,six,seven,eight,nine,zero,add,sub,multiply,divide,equal,clear;
    Integer no1,no2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

         text=findViewById(R.id.text);
         one=findViewById(R.id.one);
         two=findViewById(R.id.two);
         three=findViewById(R.id.three);
         four=findViewById(R.id.four);
         five=findViewById(R.id.five);
         six=findViewById(R.id.six);
         seven=findViewById(R.id.seven);
         eight=findViewById(R.id.eight);
         nine=findViewById(R.id.nine);
         zero=findViewById(R.id.zero);
         add=findViewById(R.id.add);
         sub=findViewById(R.id.sub);
         multiply=findViewById(R.id.multiply);
         divide=findViewById(R.id.divide);
         equal=findViewById(R.id.equal);
         clear=findViewById(R.id.clear);



        one.setOnClickListener(v->{
            text.setText("1");
        });
        two.setOnClickListener(v->{
            text.setText("2");
        });
        three.setOnClickListener(v->{
            text.setText("3");
        });
        four.setOnClickListener(v->{
            text.setText("4");
        });
        five.setOnClickListener(v->{
            text.setText("5");
        });
        six.setOnClickListener(v->{
            text.setText("6");
        });
        seven.setOnClickListener(v->{
            text.setText("7");
        });
        eight.setOnClickListener(v->{
            text.setText("8");
        });
        nine.setOnClickListener(v->{
            text.setText("9");
        });
        zero.setOnClickListener(v->{
            text.setText("0");
        });


        clear.setOnClickListener(v->{
            text.setText("");
        });

        add.setOnClickListener(v->{
            no1=Integer.parseInt(text.getText().toString());
            text.setText("");
        });

        sub.setOnClickListener(v->{
            no1=Integer.parseInt(text.getText().toString());
            text.setText("");
        });

        multiply.setOnClickListener(v->{
            no1=Integer.parseInt(text.getText().toString());
            text.setText("");
        });

        divide.setOnClickListener(v->{
            no1=Integer.parseInt(text.getText().toString());
            text.setText("");
        });

    }
}