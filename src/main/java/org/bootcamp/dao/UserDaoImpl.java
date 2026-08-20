package org.bootcamp.dao;

import org.bootcamp.db.DataBaseConection;
import org.bootcamp.enums.Profile;
import org.bootcamp.models.Users;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class UserDaoImpl implements UserDao {


    @Override
    public void CreateUser(Users user) {
        String sql ="INSERT INTO users(name,email,senha,profile) VALUES (?,?,?,?)";

        try(Connection cn= DataBaseConection.databaseConnection();
            PreparedStatement ps=cn.prepareStatement(sql)){

            ps.setString(1,user.getNome());
            ps.setString(2,user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4,user.getProfile().name());

            if(ps.executeUpdate()>0){
                System.out.println("user has been created");
            }
            else {
                System.out.println("user hasnt been created");

            }
        } catch (SQLException e) {
                throw new RuntimeException(e);
        }
    }

    @Override
    public void UpdateUserr(Users userr) {

    }

    @Override
    public void DeleteUser(Users user) {

    }

    @Override
    public Users getUser(int id) {
        String sql ="SELECT * FROM users WHERE  id = ?";
        try(Connection cn = DataBaseConection.databaseConnection();
        PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                String nome= rs.getString("nome");
                String email= rs.getString("email");
                String passw= rs.getString("senha");
                Profile pf= Profile.valueOf(rs.getString("profile"));

                return new Users(id,nome,email,passw,pf);

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public List<Users> getUsers() {
        return List.of();
    }
}
