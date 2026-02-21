package org.example.criacionais.Builder.builders;

import org.example.criacionais.Builder.entite.House;

public class BuilderNormalHouse implements IBuilderHouse {
    private House _house;
    public BuilderNormalHouse() {
        this._house = new House();
    }

    @Override
    public void addTypeWalls() {
        _house.addPart("Woods");
    }

    @Override
    public void addPool() {
        _house.addPart("add Pool");
    }

    @Override
    public void addDoors() {
        _house.addPart("add 3 Doors");
    }

    @Override
    public void addGarage() {
        _house.addPart("add Garage");
    }

    @Override
    public void addGarden() {
        _house.addPart("add  Garden");
    }

    @Override
    public void addStates() {
        _house.addPart("add State");
    }

    @Override
    public void apresent() {
        _house.render();
    }
}
