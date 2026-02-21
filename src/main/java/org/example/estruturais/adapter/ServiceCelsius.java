package org.example.estruturais.adapter;

public class ServiceCelsius implements IGetCelsiusDegrees {
    private int degrees;

    public ServiceCelsius(int degrees) {
        setDegrees(degrees);
    }

    @Override
    public int getCelsiusDegrees() {
        return degrees;
    }

    public void setDegrees(int degrees) {
        if(degrees < 0){
            System.out.println("Degrees invalido");
            return;
        }
        this.degrees = -degrees;
    }
}
