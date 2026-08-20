package org.bootcamp.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.bootcamp.dao.CategoryDaoImpl;
import org.bootcamp.dao.UserDao;
import org.bootcamp.dao.UserDaoImpl;
import org.bootcamp.dao.CategoryDao;
import org.bootcamp.enums.Type;
import org.bootcamp.models.Category;
import org.bootcamp.models.Income;
import org.bootcamp.models.Transactions;
import org.bootcamp.models.Users;
import org.bootcamp.services.ReceitasService;

import java.time.LocalDate;

public class ReceitasController {
@FXML private TextField descriptorField;
@FXML private TextField valorField;
@FXML private DatePicker dataPicker;
@FXML private ComboBox<Category> categoryCombo;
@FXML private Label messageLabel;
@FXML private TableView<Transactions> incomesTable;
@FXML private TableColumn<Transactions, LocalDate> dataCol;
@FXML private TableColumn<Transactions, String> descriptionCol;
@FXML private TableColumn<Transactions, Category> categoryCol;
@FXML private TableColumn<Transactions,Double> amountCol;


private ReceitasService service = new ReceitasService();

private Users currentUser;


@FXML public void initialize(){
    UserDao userDao = new UserDaoImpl();
    currentUser= userDao.getUser(1);

    dataCol.setCellValueFactory(new PropertyValueFactory<>("data"));
    amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
    descriptionCol.setCellValueFactory(new PropertyValueFactory<>("descritions"));
    categoryCol.setCellValueFactory(new PropertyValueFactory<>("Category"));


    carregarData();


}


    private void carregarData() {
    incomesTable.getItems().clear();
    incomesTable.getItems().addAll(service.listar(Type.INCOME));

    }

    @FXML private void handleAdicionar() {

    String descritor=descriptorField.getText();
    double amount = Double.parseDouble(valorField.getText());
    LocalDate date = dataPicker.getValue();

        CategoryDao categoryDao=new CategoryDaoImpl();

        Category categoria= categoryDao.getCategory(2);

        System.out.println("User: " + currentUser);
        System.out.println("Categoria: " + categoria);


        Transactions transactions=new Income(0,Type.INCOME,date,descritor,amount,categoria,currentUser);
        service.criarReceita(transactions);
        System.out.println("adicionado");
        carregarData();

    }
    @FXML private void handleApagar() {}
}
