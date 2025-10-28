/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author unifkmoreira
 */
public class Pessoa {
    private String nome;
    private String cpf;
    private Data nascimento;
    
    public Pessoa(String nome, String cpf, Data nascimento){
        this.nome = nome;
        this.cpf = cpf;
        this.nascimento = nascimento;
        
    }
    public String getNome(){
        return this.nome;
    }
    public String getCPF(){
        return this.cpf;
    }
    public Data getNascimento(){
        return this.nascimento;
    }
    public String toString(){
        return "Nome: " + this.nome + " CPF: " + this.cpf + " Nascimento: " + this.nascimento.toString();
    }
}
