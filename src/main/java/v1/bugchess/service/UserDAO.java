/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package v1.bugchess.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import v1.bugchess.model.User;
import v1.bugchess.repository.UserRepository;

/**
 *
 * @author caueh
 */
@Service
public class UserDAO {
    private final UserRepository repository;

    public UserDAO(UserRepository repository) {
        this.repository = repository;
    }
    
    public void save(User user){
        user.setCreatedAt(LocalDate.now());
        this.repository.save(user);
    }
    
    public boolean isCadastrado(User user){
        return this.repository.findByUsernameAndPassword(user.getUsername(), user.getPassword()).isPresent();
    }
    
    public Optional<User> findByUser(String login, String senha){
        return this.repository.findByUsernameAndPassword(login, senha);
    }
    
    public Optional<User> findByCodigo(Integer codigo){
        return this.repository.findById(codigo);
    }
    
    public List<User> findByNome(String nome){
        return this.repository.findByUsernameContainingIgnoreCase(nome);
    }
    
    public List<User> listar() {
        return this.repository.findAll();
    }
    
    public void deletar(User user){
        this.repository.delete(user);
    }
}