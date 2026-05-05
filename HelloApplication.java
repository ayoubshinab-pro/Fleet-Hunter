package com.example.finalproject;
/*
[+] Project Type: Video Game
[+] Project Name: Fleet Hunter
[+] Developer: Ayoub Shinab
[+] Developer's Email: ayoubshinab@gmail.com
[+] Project Description: Fleet Hunter is a 2D video game to simulate the use of Drones in Wars.
   It immerses the player in the role of a drone operator, allowing them to deploy, launch, and guide
   the drone toward enemy warships.

    The Drones are divided into 4 different types made in 4 different countries:
    1. MQ-9 Reaper -> Made In USA
    2. FH-97       -> Made In China
    3. SAHED-136   -> Made In Iran
    4. Zala Lancet -> Made In Russia

    The Warships are divided into 3 different Types:
    1. Aircraft Carrier
    2. Destroyer
    3. Submarine

    THANK YOU FOR PLAYING THE GAME :)
 */
import com.example.finalproject.gameClasses.*;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class HelloApplication extends Application {

    public ImageView chosenDrone = new ImageView();  // This is the DRONE "OBJECT" is used for playing.
    public Scene mainMenuScene;
    public Scene gameLevelScene;
    public Scene scoreboardScene;
    public Pane gameLevelLayout = new Pane();
    public Pane scoreboardLayout = new Pane();
    public Image explosion = new Image(getClass().getResource("/Animation/Explosion.png").toExternalForm());
    public ImageView explosionView = new ImageView(explosion);
    public ImageView newWarship = new ImageView(); // These are the WARSHIPS OR Enemies.
    public Rectangle droneBoxCollider = new Rectangle(30, 90);
    public Rectangle warshipBoxCollider = new Rectangle(30, 350);
    public int numberOfWarshipsDestroyed = 0;
    public Label lblScore;
    public boolean collisionOccurred = false;
    public boolean isHandled;
    public Label  lblPlayerName;
    public Label lblPlayerNameValue;
    public Label lblWDValue;
    public Label lblDroneNameValue;
    public Data data;
    public ArrayList<Data> dataInArrayList;
    public GridPane gpHighestScores = new GridPane();
    public int rowIndex = 2;
    public int columnIndex = 1;

    @Override
    public void start(Stage stage) throws IOException {

//-------------------------------------------------------------------------------------------------------------------//
// ------------------------------------ 1.MAIN MENU SCENE -----------------------------------------------------------//
//-------------------------------------------------------------------------------------------------------------------//

       Pane mainMenuLayout = new Pane();

       Image mainMenuBackground = new Image(getClass().getResource("/Backgrounds/MainMenu.png").toExternalForm());

       ImageView backgroundView = new ImageView(mainMenuBackground);

        //----------------Label FLEET HUNTER------------

       Label lblMainMenu = new Label("F L E E T   H U N T E R");

       lblMainMenu.setStyle(
                "-fx-font-family: \"Arial Black\";" +
                        "-fx-font-size: 90px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;" +
                        "-fx-effect: none;");

       lblMainMenu.setTranslateX(105);
       lblMainMenu.setTranslateY(10);

        //----------------Label player Name------------

        lblPlayerName = new Label("NAME:");

        lblPlayerName.setStyle("-fx-font-family: \"Verdana\";" +
                "-fx-text-fill: black;" +
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;" +
                "-fx-fill: #1e90ff;" +
                "-fx-stroke: #104e8b;" +
                "-fx-stroke-width: 0.8px;"+
                "-fx-opacity: 1");

        // ----------------TextField Player Name-------------

        TextField txtPlayerName = new TextField();
        txtPlayerName.setStyle(
                "-fx-text-fill: black;" +
                        "-fx-font-family: \"Verdana\";" +
                        "-fx-font-size: 16px;" +
                        "-fx-background-radius: 4px;" +
                        "-fx-border-color: white;" +
                        "-fx-border-width: 1px;" +
                        "-fx-border-radius: 4px;" +
                        "-fx-padding: 2 8 2 8;" +
                        "-fx-prompt-text-fill: #104e8b;" +
                        "-fx-opacity: 1;"+
                        "-fx-cursor: Hand");

        // --------------PLAY BUTTON----------

        // Create Play Button
        Button btnPlay = new Button("PLAY");

        // Design Play Button
        btnPlay.setStyle("-fx-background-color: linear-gradient(to bottom, #1e90ff, #104e8b);" +
                        "-fx-text-fill: linear-gradient(from 0% 0% to 0% 100%, #ffffff, #dbefff);"+
                        "-fx-text-fill: white;" +
                        "-fx-font-family: \"Verdana\";" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6px;" +
                        "-fx-border-color: white;" +
                        "-fx-border-width: 2px;" +
                        "-fx-border-radius: 2px;" +
                        "-fx-padding: 4 14 4 14;"+
                        "-fx-cursor: Hand");

        // Re-size Play Button
        btnPlay.setScaleX(2.9);
        btnPlay.setScaleY(2.5);

        // Position Play Button
        btnPlay.setTranslateX(610);
        btnPlay.setTranslateY(210);

        //---------------------- HBOX ----------------------------------
        HBox playerInfoHbox = new HBox();
        playerInfoHbox.setSpacing(5);
        playerInfoHbox.getChildren().addAll(lblPlayerName,txtPlayerName);

         //-------------------- Titled Pane ------------------------------

        TitledPane titledPanePLayerInfo = new TitledPane("PLAYER INFO",playerInfoHbox);

        titledPanePLayerInfo.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #1e90ff, #104e8b);" +
                        "-fx-text-fill: #104e8b;" +
                        "-fx-font-family: \"Verdana\";" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10px;" +
                        "-fx-border-color: #104e8b;" +
                        "-fx-border-width: 2px;" +
                        "-fx-border-radius: 0px;"+
                        "-fx-opacity: 0.7");

        titledPanePLayerInfo.setTranslateX(30);
        titledPanePLayerInfo.setTranslateY(180);

        Label lblChooseDrone = new Label("CHOOSE DRONE:");

        lblChooseDrone.setStyle(" -fx-font-family: \"Arial Black\";\n" +
                "-fx-text-fill: white;" +
                "    -fx-font-size: 28px;\n" +
                "    -fx-font-weight: bold;\n" +
                "    -fx-fill: linear-gradient(from 0% 0% to 0% 100%, #1e90ff, #104e8b);\n" +
                "    -fx-stroke: black;\n" +
                "    -fx-stroke-width: 1.5px;"+
                "-fx-effect: none;");

        lblChooseDrone.setTranslateX(30);
        lblChooseDrone.setTranslateY(300);

//--------------- Adding Drone Images, Flags, and Names -------------------------------

    // USA DRONE----------------------------------------------------------
        USDrone usDroneImage = new USDrone();

        usDroneImage.getUsDroneImageView().setTranslateY(360);
        usDroneImage.getUsDroneImageView().setTranslateX(110);

        usDroneImage.getUsDroneImageView().setSmooth(true);
        usDroneImage.getUsDroneImageView().setPreserveRatio(true);

        usDroneImage.getUsDroneImageView().setScaleX(1.35);
        usDroneImage.getUsDroneImageView().setScaleY(1.35);

        Image usFlagImage = new Image(getClass().getResource("/Flags/UsaFlag.png").toExternalForm());
        ImageView usFlagImageView = new ImageView(usFlagImage);

        usFlagImageView.setScaleX(0.22);
        usFlagImageView.setScaleY(0.20);

        usFlagImageView.setTranslateY(35);
        usFlagImageView.setTranslateX(-325);

       Label lblUsDrone = new Label(usDroneImage.getDroneName());

       lblUsDrone.setStyle("-fx-font-family: \"Verdana\";" +
                "-fx-text-fill: white;" +
               "-fx-font-size: 18px;" +
               "-fx-font-weight: bold;" +
               "-fx-fill: #1e90ff;" +
               "-fx-stroke: #104e8b;" +
               "-fx-stroke-width: 0.8px;");

        lblUsDrone.setTranslateX(115);
        lblUsDrone.setTranslateY(600);

    // China DRONE---------------------------------------------------------
        ChinaDrone chinaDroneImage = new ChinaDrone();
        chinaDroneImage.getChinaDroneImageView().setTranslateY(360);
        chinaDroneImage.getChinaDroneImageView().setTranslateX(415);

        chinaDroneImage.getChinaDroneImageView().setSmooth(true);
        chinaDroneImage.getChinaDroneImageView().setPreserveRatio(true);

        chinaDroneImage.getChinaDroneImageView().setScaleX(1.35);
        chinaDroneImage.getChinaDroneImageView().setScaleY(1.35);

        Image chinaFlagImage = new Image(getClass().getResource("/Flags/ChinaFlag.png").toExternalForm());
        ImageView chinaFlagImageView = new ImageView(chinaFlagImage);
        chinaFlagImageView.setScaleX(0.20);
        chinaFlagImageView.setScaleY(0.20);

        chinaFlagImageView.setTranslateY(35);
        chinaFlagImageView.setTranslateX(-23);

        Label lblChinaDrone = new Label(chinaDroneImage.getDroneName());

        lblChinaDrone.setStyle("-fx-font-family: \"Verdana\";" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;" +
                "-fx-fill: #1e90ff;" +
                "-fx-stroke: #104e8b;" +
                "-fx-stroke-width: 0.8px;");

        lblChinaDrone.setTranslateX(450);
        lblChinaDrone.setTranslateY(600);

    //Iran DRONE----------------------------------------------------------
        IranDrone iranDroneImage = new IranDrone();
        iranDroneImage.getIranDroneImageView().setTranslateY(370);
        iranDroneImage.getIranDroneImageView().setTranslateX(685);

        iranDroneImage.getIranDroneImageView().setSmooth(true);
        iranDroneImage.getIranDroneImageView().setPreserveRatio(true);

        iranDroneImage.getIranDroneImageView().setScaleX(1.5);
        iranDroneImage.getIranDroneImageView().setScaleY(1.5);

        Image iranFlagImage = new Image(getClass().getResource("/Flags/IranFlag.png").toExternalForm());
        ImageView iranFlagImageView = new ImageView(iranFlagImage);
        iranFlagImageView.setScaleX(0.16);
        iranFlagImageView.setScaleY(0.16);

        iranFlagImageView.setTranslateY(35);
        iranFlagImageView.setTranslateX(260);

        Label lblIranDrone = new Label(iranDroneImage.getDroneName());

        lblIranDrone.setStyle("-fx-font-family: \"Verdana\";" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;" +
                "-fx-fill: #1e90ff;" +
                "-fx-stroke: #104e8b;" +
                "-fx-stroke-width: 0.8px;");

        lblIranDrone.setTranslateX(705);
        lblIranDrone.setTranslateY(600);

    //Russia Drone-------------------------------------------------------
        RussiaDrone russiaDroneImage = new RussiaDrone();
        russiaDroneImage.getRussiaDroneImageView().setTranslateY(350);
        russiaDroneImage.getRussiaDroneImageView().setTranslateX(990);

        usDroneImage.getUsDroneImageView().setSmooth(true);
        usDroneImage.getUsDroneImageView().setPreserveRatio(true);

        russiaDroneImage.getRussiaDroneImageView().setScaleX(1.4);
        russiaDroneImage.getRussiaDroneImageView().setScaleY(1.4);

        Image russiaFlagImage = new Image(getClass().getResource("/Flags/RussiaFlag.png").toExternalForm());
        ImageView russiaFlagImageView = new ImageView(russiaFlagImage);

        russiaFlagImageView.setScaleX(0.22);
        russiaFlagImageView.setScaleY(0.22);

        russiaFlagImageView.setTranslateY(40);
        russiaFlagImageView.setTranslateX(553);

        Label lblRussiaDrone= new Label(russiaDroneImage.getDroneName());

        lblRussiaDrone.setStyle("-fx-font-family: \"Verdana\";" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;" +
                "-fx-fill: #1e90ff;" +
                "-fx-stroke: #104e8b;" +
                "-fx-stroke-width: 0.8px;");

        lblRussiaDrone.setTranslateX(1000);
        lblRussiaDrone.setTranslateY(600);

        //----------------------- Toggle Group & Radio Buttons ------------------------------------------------------------

    // Create a ToggleGroup
        ToggleGroup chosenDroneToggleGroup = new ToggleGroup();

    //US Radio Button
        RadioButton rbUsDrone = new RadioButton();
        rbUsDrone.setToggleGroup(chosenDroneToggleGroup);
        rbUsDrone.setTranslateX(260);
        rbUsDrone.setTranslateY(594);
        rbUsDrone.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-family: \"Verdana\";" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 5 0 5 5;" +
                        "-fx-background-color: transparent;" +
                        "-fx-border-color: transparent;"+
                        "-fx-cursor: Hand");

        //China Radio Button
        RadioButton rbChinaDrone = new RadioButton();
        rbChinaDrone.setToggleGroup(chosenDroneToggleGroup);
        rbChinaDrone.setTranslateX(513);
        rbChinaDrone.setTranslateY(594);
        rbChinaDrone.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-family: \"Verdana\";" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 5 0 5 5;" +
                        "-fx-background-color: transparent;" +
                        "-fx-border-color: transparent;"+
                        "-fx-cursor: Hand"
        );

       //Iran Radio Button
        RadioButton rbIranDrone = new RadioButton();
        rbIranDrone.setToggleGroup(chosenDroneToggleGroup);
        rbIranDrone.setTranslateX(825);
        rbIranDrone.setTranslateY(594);
        rbIranDrone.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-family: \"Verdana\";" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 5 0 5 5;" +
                        "-fx-background-color: transparent;" +
                        "-fx-border-color: transparent;"+
                        "-fx-cursor: Hand"
        );

    //Russia Radio Button
       RadioButton rbRussiaDrone = new RadioButton();
       rbRussiaDrone.setToggleGroup(chosenDroneToggleGroup);
       rbRussiaDrone.setTranslateX(1137);
       rbRussiaDrone.setTranslateY(594);
       rbRussiaDrone.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-family: \"Verdana\";" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 5 0 5 5;" +
                        "-fx-background-color: transparent;" +
                        "-fx-border-color: transparent;"+
                        "-fx-cursor: Hand");


       mainMenuLayout.getChildren().addAll(backgroundView,lblMainMenu, titledPanePLayerInfo,btnPlay,lblChooseDrone,
                usDroneImage.getUsDroneImageView(),usFlagImageView, lblUsDrone,
                chinaDroneImage.getChinaDroneImageView(),chinaFlagImageView, lblChinaDrone,
                iranDroneImage.getIranDroneImageView(),iranFlagImageView, lblIranDrone,
                russiaDroneImage.getRussiaDroneImageView(),russiaFlagImageView, lblRussiaDrone,
                rbUsDrone, rbChinaDrone, rbIranDrone, rbRussiaDrone);

       Image icon = new Image(getClass().getResourceAsStream("/Backgrounds/FleetHunterIcon.png"));
       stage.getIcons().add(icon);

       mainMenuScene = new Scene(mainMenuLayout, 1280, 720);
       stage.setTitle("Fleet Hunter");
       stage.setScene(mainMenuScene);
       stage.show();

       txtPlayerName.requestFocus();

