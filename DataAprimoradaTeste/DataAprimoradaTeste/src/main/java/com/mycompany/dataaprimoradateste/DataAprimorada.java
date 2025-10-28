package com.mycompany.dataaprimoradateste;


public class DataAprimorada {
    private int dia;
    private int mes;
    private int ano;
    
    public DataAprimorada(int a, int b, int c){
        dia = a;
        mes = b;
        ano = c;
    }
    
    public DataAprimorada(String a, int b, int c){
        if(a.equals("Janeiro")){
            mes = 1;
        }else if(a.equals("Fevereiro")){
            mes =2;
        }else if(a.equals("Março")){
            mes =3;
        }else if(a.equals("Abril")){
            mes =4;
        }else if(a.equals("Maio")){
            mes =5;
        }else if(a.equals("Junho")){
            mes =6;
        }else if(a.equals("Julho")){
            mes =7;
        }else if(a.equals("Agosto")){
            mes =8;
        }else if(a.equals("Setembro")){
            mes =9;
        }else if(a.equals("Outubro")){
            mes =10;
        }else if(a.equals("Novembro")){
            mes =11;
        }else if(a.equals("Dezembro")){
            mes =12;
        }else{
            mes =0;
        }
        dia = b;
        ano = c;
    }
    public DataAprimorada(int dias, int yyyy){
        dia = dias;
        if(dias < 31){
            mes = 1;
        }else if(dias > 31 && dias < 59){
            mes = 2;                 
        }else if(dias > 59 && dias < 89){
            mes = 3;                 
        }else if(dias > 89 && dias < 120){
            mes = 4;                 
        }else if(dias > 120 && dias < 151){
            mes = 5;                 
        }else if(dias > 151 && dias < 181){
            mes = 6;                 
        }else if(dias > 181 && dias < 212){
            mes = 7;                 
        }else if(dias > 212 && dias < 243){
            mes = 8;                 
        }else if(dias > 243 && dias < 273){
            mes = 9;                 
        }else if(dias > 273 && dias < 304){
            mes = 10;                 
        }else if(dias > 304 && dias < 334){
            mes = 11;                 
        }else if(dias > 334 && dias < 365){
            mes = 12;                 
        }
        ano = yyyy;
        
    }
    
    public int getDia(){
        return this.dia;      
    }
    public int getMes(){
        return this.mes;      
    }
    public int getAno(){
        return this.ano;      
    }
    
}
