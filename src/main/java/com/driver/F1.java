package com.driver;

public class F1 extends Car {

    private String name;
    private boolean isManual;

    public F1(String name, boolean isManual) {
        //Use arbitrary values for parameters which are not mentioned
        super(name,4,1,6,false,"F1",1);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean isManual() {
        return isManual;
    }

    public void accelerate(int rate){
        int newSpeed = getCurrentSpeed() + rate;

        if (newSpeed <= 0) {
            stop();
            changeGear(1);
        } else if (newSpeed > 0 && newSpeed <= 50) {
            changeGear(1);
        } else if (newSpeed <= 100) {
            changeGear(2);
        } else if (newSpeed <= 150) {
            changeGear(3);
        } else if (newSpeed <= 200) {
            changeGear(4);
        } else if (newSpeed <= 250) {
            changeGear(5);
        } else {
            changeGear(6);
        }

        //for all other cases, change the gear accordingly

        if(newSpeed > 0) {
            changeSpeed(newSpeed, getCurrentDirection());
        }
    }
}
