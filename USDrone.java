package com.example.finalproject.gameClasses;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class USDrone extends Drone {

    private Image usDroneImage;
    private ImageView usDroneImageView;

    public USDrone(){

        // super is needed when inheriting from a parent class.
        super();

       usDroneImage = new Image(getClass().getResource("/Drones/USADrone.png").toExternalForm());

       usDroneImageView = new ImageView(usDroneImage);

       usDroneImageView.setFitHeight(super.getHeight());
       usDroneImageView.setFitWidth(super.getWidth());

       usDroneImageView.setTranslateX(super.getBottomCenterX());
       usDroneImageView.setTranslateY(super.getBottomCenterY());

        usDroneImageView.setSmooth(true);
        usDroneImageView.setPreserveRatio(true);

       getDroneName();

    }

    // Getters OR Accessors

    public String getDroneName(){
        return super.name = "MQ-9 REAPER";
    };

    public ImageView getUsDroneImageView(){

        return usDroneImageView;
    }

    // Movement & Rotation Methods

    public void moveForward(){super.moveForward(usDroneImageView);}


} // End UsDrone{} Class
