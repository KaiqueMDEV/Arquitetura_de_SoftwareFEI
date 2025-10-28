/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

import java.util.ArrayList;

/**
 *
 * @author unifkmoreira
 */
public class main {
    public static void main(String args[]){
        ArrayList<Funcionario> Funcionarios = new ArrayList<Funcionario>();
        ArrayList<Gerente> Gerentes = new ArrayList<Gerente>();
        
        Funcionarios.add(new Funcionario("Caio","111.111.111-11",new Data(10,10,2001),new Data(8,3,2025), 1500.50));
        Funcionarios.add(new Funcionario("Pedro","333.333.333-33",new Data(2,5,1993),new Data(1,5,2021), 3000));
        Funcionarios.add(new Funcionario("Melissa","222.222.222-22",new Data(2,2,1992),new Data(22,12,2022), 2222.22));
        
        Gerentes.add(new Gerente("Marcos","339.177.258-91",new Data(1,10,1987),new Data(2,7,2001),5000,1,new Data(3,8,2017)));
        Gerentes.add(new Gerente("Maria","321.157.222-17",new Data(2,13,1983),new Data(5,8,2002),5000,1,new Data(4,7,2018)));
       
        System.out.println("Nome do funcionário 1: ");
        System.out.println(Funcionarios.get(0).getNome());
        System.out.println("\nCPF do funcionário 1: ");
        System.out.println(Funcionarios.get(0).getCPF());
        System.out.println("\nNascimento do funcionário 1: ");
        System.out.println(Funcionarios.get(0).getNascimento().toString());
        System.out.println("\nData de Admissão do funcionário 1: ");
        System.out.println(Funcionarios.get(0).getAdmissao().toString());
        System.out.println("\nSalário do funcionário 1: ");
        System.out.println(Funcionarios.get(0).getSalario());
        System.out.println("\n---------- Funcionário 2: -----------");
        System.out.println(Funcionarios.get(1).toString());
        System.out.println("\n------------ Gerente 1: --------------\n");
        System.out.println(Gerentes.get(0));
        System.out.println("\n------------ Gerente 2: --------------\n");
        System.out.println(Gerentes.get(1));
        
        
    }
}
