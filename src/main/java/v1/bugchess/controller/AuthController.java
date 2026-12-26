/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package v1.bugchess.controller;

import jakarta.servlet.http.HttpSession;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import v1.bugchess.model.User;
import v1.bugchess.service.UserDAO;

/**
 *
 * @author caueh
 */
@RestController
@RequestMapping("/auth")
@CrossOrigin(origins="*")
public class AuthController {
    private final UserDAO dao;
    public AuthController(UserDAO dao) {
        this.dao = dao;
    }
    
    @Autowired
    private HttpSession sessao;
    
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User usuario){
        String msg;
        Optional<User> user;
        try{
           user = this.dao.findByUser(usuario.getUsername(), usuario.getPassword());
           
           if(user.isEmpty()){
               msg = "Login ou senha incorretos";
               return ResponseEntity.badRequest().body(msg);
           }
           
           usuario = user.get();
           
           sessao.setAttribute("usuario", usuario);
           
           msg="Usuário: "+usuario.getUsername()+" logado.";
           return ResponseEntity.ok(msg);
        }
        catch(Exception ex){
            ex.printStackTrace();
            return ResponseEntity.internalServerError().body("Erro interno no servidor");
        }
    }
    
    @PostMapping("/registration")
    public ResponseEntity<String> registration(@RequestBody User usuario){
        String msg;
        try{
           this.dao.save(usuario);           
           msg="Usuário: "+usuario.getUsername()+" cadastrado.";
           return ResponseEntity.ok(msg);
        }
        catch(Exception ex){
            ex.printStackTrace();
            return ResponseEntity.internalServerError().body("Erro interno no servidor: " + ex.getMessage());
        }
    }
}
