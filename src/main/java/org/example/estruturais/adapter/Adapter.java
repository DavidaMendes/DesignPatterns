package org.example.estruturais.adapter;

public class Adapter {
    private final ServiceKelvin serviceKelvin;
    private final IGetCelsiusDegrees serviceCelsius;

    public Adapter(ServiceKelvin serviceKelvin, IGetCelsiusDegrees serviceCelsius){
        this.serviceKelvin = serviceKelvin;
        this.serviceCelsius = serviceCelsius;
    }

    private int converter(){
        return serviceCelsius.getCelsiusDegrees() + 273;
    }

    public void render(){
        serviceKelvin.returnTempCurrentKelvin(converter());
    }
}
