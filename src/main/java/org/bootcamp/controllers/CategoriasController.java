package org.bootcamp.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class CategoriasController {
    @FXML private VBox handleCategorias;
    @FXML private TextField descriptorField;
    @FXML private ComboBox<?> TipoCombo;
    @FXML private Label messageLabel;
    @FXML private TableView<?> categoryTable;
    @FXML private TableColumn<?,?> descriptionCol;
    @FXML private TableColumn<?,?> TipoCol;

    @FXML private void handleAdicionar() {}

    @FXML private void handleApagar() {}
}