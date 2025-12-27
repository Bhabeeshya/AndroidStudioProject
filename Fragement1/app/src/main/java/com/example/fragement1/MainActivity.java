package com.example.fragement1;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;

public class MainActivity extends AppCompatActivity implements FragmentA.OnCalcListener {

    FragementB fragementB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();

        // Add FragmentA
        ft.add(R.id.fragment_container_a, new FragmentA());

        // Add FragmentB
        fragementB = new FragementB();
        ft.add(R.id.fragment_container_b, fragementB);

        ft.commit();
    }

    // This is called by FragmentA when addition is done
    @Override
    public void onCalculateResult(int result) {
        fragementB.updateResult(result);
    }
}