/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.calculadora;

import view.Janela;
import model.Math;
import controller.MathController;
/**
 *
 * @author unifkmoreira
 */
public class Main {
    public static void main(String args[]){
        Math model = new Math();
        
        Janela view = new Janela();
        
        MathController controller = new MathController(model, view);
              
        
        view.setVisible(true);
        
        
        
    }
    
}
