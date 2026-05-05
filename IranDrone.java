package com.example.finalproject.gameClasses;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class IranDrone extends Drone{

    private Image iranDroneImage;
    private ImageView iranDroneImageView;

    public IranDrone(){

        super();

        iranDroneImage = new Image(getClass().getResource("/Drones/IranianDrone.png").toExternalForm());

        iranDroneImageView = new ImageView(iranDroneImage);

        iranDroneImageView.setFitHeight(super.getHeight());
        iranDroneImageView.setFitWidth(super.getWidth());

        iranDroneImageView.setTranslateX(super.getBottomCenterX());
        iranDroneImageView.setTranslateY(super.getBottomCenterY());

        iranDroneImageView.setSmooth(true);
        iranDroneImageView.setPreserveRatio(true);

        getDroneName();

    }

    // Getters OR Accessors

    public String getDroneName(){
        return super.name = "SAHED-136";
    };

    public ImageView getIranDroneImageView(){

        return iranDroneImageView;
    }










}// End IranDrone{} Class
