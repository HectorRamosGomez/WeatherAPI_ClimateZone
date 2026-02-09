package com.example;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.HttpURLConnection;
import java.net.SocketException;
import java.io.IOException;
import com.openmeteo.sdk.WeatherApiResponse;
import com.openmeteo.sdk.Model;
import com.openmeteo.sdk.Variable;



public class SocketUDP {
    
    public static void main(String[] args) throws SocketException, IOException{
    
        int puerto = 9000;

        DatagramSocket ds = new DatagramSocket(puerto);

        try {
            
            byte[] buffer = new byte[80];

            DatagramPacket DpRecibir = new DatagramPacket(buffer, buffer.length);
            
            ds.receive(DpRecibir);

            System.out.println(new String(DpRecibir.getData()));

            DatagramPacket dps = new DatagramPacket("OPCIONES".getBytes(),"OPCIONES".getBytes().length, DpRecibir.getAddress(), DpRecibir.getPort());
            ds.send(dps);


        } catch (SocketException e) {
            System.err.println("Error al crear el socket: " + e.getMessage());
        }finally{

            ds.close();
        }
    }


}
