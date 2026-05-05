package com.example.finalproject.gameClasses;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class RussiaDrone extends Drone{

    private Image russiaDroneImage;
    private ImageView russiaDroneImageView;

    public RussiaDrone(){

        super();

        russiaDroneImage = new Image(getClass().getResource("/Drones/RussianDrone.png").toExternalForm());
        russiaDroneImageView = new ImageView(russiaDroneImage);

        russiaDroneImageView.setFitHeight(super.getHeight());
        russiaDroneImageView.setFitWidth(super.getWidth());

        russiaDroneImageView.setTranslateX(super.getBottomCenterX());
        russiaDroneImageView.setTranslateY(super.getBottomCenterY());

        russiaDroneImageView.setSmooth(true);
        russiaDroneImageView.setPreserveRatio(true);

        getDroneName();

    }

    // Getters OR Accessors

    public String getDroneName(){
        return super.name = "ZALA LANCET";
    };

    public ImageView getRussiaDroneImageView(){

        return russiaDroneImageView;
    }

}
