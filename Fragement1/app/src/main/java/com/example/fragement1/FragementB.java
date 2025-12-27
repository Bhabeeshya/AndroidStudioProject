package com.example.fragement1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragementB extends Fragment {

    TextView textViewResult;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_fragement_b, container, false);
        textViewResult = view.findViewById(R.id.Textviewresult);
        return view;
    }

    // Method called from MainActivity
    public void updateResult(int result) {
        if (textViewResult != null) {
            textViewResult.setText("Result: " + result);
        }
    }
}