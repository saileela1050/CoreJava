package com.java.basic;

public class CloningExa implements Cloneable {

    int id=101;

    @Override
    public CloningExa clone()throws CloneNotSupportedException{
        return (CloningExa) super.clone();
    }
    public static void main(String[] args){

        CloningExa cloningExa=new CloningExa();
        CloningExa cloningExa1=new CloningExa();
        System.out.println(cloningExa.id);
        System.out.println(cloningExa1.id);

    }
}
