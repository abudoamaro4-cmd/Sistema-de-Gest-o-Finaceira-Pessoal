package org.bootcamp.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.awt.*;

public class DespesasController {
    @FXML
    private TextField descriptorField;

    @FXML private TextField valorField;
    @FXML private DatePicker dataPicker;
    @FXML private ComboBox<?> categoryCombo;
    @FXML private Label messageLabel;
    @FXML private TableView <?> expensesTable;


    @FXML private void handleAdicionar() {
    }

    @FXML private void handleApagar() {
    }
}
