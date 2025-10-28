/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author unifkmoreira
 */
public class Gerente extends Funcionario {
    private int departamento;
    private Data promocaoGerente; 
    
    public Gerente(String nome, String cpf, Data nascimento, Data admissao, double salario, int departamento, Data promocao){
        super(nome,cpf,nascimento,admissao,salario);
        this.departamento = departamento;
        this.promocaoGerente = promocao;
    }
    public int getDepartamento(){
        return this.departamento;
    }
    public Data getPromocao(){
        return this.promocaoGerente;
    }
    public String toString(){
        return "Nome: " + this.getNome() + " CPF: " + this.getCPF() + " Nascimento: " + this.getNascimento().toString() + " Admissao: " 
                + this.getAdmissao().toString() + " Salário: " + this.getSalario() + " Departamento: " + this.departamento + " Promocão para Gerente: " 
                + this.promocaoGerente.toString();
    }    
}
