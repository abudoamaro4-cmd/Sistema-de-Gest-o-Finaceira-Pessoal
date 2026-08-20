package org.bootcamp.dao;

import org.bootcamp.models.Users;

import java.util.List;

public interface UserDao {
    void CreateUser(Users user);
    void UpdateUserr(Users userr);
    void DeleteUser(Users user);

    Users getUser(int id);
    List<Users> getUsers();
}
