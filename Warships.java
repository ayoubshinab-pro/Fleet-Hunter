package com.example.finalproject.gameClasses;

import javafx.animation.AnimationTimer;
import javafx.scene.image.ImageView;
import java.util.Random;

public class Warships {

    private Random randValue = new Random();
    private int minXvalue = 30;
    private int maxXvalue = 1080;
    public int topX = randValue.nextInt(maxXvalue - minXvalue + 1) + minXvalue;
    public final int topY = -500;

    public Warships() {}

    // Getters OR Accessors

    public int getTopX() {

        if(topX >= 350 && topX <= 610){topX = 700;}

        return topX;

    }
    public int getTopY() {return topY;}

    public static ImageView getWarshipImageView(ImageView warshipImageView) {return warshipImageView;}

    // Automatic "Computerized Movements" to Move the Warships "Enemies"
    public static void moveWarship(ImageView warshipImageView) {

        double speed = 2.0; // the number of units "Distance" that the Warship will move each time this AnimationTimer gets repeated

       // warshipImageView.setTranslateX(200);
      //  warshipImageView.setTranslateY(100);

        AnimationTimer animationTimer = new AnimationTimer() {

            @Override
            public void handle(long l) {

            warshipImageView.setTranslateY(warshipImageView.getTranslateY() + speed);






            }

        };

        // Ignites the animationTimer Object to start
        animationTimer.start();

    }

}// End Warships{} Class
