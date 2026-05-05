package com.example.finalproject.gameClasses;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class AircraftCarrier extends Warships {

    private Image aircraftCarrierImage;

    private ImageView aircraftCarrierImageView;

    public AircraftCarrier() {

        aircraftCarrierImage = new Image(getClass().getResource("/Warships/AircraftCarrier.png").toExternalForm());

        aircraftCarrierImageView = new ImageView(aircraftCarrierImage);

        aircraftCarrierImageView.setFitHeight(650);
        aircraftCarrierImageView.setFitWidth(350);

        aircraftCarrierImageView.setPreserveRatio(true);
        aircraftCarrierImageView.setSmooth(true);

        aircraftCarrierImageView.setTranslateX(super.getTopX());
        aircraftCarrierImageView.setTranslateY(super.getTopY());

    }

    // Getters OR Accessors

    public ImageView getAircraftCarrierImageView() {
        return aircraftCarrierImageView;
    }



}// End AircraftCarrier{} Class
