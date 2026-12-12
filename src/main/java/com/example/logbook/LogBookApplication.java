package com.example.logbook;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class LogBookApplication extends Application
{
    @Override
    public void start(Stage stage) throws IOException
    {

        FXMLLoader fxmlLoader = new FXMLLoader(LogBookApplication.class.getResource("logbook.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 500);
        stage.setTitle("LogBook");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
}
