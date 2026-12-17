package com.huseynelekber.newjava;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    public static void main(String[] args) {
        String[] myStringArray = new String[3];

        myStringArray[0] = "Eli";
        myStringArray[1] = "Elnur";
        myStringArray[2] = "Mahir";

        System.out.println(myStringArray[0]);
        System.out.println(myStringArray[1]);
        System.out.println(myStringArray[2]);
    }
}
