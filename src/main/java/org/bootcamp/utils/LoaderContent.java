package org.bootcamp.utils;


import javafx.fxml.FXMLLoader;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class LoaderContent {
    public VBox content(String caminho) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(caminho));
        VBox loaderVbox=loader.load();
        return loaderVbox;
    }
}
