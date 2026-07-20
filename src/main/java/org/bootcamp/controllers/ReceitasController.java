package org.bootcamp.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.awt.*;

public class ReceitasController {
@FXML private TextField descriptorField;
@FXML private TextField valorField;
@FXML private DatePicker dataPicker;
@FXML private ComboBox<?> categoryCombo;
@FXML private Label messageLabel;
@FXML private TableView<?> incomesTable;
@FXML private TableColumn<?,?> dataCol;
@FXML private TableColumn<?,?> descriptionCol;
@FXML private TableColumn<?,?> categoryCol;
@FXML private TableColumn<?,?> amountCol;




    @FXML private void handleAdicionar() {}
    @FXML private void handleApagar() {}
}
