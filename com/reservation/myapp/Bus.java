package com.reservation.myapp;

public class Bus {
    private int busNum;
    private int busCap;
    private boolean ac;

    Bus(int num, int cap, boolean ac) {
        busNum = num;
        busCap = cap;
        this.ac = ac;
    }

    public int getNum(){
        return busNum;
    }

    public void setNum(int num){
        busNum = num;
    }

    public int getCap(){
        return busCap;
    }

    public void setAc(boolean val){
        this.ac = val;
    }

    public String getAc(){
        return ac==true?"AC":"Not AC";
    }
}
