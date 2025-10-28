/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import model.Math;
import view.Janela;

public class MathController {
    private final Math model;
    private final Janela view;
    double n0;
    double n1;
    double n2;
    String resposta;
    char operator = '+';
        
    
    public MathController(Math model, Janela view){
        this.model = model;
        this.view = view;

/* ################################### BOTÕES ##############################################*/

        view.getBotao0().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            view.getVisor().setText(view.getVisor().getText() + "0");
        }
    });
                view.getBotao1().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            view.getVisor().setText(view.getVisor().getText() + "1");
        }
    });
                view.getBotao2().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            view.getVisor().setText(view.getVisor().getText() + "2");
        }
    });
                view.getBotao3().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            view.getVisor().setText(view.getVisor().getText() + "3");
        }
    });
                view.getBotao4().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            view.getVisor().setText(view.getVisor().getText() + "4");
        }
    });
                view.getBotao5().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            view.getVisor().setText(view.getVisor().getText() + "5");
        }
    });
                view.getBotao6().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            view.getVisor().setText(view.getVisor().getText() + "6");
        }
    });
                view.getBotao7().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            view.getVisor().setText(view.getVisor().getText() + "7");
        }
    });
                view.getBotao8().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            view.getVisor().setText(view.getVisor().getText() + "8");
        }
    });
                view.getBotao9().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            view.getVisor().setText(view.getVisor().getText() + "9");
        }
    });
                view.getBotaoCLR().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            n1 = 0;
            n2 = 0;
            view.getVisor().setText("");
        }
    });
                
/* ############################## OPERADORES ############################  */

        view.getBotaoSoma().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            //código executado ao botão soma ser pressionado
            if(view.getVisor().getText().isEmpty() == false){
                n1 = Double.parseDouble(view.getVisor().getText());
                operator = '+';
                view.getVisor().setText("");
            }
        }
    });
        view.getBotaoSub().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            //código executado ao botão soma ser pressionado
            if(view.getVisor().getText().isEmpty() == false){
                n1 = Double.parseDouble(view.getVisor().getText());
                operator = '-';
                view.getVisor().setText("");
            }
        }
    });
        view.getBotaoMult().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            //código executado ao botão soma ser pressionado
            if(view.getVisor().getText().isEmpty() == false){
                n1 = Double.parseDouble(view.getVisor().getText());
                operator = '*';
                view.getVisor().setText("");
            }
        }
    });
        view.getBotaoDiv().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            //código executado ao botão soma ser pressionado
            if(view.getVisor().getText().isEmpty() == false){
                n1 = Double.parseDouble(view.getVisor().getText());
                operator = '/';
                view.getVisor().setText("");
            }
        }
    });
          
        
/* ############################# RESPOSTA ################################## */

        view.getBotaoEqual().addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            if(view.getVisor().getText().isEmpty() == false){              
                n2 = Double.parseDouble(view.getVisor().getText());
                
                switch (operator) {
                    case '+':
                        resposta = String.valueOf(model.soma(n1, n2));
                        view.getVisor().setText(resposta);
                        break;
                    case '-':
                        resposta = String.valueOf(model.sub(n1,n2));
                        view.getVisor().setText(resposta);
                        break;
                    case '*':
                        resposta = String.valueOf(model.mult(n1,n2));
                        view.getVisor().setText(resposta);
                        break;
                    case '/':
                        resposta = String.valueOf(model.div(n1,n2));
                        view.getVisor().setText(resposta);
                        break;
                    default:
                        break;
                }
            }else{
                System.out.println("visor vázio");
            }
        }
    });
        
    }
    
}
