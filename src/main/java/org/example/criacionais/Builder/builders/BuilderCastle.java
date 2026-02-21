package org.example.criacionais.Builder.builders;

import org.example.criacionais.Builder.entite.House;

public class BuilderCastle implements IBuilderHouse {
    private House _house;
    public BuilderCastle() {
        this._house = new House();
    }

    @Override
    public void addTypeWalls() {
        _house.addPart("Rocks");
    }

    @Override
    public void addPool() {
        _house.addPart("add Pool");
    }

    @Override
    public void addDoors() {
        _house.addPart("add 10 Doors");
    }

    @Override
    public void addGarage() {
        _house.addPart("add Garage");
    }

    @Override
    public void addGarden() {
        _house.addPart("add Big Garden");
    }

    @Override
    public void addStates() {
        _house.addPart("add 5 states is kings and princes");
    }

    @Override
    public void apresent() {
        _house.render();
    }
}
