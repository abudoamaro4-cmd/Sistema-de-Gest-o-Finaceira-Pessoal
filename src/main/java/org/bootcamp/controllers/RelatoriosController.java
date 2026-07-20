package org.bootcamp.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class RelatoriosController {
@FXML private DatePicker dataIniciopicker;
@FXML private DatePicker dataFimPicker;
@FXML private Label totalIncomesLabel;
@FXML private Label totalExpensesLabel;
@FXML private Label balanceLabel;
    @FXML private TableView<?> reportTable;
    @FXML private TableColumn<?,?> dateCol;
    @FXML private TableColumn<?,?> descriptionCol;
    @FXML private TableColumn<?,?> typeCol;
    @FXML private TableColumn<?,?> amountCol;



   @FXML private void handleFiltrar() {}
    @FXML private void handleExportarCSV() {}
}
