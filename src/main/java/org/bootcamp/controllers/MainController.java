package org.bootcamp.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import org.bootcamp.utils.LoaderContent;

import java.awt.*;
import java.io.IOException;

public class MainController {

    private LoaderContent loaderContent=new LoaderContent();

    private void abrirTela(String caminho) throws IOException{
        VBox tela = loaderContent.content(caminho);
        contentArea.getChildren().clear();
        contentArea.getChildren().add(tela);
    }


    @FXML private AnchorPane contentArea;


    @FXML
    private  void initialize()throws IOException{
        abrirTela("/views/dashboard.fxml");
    }


    @FXML
    private void handleReceitas() throws IOException {
    abrirTela("/views/receitas.fxml");
    }
    @FXML
    private void handleDashboard() throws IOException {
        abrirTela("/views/dashboard.fxml");
    }
    @FXML
    private void handleDespesas() throws IOException {
        abrirTela("/views/despesas.fxml");
    }
    @FXML
    private void handleRelatorios() throws IOException {
        abrirTela("/views/relatorios.fxml");
    }

    @FXML
    private void handleCategorias() throws IOException{
        abrirTela("/views/categorias.fxml");
    }
}
