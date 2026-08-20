package org.bootcamp.models;

import org.bootcamp.enums.Profile;

public class Users {
    private String nome;
    private String email;
    private String password;
    Profile profile;
    private int Id;

    public String getNome() {
        return nome;
    }

    public Users(int id, String nome, String email, String password, Profile profile) {
        this.Id=id;
        this.nome = nome;
        this.email = email;
        this.password = password;
        this.profile = profile;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {this.Id = id; }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    @Override
    public String toString() {
        return "Users{" +
                "nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", profile=" + profile +
                '}';
    }


}
