package com.relevos.dominio;

import java.util.ArrayList;
import java.util.List;

public class Equipo {
    private String teamName;
    private List<Corredor> corredores;

    public Equipo(String teamName ){
        this.teamName = teamName;
        this.corredores = new ArrayList<>();
    }

    public void iniciarCarrera(){
        System.out.println("El EQUIPO  " + teamName +" ESTA LISTOOO");
        Corredor cor1 = new Corredor(teamName + "-1", null);
        Corredor cor2 = new Corredor(teamName + "-1", cor1);
        Corredor cor3 = new Corredor(teamName + "-3", cor2);

        corredores.add(cor1);
        corredores.add(cor2);
        corredores.add(cor3);

        for (Corredor corredor : corredores) {
            corredor.start();
        }
    }
}
