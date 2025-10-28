/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dataaprimoradateste;

import java.util.Scanner;


public class Main {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            
            int a,b,c;
            String d;
            System.out.println("Digite o dia: ");
            a = input.nextInt();
            System.out.println("Digite o mês: ");
            b = input.nextInt();
            System.out.println("Digite o ano: ");
            c = input.nextInt();
            System.out.println("Digite o mês por extenso: ");
            d = input.nextLine();
            d = input.nextLine();
            DataAprimorada data1 = new DataAprimorada(a,b,c);
            DataAprimorada data2 = new DataAprimorada(d,a,c);
            DataAprimorada data3 = new DataAprimorada(a,b);
            
            System.out.printf("%d/%d/%d\n", data1.getDia(),data1.getMes(),data1.getAno());
            System.out.printf("%d/%d/%d\n", data2.getDia(),data2.getMes(),data2.getAno());
            System.out.printf("%d, %d\n", data3.getDia(),data3.getAno());

            
            
        }
    
}
