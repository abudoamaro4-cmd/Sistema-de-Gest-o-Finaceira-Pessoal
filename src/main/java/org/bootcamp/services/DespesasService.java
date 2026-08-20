package org.bootcamp.services;

import org.bootcamp.dao.TransactionDAO;
import org.bootcamp.dao.TransactionDAOImpl;
import org.bootcamp.enums.Type;
import org.bootcamp.models.Transactions;

import java.util.List;

public class DespesasService {
    TransactionDAO transactionDAO=new TransactionDAOImpl();

    public void CriarDespesa(Transactions transactions){
        transactionDAO.createTransaction(transactions);
    }



    public List<Transactions> listarD(Type type){
        return transactionDAO.getTransactionsByType(type);
    }
}