//-------------------------------------------------------------------------------------------------------------------//
// ----------------------------------- 2.GAME LEVEL SCENE -----------------------------------------------------------//
//-------------------------------------------------------------------------------------------------------------------//

        Image seaBackground = new Image(getClass().getResource("/Backgrounds/Sea.png").toExternalForm());

        ImageView seaBackgroundView = new ImageView(seaBackground);

        Canvas gameLevelCanvas = new Canvas(1280, 720);

        Label lblScore = displayScoreContinuously();

        // Launch Button to move Drone to where It's pointing
        Button btnLaunch = new Button("LAUNCH");
        btnLaunch.setStyle("-fx-background-color: linear-gradient(to bottom, #1e90ff, #104e8b);" +
                        "-fx-text-fill: linear-gradient(from 0% 0% to 0% 100%, #ffffff, #dbefff);"+
                        "-fx-text-fill: white;" +
                        "-fx-font-family: \"Verdana\";" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6px;" +
                        "-fx-border-color: white;" +
                        "-fx-border-width: 2px;" +
                        "-fx-border-radius: 2px;" +
                        "-fx-padding: 4 14 4 14;"+
                        "-fx-cursor: Hand"
        );

        btnLaunch.setScaleX(1.5);
        btnLaunch.setScaleY(1.5);

        btnLaunch.setTranslateX(1135);
        btnLaunch.setTranslateY(665);

        // Left Button to rotate Drone leftwards
        Button btnLeft = new Button("LEFT");
        btnLeft.setStyle(  "-fx-background-color: linear-gradient(to bottom, #1e90ff, #104e8b);" +
                        "-fx-text-fill: linear-gradient(from 0% 0% to 0% 100%, #ffffff, #dbefff);"+
                        "-fx-text-fill: white;" +
                        "-fx-font-family: \"Verdana\";" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6px;" +
                        "-fx-border-color: white;" +
                        "-fx-border-width: 2px;" +
                        "-fx-border-radius: 2px;" +
                        "-fx-padding: 4 14 4 14;"+
                        "-fx-cursor: Hand");

        btnLeft.setScaleX(1.5);
        btnLeft.setScaleY(1.5);

        btnLeft.setTranslateX(30);
        btnLeft.setTranslateY(665);

        // Left Button to rotate Drone rightwards
        Button btnRight = new Button("RIGHT");
        btnRight.setStyle(  "-fx-background-color: linear-gradient(to bottom, #1e90ff, #104e8b);" +
                        "-fx-text-fill: linear-gradient(from 0% 0% to 0% 100%, #ffffff, #dbefff);"+
                        "-fx-text-fill: white;" +
                        "-fx-font-family: \"Verdana\";" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6px;" +
                        "-fx-border-color: white;" +
                        "-fx-border-width: 2px;" +
                        "-fx-border-radius: 2px;" +
                        "-fx-padding: 4 14 4 14;"+
                        "-fx-cursor: Hand");

        btnRight.setScaleX(1.5);
        btnRight.setScaleY(1.5);

        btnRight.setTranslateX(170);
        btnRight.setTranslateY(665);

        // Scoreboard button to get to Scoreboard Scene

        Button btnFinish = new Button("FINISH");

        btnFinish.setStyle(  "-fx-background-color: linear-gradient(to bottom, #1e90ff, #104e8b);" +
                        "-fx-text-fill: linear-gradient(from 0% 0% to 0% 100%, #ffffff, #dbefff);"+
                        "-fx-text-fill: white;" +
                        "-fx-font-family: \"Verdana\";" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6px;" +
                        "-fx-border-color: white;" +
                        "-fx-border-width: 2px;" +
                        "-fx-border-radius: 2px;" +
                        "-fx-padding: 2 12 2 12;"+
                        "-fx-cursor: Hand");

        btnFinish.setScaleX(1.5);
        btnFinish.setScaleY(1.5);
        btnFinish.setTranslateX(33);
        btnFinish.setTranslateY(50);

        // Create OR Deploy Button
        Button btnDeployDrone = new Button("DEPLOY");

        btnDeployDrone.setStyle(  "-fx-background-color: linear-gradient(to bottom, #1e90ff, #104e8b);" +
                "-fx-text-fill: linear-gradient(from 0% 0% to 0% 100%, #ffffff, #dbefff);"+
                "-fx-text-fill: white;" +
                "-fx-font-family: \"Verdana\";" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 6px;" +
                "-fx-border-color: white;" +
                "-fx-border-width: 2px;" +
                "-fx-border-radius: 2px;" +
                "-fx-padding: 2 12 2 12;"+
                "-fx-cursor: Hand");

        btnDeployDrone.setScaleX(1.5);
        btnDeployDrone.setScaleY(1.5);
        btnDeployDrone.setTranslateX(1155);
        btnDeployDrone.setTranslateY(13.5);

        ImageView explosionDrone = explosionView;
        explosionDrone.setFitWidth(150);
        explosionDrone.setFitHeight(150);

        btnDeployDrone.setOnAction(deploy -> {

            if(gameLevelLayout.getChildren().contains(chosenDrone)) {

                gameLevelLayout.getChildren().remove(chosenDrone);

                createNewDrone(rbUsDrone, rbChinaDrone, rbIranDrone ,
                        rbRussiaDrone, btnLaunch,
                        btnLeft, btnRight,
                        btnDeployDrone,btnDeployDrone);

                setUiToFront(rbUsDrone, rbChinaDrone, rbIranDrone,
                        rbRussiaDrone, btnLaunch, btnLeft,
                        btnRight, btnFinish, btnDeployDrone);
            }

        });

        // When PLAY BUTTON gets clicked, these lines of code are executed. . .
        btnPlay.setOnAction(play -> {

            // Create a new drone every 0.2 seconds, if the gameLevelLayout has No drone in it.
            Timeline creatingDroneTimeLine = new Timeline(
                    new KeyFrame(Duration.seconds(0.2), e -> {

                        if(!gameLevelLayout.getChildren().contains(chosenDrone)) {

                            createNewDrone(rbUsDrone, rbChinaDrone, rbIranDrone, rbRussiaDrone,
                                    btnLaunch, btnLeft, btnRight,btnFinish, btnDeployDrone);

                            causeCollision();

                            if(gameLevelLayout.getChildren().contains(warshipBoxCollider) )
                            {gameLevelLayout.getChildren().remove(warshipBoxCollider);}
                            if(gameLevelLayout.getChildren().contains(droneBoxCollider)){
                                gameLevelLayout.getChildren().remove(droneBoxCollider);}

                            setUiToFront(rbUsDrone, rbChinaDrone, rbIranDrone,
                                    rbRussiaDrone, btnLaunch, btnLeft,
                                    btnRight, btnFinish, btnDeployDrone);

                        }
                    })
            );

            creatingDroneTimeLine.setCycleCount(Timeline.INDEFINITE);
            creatingDroneTimeLine.play();

            isHandled = handleException(rbUsDrone, rbChinaDrone,
                     rbIranDrone, rbRussiaDrone,
                   txtPlayerName);

            if(!isHandled){return;}


            if(rbUsDrone.isSelected()) {
                USDrone usDrone = new USDrone();
                chosenDrone = usDrone.getUsDroneImageView();
            }
            else if(rbChinaDrone.isSelected()) {
                ChinaDrone chinaDrone = new ChinaDrone();
                chosenDrone = chinaDrone.getChinaDroneImageView();
            }
            else if(rbIranDrone.isSelected()) {
                IranDrone iranDrone = new IranDrone();
                chosenDrone = iranDrone.getIranDroneImageView();
            }
            else if(rbRussiaDrone.isSelected()) {
                RussiaDrone russiaDrone = new RussiaDrone();
                chosenDrone = russiaDrone.getRussiaDroneImageView();
            }

            addingNewWarship();

            // Main Adding All Method. . .
            gameLevelLayout.getChildren().addAll(gameLevelCanvas, seaBackgroundView,
                    lblScore, btnLaunch, btnLeft, btnRight,btnDeployDrone,
                    btnFinish, newWarship);

            // remove and create a new Warship every 12.5 seconds
            Timeline warshipTimeline = new Timeline(
                    new KeyFrame(Duration.seconds(12.5), e -> {

                        gameLevelLayout.getChildren().remove(newWarship);

                        addingNewWarship();

                        gameLevelLayout.getChildren().add(newWarship);

                        setUiToFront(rbUsDrone, rbChinaDrone, rbIranDrone,
                                rbRussiaDrone, btnLaunch, btnLeft,
                                btnRight, btnFinish,btnDeployDrone);

                    })
            );

            warshipTimeline.setCycleCount(Timeline.INDEFINITE); // Indefinite = Forever
            warshipTimeline.play();

            gameLevelScene = new Scene(gameLevelLayout, 1280, 720);

            setUiToFront(rbUsDrone, rbChinaDrone, rbIranDrone,
                    rbRussiaDrone, btnLaunch, btnLeft,
                    btnRight, btnFinish, btnDeployDrone);

            stage.setScene(gameLevelScene);
            stage.setTitle("Fleet Hunter");
            stage.show();

        }); // End play.setOnAction Method

        //When Launch Button gets clicked, These lines of code are executed. . .
        btnLaunch.setOnAction(launch -> {Drone.moveForward(chosenDrone);});

        //When Left Button gets clicked, These lines of code are executed . . .
        btnLeft.setOnAction(left -> {Drone.rotateLeft(chosenDrone);});

        //When Right Button gets clicked, These lines of code are executed . . .
        btnRight.setOnAction(right -> {Drone.rotateRight(chosenDrone);});

