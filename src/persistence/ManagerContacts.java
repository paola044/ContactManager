/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import models.Contact;

/**
 *
 * @author Paola
 */
public class ManagerContacts { //métodos para leer y guardar en el JSON

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void saveContactsToJson(ArrayList<Contact> contacts, String filePath) throws IOException { //capturar y manejar excepciones en el Control
        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(contacts, writer);
        }
    }

    public static ArrayList<Contact> readContactsFromJson(String filePath) throws FileNotFoundException, IOException {
        try (FileReader reader = new FileReader(filePath)) {
            Type listType = new TypeToken<ArrayList<Contact>>() {}.getType();//retorna el tipo y le indica a Gson que ca a leer una lista de Contactos
            ArrayList<Contact> contacts = gson.fromJson(reader, listType); //deserializa el JSON (lee el archivo (reader) y convierte el JSON en una lista de Contact). 
            return contacts != null ? contacts : new ArrayList<>(); //si contacts es distinto de null, lo retorna, si no, retorna una nueva lista vacía
        }
    }
}
