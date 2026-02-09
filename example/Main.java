package com.example;

import java.net.InetAddress;

public class Main {
    public static void main(String[] args) {
        try {
            InetAddress direccion = InetAddress.getByName("www.crunchyroll.com");
            System.out.println("La dirección del host es: " + direccion.toString());
            System.out.println("La ip del host es: " + direccion.getHostAddress());
            System.out.println("El nombre es " + direccion.getHostName());
        } catch (Exception e) {
            // TODO: handle exception
        }

        //Al reves
        try {

        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}