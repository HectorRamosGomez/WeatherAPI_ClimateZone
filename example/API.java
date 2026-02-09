package com.example;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileWriter;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import com.mongodb.client.result.*;

import java.util.Date;

import netscape.javascript.JSObject;

public class API {

    public static void main(String[] args) {
        
        // String uri = "mongodb://admin:admin123@169.254.0.2:27017";

        // try(MongoClient mongoClient = MongoClients.create(uri)){

        //     MongoDatabase database = mongoClient.getDatabase("tiempo");
        //     MongoCollection<Document> collection = database.getCollection("climas");
        //     String jsonContent = new String(Files.readAllBytes(Paths.get("ClimaInfo.json")));
        //     new Document();
        //     Document data = Document.parse(jsonContent);
        //     InsertOneResult insertOneResult = collection.insertOne(data);
        //     System.out.println("Documento insertado con ID: " + insertOneResult.getInsertedId());

        // }catch(Exception e){
        //     System.err.println("Error al crear la base de datos: " + e.getMessage());
        //     e.printStackTrace();


        // }

        api();
    }

    public static void api(){

        
            try {
                var url = URI.create("https://api.open-meteo.com/v1/forecast?latitude=52.52&longitude=13.41&hourly=temperature_2m&start_date=2026-01-30&end_date=2026-01-30").toURL();

                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.connect();

                
                int responseCode = conn.getResponseCode();

            
                if (responseCode != 200) {
                    throw new RuntimeException("HttpResponseCode: " + responseCode);
                } else {

                    StringBuilder informationString = new StringBuilder();
                    Scanner scanner = new Scanner(url.openStream());

                    while (scanner.hasNext()) {
                        informationString.append(scanner.nextLine());
                    }
                    
                    scanner.close();
                    

                    for(int i = 0; i < 5; i++){

                        JSONParser parse = new JSONParser();
                        JSONObject dataObject = (JSONObject) parse.parse(informationString.toString());
                        JSONObject hourly = (JSONObject) dataObject.get("hourly");
                        ArrayList times = (ArrayList) hourly.get("time");   
                        
                        //ArrayList temperatures = (ArrayList) hourly.get("temperature_2m");

                        String fecha = times.getLast().toString();
                        //String temperature = temperatures.getLast().toString();


                        String str = fecha;
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                        LocalDate fechaParsed = LocalDate.parse(fecha, formatter);
                        LocalDate fechaActual = LocalDate.now();

                        if(fechaParsed.isBefore(fechaActual)){
                            continue; 
                        }else{
                            JSONObject hourly2 = (JSONObject) dataObject.get("hourly");
                            
                        }




                    }





                        
                        
                        

                        





                    



                    

                    

                    try(FileWriter f = new FileWriter("ClimaInfo.json")){
                        f.flush();
                        System.out.println("Archivo 'clima_api.json' creado con éxito.");
                    }catch(Exception e){


                    }

                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
}