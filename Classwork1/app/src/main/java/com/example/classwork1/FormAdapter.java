package com.example.classwork1;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public abstract class FormAdapter extends RecyclerView.Adapter<FormAdapter.FormViewHolder> {
    private List<Formitem> formitemList;
    public FormAdapter(List<Formitem>formitemList){
        this.formitemList= formitemList;
    }
    @Override
    public  FormViewHolder onCreateViewHolder;{
    }
}
