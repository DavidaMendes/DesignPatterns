package org.example.criacionais.Builder;

import org.example.criacionais.Builder.builders.IBuilderHouse;

public class Director {
    private IBuilderHouse _builder;

    public Director(IBuilderHouse builder) {
        this._builder = builder;
    }

    public void builderHouseIsDavi() {
        _builder.addTypeWalls();
        _builder.addGarage();
        _builder.addStates();
        _builder.addGarden();
        _builder.addDoors();
        _builder.addStates();
    }

    public void builderHousePool() {
        _builder.addTypeWalls();
        _builder.addGarage();
        _builder.addStates();
        _builder.addGarden();
        _builder.addDoors();
        _builder.addStates();
        _builder.addPool();
    }

}
