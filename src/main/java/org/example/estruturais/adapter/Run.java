package org.example.estruturais.adapter;

public class Run {
    public static void main(String[] args) {
        IGetCelsiusDegrees serviceCelsius = new ServiceCelsius(27);
        ServiceKelvin serviceKelvin = new ServiceKelvin();

        Adapter adapter = new Adapter(serviceKelvin, serviceCelsius);

        adapter.render();
    }
}
