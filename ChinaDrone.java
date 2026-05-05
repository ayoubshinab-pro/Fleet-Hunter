package com.example.finalproject.gameClasses;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ChinaDrone extends Drone{

    private Image chinaDroneImage;
    private ImageView chinaDroneImageView;

    public  ChinaDrone(){

        super();

        chinaDroneImage = new Image(getClass().getResource("/Drones/ChineseDrone.png").toExternalForm());

        chinaDroneImageView = new ImageView(chinaDroneImage);

        chinaDroneImageView.setFitHeight(super.getHeight());
        chinaDroneImageView.setFitWidth(super.getWidth());

        chinaDroneImageView.setTranslateX(super.getBottomCenterX());
        chinaDroneImageView.setTranslateY(super.getBottomCenterY());

        chinaDroneImageView.setSmooth(true);
        chinaDroneImageView.setPreserveRatio(true);

        getDroneName();

    }

    // Getters OR Accessors

    public String getDroneName(){
        return super.name = "FH-97";
    };

    public ImageView getChinaDroneImageView(){

        return chinaDroneImageView;
    }


}// End ChinaDrone{} Class
