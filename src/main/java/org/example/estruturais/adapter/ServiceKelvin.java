package org.example.estruturais.adapter;

public class ServiceKelvin {
    public void returnTempCurrentKelvin(int tempCurrentKelvin) {
        if (tempCurrentKelvin < 0) {
            System.out.println("Não está em Kelvin");
            return;
        }

        System.out.println("Kelvin degrees: " + tempCurrentKelvin);
    }
}
