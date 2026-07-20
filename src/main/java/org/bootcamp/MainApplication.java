package org.bootcamp;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import org.bootcamp.enums.Type;
import org.bootcamp.models.Category;
import org.bootcamp.models.Income;
import org.bootcamp.models.Expenses;
import org.bootcamp.models.Transactions;
import org.bootcamp.models.*;

public class MainApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/main.fxml"));

        Scene scene =new Scene(loader.load(), 700,500);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Sistema de Gestao Financeira");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);




    }
}
