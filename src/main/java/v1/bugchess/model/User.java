/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package v1.bugchess.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author caueh
 */
@Entity
@Table (name="usuario")
public class User implements Serializable{
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo",insertable = false,updatable = false)
    private Integer codigo;
    
    @Column(name = "name",nullable = false, length = 100)
    private String name;
    
    @Column(name = "username",nullable = false, length = 50)
    private String username;
    
    @Column(name = "password",nullable = false, length = 50)
    private String password;
    
    @Column(name = "birthdate",nullable = false)
    private LocalDate birthDate;
    
    @Column(name = "createdat",nullable = false)
    private LocalDate createdAt = LocalDate.now();
    
    @Column(name = "banned")
    private boolean banned = false;

    public User(Integer codigo, String name, String username, String password, LocalDate birthDate, LocalDate createdAt) {
        this.codigo = codigo;
        this.name = name;
        this.username = username;
        this.password = password;
        this.birthDate = birthDate;
        this.createdAt = createdAt;
    }

    public User() {
    } 

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isBanned() {
        return banned;
    }

    public void setBanned(boolean banned) {
        this.banned = banned;
    }
    
    
}
