//package com.java.basic;
//
//import com.java.core.Object;
//
//public class EqulasExample {
//
//    int id;
//
//    EqulasExample(int id){
//        this.id=id;
//    }
//    //@Override
//    public boolean equals(Object obj){
//        if(this==obj)return true;
//
//        if(!(obj instanceof EqulasExample))return false;
//        EqulasExample equlasExample=(EqulasExample)obj;
//        return this.id=equlasExample.id;
//    }
//    public static void main(String[] args){
//
//        EqulasExample equlasExample=new EqulasExample(101);
//        EqulasExample equlasExample1=new EqulasExample(102);
//        System.out.println(equlasExample.equals(equlasExample1));
//
//    }
//}
