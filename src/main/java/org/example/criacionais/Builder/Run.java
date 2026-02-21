package org.example.criacionais.Builder;

import org.example.criacionais.Builder.builders.BuilderCastle;
import org.example.criacionais.Builder.builders.BuilderNormalHouse;
import org.example.criacionais.Builder.builders.IBuilderHouse;

public class Run {
    public static void main(String[] args) {
        IBuilderHouse arrayOfBuilders[] = {new BuilderCastle(), new BuilderNormalHouse()};

        for(IBuilderHouse builder : arrayOfBuilders){
            Director director = new Director(builder);
            director.builderHouseIsDavi();
            builder.apresent();
        }
    }
}
