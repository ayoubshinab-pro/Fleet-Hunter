package com.example.finalproject.gameClasses;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Submarine extends Warships {

    private Image submarineImage;

    private ImageView submarineImageView;

    public Submarine(){

        submarineImage = new javafx.scene.image.Image(getClass().getResource("/Warships/Submarine.png").toExternalForm());

        submarineImageView = new ImageView(submarineImage);

        submarineImageView.setFitHeight(650);
        submarineImageView.setFitWidth(350);

        submarineImageView.setPreserveRatio(true);
        submarineImageView.setSmooth(true);

        submarineImageView.setTranslateX(super.getTopX());
        submarineImageView.setTranslateY(super.getTopY());

    }

    // Getters OR Accessors

    public ImageView getSubmarineImageView() {
        return submarineImageView;
    }

} // End Submarine{} Class