//-------------------------------------------------------------------------------------------------------------------//
// ------------------------------------ 3.SCOREBOARD SCENE ----------------------------------------------------------//
//-------------------------------------------------------------------------------------------------------------------//

        scoreboardLayout = new Pane();

        Image scoreboardImage = new Image(getClass().getResource("/Backgrounds/Scoreboard.png").toExternalForm());

        ImageView scoreboardImageView = new ImageView(scoreboardImage);

        Label lblMissionReport = new Label("M I S S I O N   R E P O R T");

        lblMissionReport.setStyle(
                "-fx-font-family: \"Arial Black\";" +
                        "-fx-font-size: 80px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;" +
                        "-fx-effect: none;");

        lblMissionReport.setTranslateX(85);
        lblMissionReport.setTranslateY(40);

        Label lblName = new Label("PLAYER NAME");

        Label lblWarshipDestroyed = new Label("WARSHIPS DESTROYED");

        Label lblDroneName = new Label("DRONE NAME");

        Label lblDeveloperName = new Label("DEVELOPED BY AYOUB SHINAB");
        lblDeveloperName.setStyle(
                "-fx-font-family: \"Arial Black\";" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;" +
                        "-fx-effect: none;");

        lblDeveloperName.setTranslateX(10);
        lblDeveloperName.setTranslateY(695);

        // Restart Mission Button to get back to MainMenu
        Button btnRestart = new Button("RESTART");

        btnRestart.setStyle("-fx-background-color: linear-gradient(to bottom, #1e90ff, #104e8b);" +
                        "-fx-text-fill: linear-gradient(from 0% 0% to 0% 100%, #ffffff, #dbefff);"+
                        "-fx-text-fill: white;" +
                        "-fx-font-family: \"Verdana\";" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6px;" +
                        "-fx-border-color: white;" +
                        "-fx-border-width: 2px;" +
                        "-fx-border-radius: 2px;" +
                        "-fx-padding: 2 12 2 12;"+
                        "-fx-cursor: Hand");

        btnRestart.setScaleX(2.4);
        btnRestart.setScaleY(2.4);

        btnRestart.setTranslateX(610);
        btnRestart.setTranslateY(650);

        Button btnClear = new Button("RESET SCOREBOARD");

        btnClear.setStyle("-fx-background-color: linear-gradient(to bottom, #1e90ff, #104e8b);" +
                "-fx-text-fill: linear-gradient(from 0% 0% to 0% 100%, #ffffff, #dbefff);"+
                "-fx-text-fill: white;" +
                "-fx-font-family: \"Verdana\";" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 6px;" +
                "-fx-border-color: white;" +
                "-fx-border-width: 2px;" +
                "-fx-border-radius: 2px;" +
                "-fx-padding: 2 12 2 12;"+
                "-fx-cursor: Hand");

        btnClear.setScaleX(1.5);
        btnClear.setScaleY(1.7);

        btnClear.setTranslateX(45);
        btnClear.setTranslateY(15);


        scoreboardScene = new Scene(scoreboardLayout, 1280, 720);

        ScrollPane verticalScrollingPane = new ScrollPane(gpHighestScores);
        verticalScrollingPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        verticalScrollingPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        verticalScrollingPane.setFitToWidth(true);
        verticalScrollingPane.setPannable(false);
        verticalScrollingPane.setVvalue(0);

        gpHighestScores.setHgap(35);
        gpHighestScores.setVgap(10);
        gpHighestScores.setAlignment(Pos.TOP_CENTER);
        gpHighestScores.setPadding(new Insets(5, 40, 5, 10));

        verticalScrollingPane.prefHeightProperty()
                .bind(scoreboardScene.heightProperty().multiply(0.5));

        TitledPane titledPaneScoreboard = new TitledPane("SCOREBOARD", verticalScrollingPane);

        titledPaneScoreboard.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #1e90ff, #104e8b);" +
                        "-fx-text-fill: #104e8b;" +
                        "-fx-font-family: \"Verdana\";" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10px;" +
                        "-fx-border-color: #104e8b;" +
                        "-fx-border-width: 2px;" +
                        "-fx-border-radius: 0px;" +
                        "-fx-opacity: 0.7;"
        );

        titledPaneScoreboard.setTranslateX(345);
        titledPaneScoreboard.setTranslateY(170);

        scoreboardLayout.getChildren().addAll(scoreboardImageView, btnRestart,
                lblMissionReport, titledPaneScoreboard,
                lblDeveloperName, btnClear);

        //When Finish Button gets clicked, These lines of code are executed . . .
        btnFinish.setOnAction(finish -> {

            addDataToGridPane(rbUsDrone, rbChinaDrone, rbIranDrone, rbRussiaDrone,
                    lblUsDrone, lblChinaDrone, lblIranDrone, lblRussiaDrone,
                    txtPlayerName, lblName, lblWarshipDestroyed, lblDroneName);

            verticalScrollingPane.setVvalue(0);

            stage.setTitle("Fleet Hunter");
            stage.setScene(scoreboardScene);

        });

        //When Clear Button gets clicked, These lines of code are executed . . .
        btnClear.setOnAction(event -> {

            SaveManager.clearData();

            gpHighestScores.getChildren().clear();

            System.out.println("Scoreboard cleared!");

            verticalScrollingPane.setVvalue(0);
            rbUsDrone.setSelected(false);
            rbChinaDrone.setSelected(false);
            rbIranDrone.setSelected(false);
            rbRussiaDrone.setSelected(false);
            txtPlayerName.requestFocus();
            txtPlayerName.clear();
            numberOfWarshipsDestroyed = 0;
            lblScore.setText("  WARSHIPS DESTROYED: " + numberOfWarshipsDestroyed + "  ");

            //Clear Rows and columns

            rowIndex = 2;
            columnIndex = 1;

            stage.setTitle("Fleet Hunter");
            stage.setScene(mainMenuScene);
            stage.show();

            if(stage.isShowing()){

                btnPlay.setOnAction(play -> {

                    isHandled = handleException(rbUsDrone, rbChinaDrone,
                            rbIranDrone, rbRussiaDrone,
                            txtPlayerName);

                    if(!isHandled){return;}

                    gameLevelLayout.getChildren().remove(chosenDrone);

                    if(!gameLevelLayout.getChildren().contains(chosenDrone)) {

                        createNewDrone(rbUsDrone, rbChinaDrone,
                                rbIranDrone, rbRussiaDrone,
                                btnLaunch, btnLeft,
                                btnRight, btnFinish, btnDeployDrone);

                    }

                    setUiToFront(rbUsDrone, rbChinaDrone, rbIranDrone,
                            rbRussiaDrone, btnLaunch, btnLeft,
                            btnRight, btnFinish, btnDeployDrone);

                    stage.setScene(gameLevelScene);
                    stage.setTitle("Fleet Hunter");
                    stage.show();

                });
            }

        });

        //When Restart Button gets clicked, These lines of code are executed . . .
        btnRestart.setOnAction(event -> {

            rbUsDrone.setSelected(false);
            rbChinaDrone.setSelected(false);
            rbIranDrone.setSelected(false);
            rbRussiaDrone.setSelected(false);
            txtPlayerName.requestFocus();
            txtPlayerName.clear();
            numberOfWarshipsDestroyed = 0;
            lblScore.setText("  WARSHIPS DESTROYED: " + numberOfWarshipsDestroyed + "  ");

            //Reset Column and Row Indexes
            rowIndex = 2;
            columnIndex = 1;

            stage.setTitle("Fleet Hunter");
            stage.setScene(mainMenuScene);
            stage.show();

            if(stage.isShowing()){

                btnPlay.setOnAction(play -> {

                    isHandled = handleException(rbUsDrone, rbChinaDrone,
                            rbIranDrone, rbRussiaDrone,
                            txtPlayerName);

                    if(!isHandled){return;}

                    gameLevelLayout.getChildren().remove(chosenDrone);

                    if(!gameLevelLayout.getChildren().contains(chosenDrone)) {

                        createNewDrone(rbUsDrone, rbChinaDrone,
                                rbIranDrone, rbRussiaDrone,
                                btnLaunch, btnLeft,
                                btnRight, btnFinish, btnDeployDrone);

                    }

                    setUiToFront(rbUsDrone, rbChinaDrone, rbIranDrone,
                            rbRussiaDrone, btnLaunch, btnLeft,
                            btnRight, btnFinish, btnDeployDrone);

                    stage.setScene(gameLevelScene);
                    stage.setTitle("Fleet Hunter");
                    stage.show();

                });
            }
        });

    } // End start() Method

