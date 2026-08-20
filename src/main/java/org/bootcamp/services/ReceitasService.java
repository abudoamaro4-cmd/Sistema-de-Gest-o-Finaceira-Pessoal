package org.bootcamp.services;

import org.bootcamp.dao.TransactionDAO;
import org.bootcamp.dao.TransactionDAOImpl;
import org.bootcamp.enums.Type;
import org.bootcamp.models.Category;
import org.bootcamp.models.Income;
import org.bootcamp.models.Transactions;

import java.time.LocalDate;
import java.util.List;

public class ReceitasService {

    private TransactionDAO transactionDAO= new TransactionDAOImpl();


public void criarReceita(Transactions transactions){
    transactionDAO.createTransaction(transactions);
    System.out.println("service workin");
}

public void delete(int id){
    transactionDAO.deleteTransaction(id);
}

    public List<Transactions> listar(Type type){
        return transactionDAO.getTransactionsByType(type);
    }
}
