package edu.caleb.rojas.actividad1.ui;

import edu.caleb.rojas.actividad1.process.Switch;

public class CLI {
    public static void start() {
        Switch switch_wifi = new Switch();
        System.out.println("Bienvenidos al programa");
        System.out.println("El switch esta " +switch_wifi.is0n());
        if (switch_wifi.is0n()) {
            System.out.println("Desea apagar el switch");
        } else {
            System.out.println("Desea prender el switch");
        }
        System.out.println("El switch esta"); switch_wifi.is0n();
    }}