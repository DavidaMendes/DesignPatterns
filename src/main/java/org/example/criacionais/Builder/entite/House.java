package org.example.criacionais.Builder.entite;

import java.util.ArrayList;
import java.util.List;

public class House {
    private List<Object> parts = new ArrayList<>();

    public void addPart(Object part){
        parts.add(part);
    }

    public void render(){
        String apresentation = "";
        for(Object part:parts){
            apresentation += part.toString() + ", ";
        }
        System.out.println(apresentation);
    }
}
