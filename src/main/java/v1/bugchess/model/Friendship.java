/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package v1.bugchess.model;

import jakarta.persistence.*;
import java.io.Serializable;

/**
 *
 * @author caueh
 */
@Entity
@Table(name = "mensagem")
public class Friendship implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo", insertable = false, updatable = false)
    private Integer codigo;
    
    @ManyToOne
    @JoinColumn(name = "amigo1", nullable = false)
    private User amigo1;
    @ManyToOne
    @JoinColumn(name = "amigo2", nullable = true)
    private User amigo2;

    public Friendship(Integer codigo, User amigo1, User amigo2) {
        this.codigo = codigo;
        this.amigo1 = amigo1;
        this.amigo2 = amigo2;
    }

    public Friendship() {
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public User getAmigo1() {
        return amigo1;
    }

    public void setAmigo1(User amigo1) {
        this.amigo1 = amigo1;
    }

    public User getAmigo2() {
        return amigo2;
    }

    public void setAmigo2(User amigo2) {
        this.amigo2 = amigo2;
    }
    
    
}