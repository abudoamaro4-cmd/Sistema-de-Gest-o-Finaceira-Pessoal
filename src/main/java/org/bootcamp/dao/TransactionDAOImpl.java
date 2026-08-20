package org.bootcamp.dao;

import org.bootcamp.db.DataBaseConection;
import org.bootcamp.enums.Type;
import org.bootcamp.models.*;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAOImpl implements TransactionDAO{
    @Override
    public void createTransaction(Transactions transactions) {
        String sql= "INSERT INTO transactions(amount,date,description,categoryId,userId,type) VALUES (?,?,?,?,?,?) RETURNING id";

        try(Connection connection = DataBaseConection.databaseConnection();
            PreparedStatement ps = connection.prepareStatement(sql)){

            ps.setDouble(1,transactions.getAmount());
            ps.setDate(2,java.sql.Date.valueOf(transactions.getData()));
            ps.setString(3, transactions.getDescritions());
            ps.setInt(4,transactions.getCategory().getId());
            ps.setInt(5,transactions.getUser().getId());
            ps.setString(6, transactions.getType().name());

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                transactions.setId(rs.getInt("id"));
            }

        }
        catch (SQLException e){
            throw new RuntimeException(e);

        }

    }

    @Override
    public void updateTransaction(Transactions transactions) {

    }

    @Override
    public void deleteTransaction(int id) {

    }

    @Override
    public Transactions getTransactions(int id) {
        return null;
    }

    @Override
    public List<Transactions> showAllTransactions() {
        return List.of();
    }

    @Override
    public List<Transactions> getTransactionsByType(Type type) {

        String sql = "SELECT * FROM transactions WHERE type=?";

        List<Transactions> transactions = new ArrayList<>();

        try (Connection connection = DataBaseConection.databaseConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1,type.name());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                CategoryDao categoryDao = new CategoryDaoImpl();
                UserDao userDao = new UserDaoImpl();
                int id = rs.getInt("id");
                double amount = rs.getDouble("amount");
                LocalDate date = rs.getDate("date").toLocalDate();
                String descition = rs.getString("description");
                Type typeTransation = Type.valueOf(rs.getString("type"));
                int categoryId = rs.getInt("categoryid");
                int userId = rs.getInt("userid");

                Category category = categoryDao.getCategory(categoryId);
                Users user = userDao.getUser(userId);

                if (type == Type.INCOME) {
                    transactions.add(new Income(id, typeTransation, date, descition, amount, category, user));
                }

                else if(type == Type.EXPENSE){
                    transactions.add(new Expenses(id, typeTransation, date, descition, amount, category, user));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
return transactions;

    }

    @Override
    public double getTotalAmountByType(Type type) {
        return 0;
    }
}
