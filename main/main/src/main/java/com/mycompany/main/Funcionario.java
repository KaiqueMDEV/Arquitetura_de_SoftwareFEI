/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author unifkmoreira
 */
public class Funcionario extends Pessoa {
    private Data admissao;
    private double salario;
    
    Funcionario(String nome, String cpf, Data nascimento, Data admissao, double salario){
        super(nome,cpf,nascimento);   
        this.salario = salario;
        this.admissao = admissao;
    }
    public double getSalario(){
        return this.salario;
    }
    public Data getAdmissao(){
        return this.admissao;
    }
    @Override
    public String toString(){
        return "Nome: " + this.getNome() + " CPF: " + this.salario + " Nascimento: " + this.getNascimento().toString() + "Admissão: " + this.admissao.toString();
    }
}
