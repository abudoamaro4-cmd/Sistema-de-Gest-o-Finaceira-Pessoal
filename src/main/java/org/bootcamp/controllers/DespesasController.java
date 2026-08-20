package org.bootcamp.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.bootcamp.dao.CategoryDao;
import org.bootcamp.dao.CategoryDaoImpl;
import org.bootcamp.dao.UserDao;
import org.bootcamp.dao.UserDaoImpl;
import org.bootcamp.enums.Type;
import org.bootcamp.models.Category;
import org.bootcamp.models.Expenses;
import org.bootcamp.models.Transactions;
import org.bootcamp.models.Users;
import org.bootcamp.services.DespesasService;

import java.awt.*;
import java.time.LocalDate;

public class DespesasController {

    @FXML private TextField descriptorField;
    @FXML private TextField valorField;
    @FXML private DatePicker dataPicker;
    @FXML private ComboBox<?> categoryCombo;
    @FXML private Label messageLabel;
    @FXML private TableView <Transactions> expensesTable;
    @FXML private TableColumn<Transactions,LocalDate>dataCol;
    @FXML private TableColumn<Transactions,String>descriptionCol;
    @FXML private TableColumn<Transactions,Category>categoryCol;
    @FXML private TableColumn<Transactions,Double>amountCol;

    private Users currentUser;
    private DespesasService service=new DespesasService();


 @FXML public void initialize(){
     UserDao userDao=new UserDaoImpl();
     currentUser=userDao.getUser(1);

     dataCol.setCellValueFactory(new PropertyValueFactory<>("data"));
     amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
     descriptionCol.setCellValueFactory(new PropertyValueFactory<>("descritions"));
     categoryCol.setCellValueFactory(new PropertyValueFactory<>("Category"));

     Carregar();

 }

    @FXML private void handleAdicionar() {
        String descritor=descriptorField.getText();
        double amount = Double.parseDouble(valorField.getText());
        LocalDate date= dataPicker.getValue();

        CategoryDao categoryDao = new CategoryDaoImpl();
        Category category=categoryDao.getCategory(2);
        System.out.println(currentUser);

        Transactions transactions=new Expenses(0, Type.EXPENSE,date,descritor,amount,category,currentUser);
        service.CriarDespesa(transactions);
        Carregar();

    }

    @FXML private void handleApagar() {
    }

    public void Carregar(){
        expensesTable.getItems().clear();
        expensesTable.getItems().addAll(service.listarD(Type.EXPENSE));
    }
}
