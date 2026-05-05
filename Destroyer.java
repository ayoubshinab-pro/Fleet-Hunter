package com.example.finalproject.gameClasses;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Destroyer extends Warships {

    private Image destroyerImage;

    private ImageView destroyerImageView;

    public Destroyer() {

         destroyerImage = new Image(getClass().getResource("/Warships/Destroyer.png").toExternalForm());
         destroyerImageView = new ImageView(destroyerImage);

         destroyerImageView.setFitHeight(650);
         destroyerImageView.setFitWidth(350);

         destroyerImageView.setPreserveRatio(true);
         destroyerImageView.setSmooth(true);

         destroyerImageView.setTranslateX(super.getTopX());
         destroyerImageView.setTranslateY(super.getTopY());

    }

    // Getters OR Accessors

    public ImageView getDestroyerImageView() {return destroyerImageView;}

}// End Destroyer{} Class
