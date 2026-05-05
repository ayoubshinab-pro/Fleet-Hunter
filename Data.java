package com.example.finalproject.gameClasses;

public class Data {

    private String playerName;
    private String  warshipsDestroyed;
    private String droneName;

    public Data() {
        // Empty constructor required by Jackson
    }

    public Data(String playerName,String warshipsDestroyed, String droneName) {
        this.playerName = playerName;
        this.warshipsDestroyed = warshipsDestroyed;
        this.droneName = droneName;

    }

    // ACCESSORS AND MUTATORS

    // [1] Player Name
    public String getPlayerName() {return playerName;}
    public void setPlayerName(String playerName) {this.playerName = playerName;}

    // [2] Number of Warships Destroyed
    public String getWarshipsDestroyed() {return warshipsDestroyed;}
    public void setWarshipsDestroyed(String warshipsDestroyed) {this.warshipsDestroyed = warshipsDestroyed;}

    // [3] Drone Name
    public String getDroneName(){return droneName;}
    public void setDroneName(String droneName){this.droneName = droneName;}


} // End Data{} Class