// Creating Drones
    public void createNewDrone(RadioButton rbUsDrone, RadioButton rbChinaDrone,
                               RadioButton rbIranDrone, RadioButton rbRussiaDrone,
                               Button btnLaunch, Button btnLeft,
                               Button btnRight, Button btnFinish, Button btnDeployDrone) {

            ImageView newDrone = null;

            if(rbUsDrone.isSelected()) {newDrone = new USDrone().getUsDroneImageView();}
            else if(rbChinaDrone.isSelected()) {newDrone = new ChinaDrone().getChinaDroneImageView();}
            else if(rbIranDrone.isSelected()) {newDrone = new IranDrone().getIranDroneImageView();}
            else if(rbRussiaDrone.isSelected()) {newDrone = new RussiaDrone().getRussiaDroneImageView();}

            if (newDrone != null) {

                chosenDrone = newDrone;

                gameLevelLayout.getChildren().add(chosenDrone);

                setUiToFront(rbUsDrone, rbChinaDrone, rbIranDrone,
                        rbRussiaDrone, btnLaunch, btnLeft,
                        btnRight, btnFinish,btnDeployDrone);

            }

    } // End createNewDrone() Method

    //Creating Warships
    public ImageView createNewWarship(ImageView newWarship){

    // [+] Create a Destroyer . . .
        Destroyer myDestroyer = new Destroyer();
        ImageView myDestroyerImageView = Warships.getWarshipImageView(myDestroyer.getDestroyerImageView());
        myDestroyerImageView.toBack();

    // [+] Create an Aircraft Carrier . . .
        AircraftCarrier myAircraftCarrier = new AircraftCarrier();
        ImageView myAircraftCarrierImageView =  Warships.getWarshipImageView(myAircraftCarrier.getAircraftCarrierImageView());
        myAircraftCarrierImageView.toBack();

    // [+] Create a Submarine . . .
        Submarine mySubmarine = new Submarine();
        ImageView  mySubmarineImageView =  Warships.getWarshipImageView(mySubmarine.getSubmarineImageView());
        mySubmarine.getSubmarineImageView().toBack();

        Random randValue = new Random();

        int chosenWarshipNum = randValue.nextInt(3);

        if(chosenWarshipNum == 0){newWarship = myDestroyerImageView;}
        else if(chosenWarshipNum == 1){newWarship = mySubmarineImageView;}
        if(chosenWarshipNum == 2){newWarship = myAircraftCarrierImageView;}

        if(newWarship.getTranslateX() == 550 && newWarship.getTranslateX() == 590){

            newWarship.setTranslateX(300);

            System.out.println("The X position of  the Warship has been set to " + newWarship.getTranslateX());
        }

        return newWarship;

    } // End createNewWarship() Method

    public void addingNewWarship(){

        newWarship = createNewWarship(newWarship);

        Warships.moveWarship(newWarship);

    } // End addingNewWarship() Method

    public void causeCollision() {

        ImageView warshipExplosion = explosionView;

        warshipExplosion.setFitHeight(300);
        warshipExplosion.setFitWidth(300);

         /*
          // making the Collider visible To observe the position and motion of the Collider.
       droneBoxCollider.setFill(Color.color(1, 0, 0, 0.3));
       warshipBoxCollider.setFill(Color.color(1, 0, 0, 0.3)); */

        droneBoxCollider.setFill(Color.TRANSPARENT);
        warshipBoxCollider.setFill(Color.TRANSPARENT);

        if(!gameLevelLayout.getChildren().contains(droneBoxCollider)) {
            gameLevelLayout.getChildren().add(droneBoxCollider);
        }

        if (!gameLevelLayout.getChildren().contains(warshipBoxCollider)){
            gameLevelLayout.getChildren().add(warshipBoxCollider);
        }

        Timeline checkCollision = new Timeline();

        checkCollision.getKeyFrames().add(new KeyFrame(Duration.millis(20), e -> {

                    droneBoxCollider.setTranslateX(chosenDrone.getTranslateX() + 70);
                    droneBoxCollider.setTranslateY(chosenDrone.getTranslateY() + 10);

                    warshipBoxCollider.setTranslateX(newWarship.getTranslateX() + 155);
                    warshipBoxCollider.setTranslateY(newWarship.getTranslateY() + 65);

                    droneBoxCollider.setRotate(chosenDrone.getRotate());

                    if (droneBoxCollider.getBoundsInParent().intersects(warshipBoxCollider.getBoundsInParent())) {

                            gameLevelLayout.getChildren().removeAll(droneBoxCollider,
                                    warshipBoxCollider,
                                    chosenDrone, newWarship);

                            gameLevelLayout.getChildren().add(warshipExplosion);

                            collisionOccurred = true;

                            checkCollision.stop();

                            gameLevelLayout.getChildren().removeAll(droneBoxCollider,warshipBoxCollider);

                            warshipExplosion.setTranslateX(newWarship.getTranslateX() + 50);
                            warshipExplosion.setTranslateY(newWarship.getTranslateY() + 90);

                            PauseTransition pauseExplosion = new PauseTransition(Duration.seconds(1.15));

                            pauseExplosion.setOnFinished(pauseEx -> {
                                 gameLevelLayout.getChildren().removeAll(warshipExplosion);

                                 collisionOccurred = false;
                            });

                            pauseExplosion.play();
                    }
              })
        );

        checkCollision.setCycleCount(Timeline.INDEFINITE);
        checkCollision.play();

        if (gameLevelLayout.getChildren().contains(warshipBoxCollider)) {
            gameLevelLayout.getChildren().remove(warshipBoxCollider);
        }
        if (gameLevelLayout.getChildren().contains(droneBoxCollider)) {
            gameLevelLayout.getChildren().remove(droneBoxCollider);
        }

        gameLevelLayout.getChildren().removeAll(warshipBoxCollider, droneBoxCollider);


        }// End causeCollision{} Class

    public Label displayScoreContinuously(){

        lblScore = new Label("  WARSHIPS DESTROYED: " + numberOfWarshipsDestroyed + "  ");

        lblScore.setStyle(" -fx-font-family: \"Arial Black\";\n" +
                "-fx-text-fill: white;" +
                "    -fx-font-size: 20px;\n" +
                "    -fx-font-weight: bold;\n" +
                "    -fx-fill: linear-gradient(from 0% 0% to 0% 100%, #1e90ff, #104e8b);\n" +
                "    -fx-stroke: black;\n" +
                "    -fx-stroke-width: 1.5px;"+
                "-fx-effect: none;" +
                "-fx-background-color: linear-gradient(to bottom, #1e90ff, #104e8b);");

        lblScore.setTranslateX(13);
        lblScore.setTranslateY(5);

        Timeline updatingScore = new Timeline();

        updatingScore.getKeyFrames().add(new KeyFrame(Duration.millis(20), isCollided -> {

            if(collisionOccurred) {

               numberOfWarshipsDestroyed++;

                lblScore.setText("  WARSHIPS DESTROYED: " + numberOfWarshipsDestroyed + "  ");

                lblScore.toFront();

                collisionOccurred = false;

            }
        }

        ));
        updatingScore.setCycleCount(Timeline.INDEFINITE);
        updatingScore.play();
        lblScore.toFront();
        return  lblScore;
    }// End displayScoreContinuously() Method


    public boolean handleException(RadioButton rbUsDrone, RadioButton rbChinaDrone,
            RadioButton rbIranDrone, RadioButton rbRussiaDrone,
            TextField txtPlayerName){

        if(rbUsDrone.isSelected() == false  &&
                !rbChinaDrone.isSelected()  &&
                !rbIranDrone.isSelected()   &&
                !rbRussiaDrone.isSelected() ||
                txtPlayerName.getText().trim().isEmpty()) {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Mission Error");
            alert.setHeaderText("No Drone Selected & Name Entered");
            alert.setContentText("Please choose a Drone & enter your name to play!");
            alert.showAndWait();

            txtPlayerName.requestFocus();

            return false;
        }

        return true;

    }// End handleException() Method

    public void setUiToFront(RadioButton rbUsDrone, RadioButton rbChinaDrone,
                             RadioButton rbIranDrone, RadioButton rbRussiaDrone,
                             Button btnLaunch, Button btnLeft,
                             Button btnRight, Button btnFinish, Button btnDeployDrone){

            lblScore.toFront();
            btnLaunch.toFront();
            btnLeft.toFront();
            btnRight.toFront();
            btnFinish.toFront();
            btnDeployDrone.toFront();
    }

    public void addDataToGridPane(
            RadioButton rbUsDrone, RadioButton rbChinaDrone,
            RadioButton rbIranDrone, RadioButton rbRussiaDrone,
            Label lblUsDrone, Label lblChinaDrone, Label lblIranDrone,
            Label lblRussiaDrone, TextField txtPlayerName,
            Label lblName, Label lblWarshipDestroyed, Label lblDroneName) {

        // Clear once
        gpHighestScores.getChildren().clear();

        // Headers
        gpHighestScores.add(lblName, 1, 1);
        gpHighestScores.add(lblWarshipDestroyed, 2, 1);
        gpHighestScores.add(lblDroneName, 3, 1);

        // Create current data
        String playerName = txtPlayerName.getText();
        String warships = Integer.toString(numberOfWarshipsDestroyed);
        String droneName = "";

        if (rbUsDrone.isSelected()) droneName = lblUsDrone.getText();
        else if (rbChinaDrone.isSelected()) droneName = lblChinaDrone.getText();
        else if (rbIranDrone.isSelected()) droneName = lblIranDrone.getText();
        else if (rbRussiaDrone.isSelected()) droneName = lblRussiaDrone.getText();

        Data newData = new Data(playerName, warships, droneName);

        // Save
        SaveManager.saveData(newData);

        // Load ALL data
        ArrayList<Data> dataList = SaveManager.loadData();

        // Debug (important)
        System.out.println("Loaded scores: " + dataList.size());

        // Fill GridPane
        int row = 2;

        for (Data d : dataList) {

            Label name = new Label(d.getPlayerName());
            Label wd = new Label(d.getWarshipsDestroyed());
            Label drone = new Label(d.getDroneName());

            gpHighestScores.add(name, 1, row);
            gpHighestScores.add(wd, 2, row);
            gpHighestScores.add(drone, 3, row);

            row++;
        }
    } // End addDataToGridPane() Function

    public static void main(String[] args) {
        launch(args);
    }

} // End HelloApplication{} Class
