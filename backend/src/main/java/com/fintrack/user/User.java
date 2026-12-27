package com.fintrack.user;


import com.fintrack.shared.entity.BaseEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User extends BaseEntity {

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 100)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;


    protected User(){
    }

    public User(String name, String email, String passwordHash, Role role){
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public  String getPasswordHash(){
        return passwordHash;
    }

    public Role getRole(){
        return role;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setPasswordHash(String passwordHash){
        this.passwordHash = passwordHash;
    }
}
