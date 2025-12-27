package com.example.fragement1;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentA extends Fragment {

    EditText editTextNum1, editTextNum2;
    Button buttonAdd;
    OnCalcListener callback;

    // Interface for communicating with Activity
    public interface OnCalcListener {
        void onCalculateResult(int result);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            callback = (OnCalcListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement OnCalcListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_fragement_a, container, false);

        editTextNum1 = view.findViewById(R.id.editTextNum1);
        editTextNum2 = view.findViewById(R.id.editTextNum3);
        buttonAdd = view.findViewById(R.id.buttonadd);

        buttonAdd.setOnClickListener(v -> {
            String n1 = editTextNum1.getText().toString();
            String n2 = editTextNum2.getText().toString();

            if (!n1.isEmpty() && !n2.isEmpty()) {
                int num1 = Integer.parseInt(n1);
                int num2 = Integer.parseInt(n2);
                int sum = num1 + num2;

                // send result to Activity
                callback.onCalculateResult(sum);
            }
        });

        return view;
    }
}