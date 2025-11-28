package com.relevos.dominio;

import java.util.Random;

public class Corredor extends Thread {
    private String name;
    private Corredor previous;

    public Corredor(String name, Corredor previous) {
        this.name = name;
        this.previous = previous;
    }

    @Override
    public void run() {
        if (previous !=  null) {
            System.out.println(" ESPERANDO A"+ previous.getNombre());
            try {
                previous.join();
            } catch (InterruptedException e) {
                System.out.println("Error: problema al esperar al nuevo corredor");
                e.printStackTrace();
            }
        }
        System.out.println("EL CORREDOR "+ name +" EMPEZÓ A CORRER ");
        correr();
        pasarTestigo();
    }

    public void correr(){
        int timeRuning = new Random().nextInt(2000) + 1000;
            try {
                Thread.sleep(timeRuning);
            } catch (InterruptedException e) {
                System.out.println("Error: Problema al empezar a correr");
                e.printStackTrace();
            }
    }

    public void pasarTestigo(){
        System.out.println(this.name + " termino su carrera, siguiente... ");
    }
    public String getNombre() { return name; }

}
