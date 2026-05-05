package com.example.finalproject.gameClasses;

import javafx.animation.AnimationTimer;
import javafx.scene.image.ImageView;
import static java.lang.Math.*;

public class Drone {

    public String name;
    public final int bottomCenterX;  // Constant
    public final int bottomCenterY;  // Constant
    private final int width;
    private final int height;
    private final static double rotationAngleTwentyTwo = 22.5;   // Constant
   // private final static double rotationRightAngle = 90;        // Constant

    public Drone() {

        this.bottomCenterX = 570;
        this.bottomCenterY = 580;

        this.width = 170;
        this.height = 145;
    }

    // Getters OR Accessors

    public int getBottomCenterX() {return bottomCenterX;}
    public int getBottomCenterY() {return bottomCenterY;}
    public int getWidth() {return width;}
    public int getHeight() {return height;}

    //-------------------------- Movement and Rotation Methods ----------------------------------

    public static void moveForward(ImageView chosenDrone){

        double speed = 3.9;

    // It's used to create smooth continuous Movement " It's an anonymous Class to override handle() Method.
        AnimationTimer animationTimer = new AnimationTimer() {

            @Override
            public void handle(long l) {

                // Move Drone Towards its Nose Cone & Forward.
                double angle = Math.toRadians(chosenDrone.getRotate() - 90);

                double directionX = speed * Math.cos(angle); // How much movement goes into X-coordinate/component
                double directionY = speed * Math.sin(angle); // How much movement goes into Y-coordinate/component

                chosenDrone.setTranslateX(chosenDrone.getTranslateX() + (directionX));
                chosenDrone.setTranslateY(chosenDrone.getTranslateY() + (directionY));


            }

        };

        // Ignites the animationTimer Object to start
        animationTimer.start();

    } // End moveForward() Method

    public static void rotateLeft(ImageView chosenDrone){

        chosenDrone.setRotate(chosenDrone.getRotate() - rotationAngleTwentyTwo);


            // IMPORTANT
        // Prevent the drone from rotating with more than -90 degrees Angle.
      //  if(chosenDrone.getRotate() <= -rotationRightAngle){chosenDrone.setRotate(-rotationRightAngle);}


    }// End rotateLeft() Method

    public static void rotateRight(ImageView chosenDrone){

        chosenDrone.setRotate(chosenDrone.getRotate() + rotationAngleTwentyTwo);

            // IMPORTANT
        //Prevent the drone from rotating with more than -90 degrees Angle.
     //   if (chosenDrone.getRotate() >=  rotationRightAngle){chosenDrone.setRotate(rotationRightAngle);}

    }// End rotateRight() Method


    // [+] Add a Target Method, If needed.

}// End Drone{} Class
