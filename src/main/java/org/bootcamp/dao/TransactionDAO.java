package org.bootcamp.dao;

import org.bootcamp.enums.Type;
import org.bootcamp.models.Transactions;

import java.util.List;

public interface TransactionDAO {

    void createTransaction(Transactions transactions);
    void updateTransaction(Transactions transactions);
    void deleteTransaction(int id);

    Transactions getTransactions(int id);

    List<Transactions> showAllTransactions();
    List<Transactions> getTransactionsByType(Type type);

    double getTotalAmountByType(Type type);
}
