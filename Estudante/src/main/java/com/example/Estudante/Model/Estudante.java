package com.example.Estudante.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_aluno")
public class Estudante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(name = "Estudante_Nome")
    private String nome;
    @Column(name = "Estudante_Email")
    private String email;
    @Column(name = "Estudante_Idade")
    private Integer idade;

    public Estudante() {
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }
}
