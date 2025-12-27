package com.example.classwork1;

public class Formitem {
    private String label;
    private String input;
    private String hint;
    public Formitem(String label, String hint){
        this.label=label;
        this.hint=hint;
        this.input="";
    }
    public String getLabel(){
        return label;

    }
    public String getinput(){
        return input;

    }
    public String getHint(){
        return hint;

    }
    public void setInput(String input){
        this.input=input;
    }
}
