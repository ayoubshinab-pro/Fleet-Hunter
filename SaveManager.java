package com.example.finalproject.gameClasses;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class SaveManager {

    private static final ObjectMapper mapper = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT);

    private static final File file = new File(
            System.getProperty("user.home") + File.separator +
                    "FleetHunter" + File.separator +
                    "Data.json"
    );

    // SAVE -> ADD NEW DATA TO JSON FILE
    public static void saveData(Data newData) {
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }

            ArrayList<Data> dataList = loadData();

            dataList.add(newData);

            mapper.writeValue(file, dataList);

            System.out.println("DATA SAVED SUCCESSFULLY!");

        } catch (IOException e) {
            System.out.println("ERROR SAVING DATA!");
            e.printStackTrace();
        }
    }

    // LOAD -> READ ALL DATA FROM JSON FILE
    public static ArrayList<Data> loadData() {
        try {
            if (!file.exists()) {return new ArrayList<>();}

            System.out.println("DATA LOADED SUCCESSFULLY!");

            return mapper.readValue(file, mapper.getTypeFactory().constructCollectionType(ArrayList.class, Data.class));

        } catch (IOException e) {
            System.out.println("ERROR LOADING DATA!");
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Clear Data
    public static void clearData() {
        try {
            if (file.exists()) {
                mapper.writeValue(file, new ArrayList<Data>());
            }
            System.out.println("DATA CLEARED SUCCESSFULLY!");
        } catch (IOException e) {
            System.out.println("ERROR CLEARING DATA!");
            e.printStackTrace();
        }
    }





} // End SaveManager{} Class