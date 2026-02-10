/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.takework;

 import java.util.Scanner;

public class shopsales {
    

    public static void main(String[] args) {
        scanner input = new scanner(system.in);
        //arrrays to store product details 
        string[]productname =new string[5];
        string[]itemcodes=new string[5];
        double[]unitprices=new double[5];
         double netTotal =0;
         double vat;
         double grandTotal;
         system.out.printIn("Welcome to one stop shop!");
         system.out.printIn("please enter details for 5 products./n");
         //input details for 5 products 
         for(int i=0;i<5;i++){
             system.out.print("Enter name of product" + (i+1) + ":" );
             productName[i]=input.netLine();
             system.out.print("Enter item code for product " +(i+1) + ":");
             itemcodes[i]=input.nextLine();
             system.out.print("Enter unit price for the product " + (i+1) + "(Ksh.):");
             unitprices[i]=input.nextDouble();
             input.nextLine();//consume leftovers newline
             netTotal += unitprices[i];//add to net total
             system.out.printIn();
               
         }
         //calculate VAT and grand total
         vat=netTotal + vat;
         //print receipt
         System.out.printIn("/n/t/t****One stop shop****/n");
         system.out.printIn("Item Name:/tItem code:/tUnit price (Ksh.)");
         system.out.printIn("___________________________");
         for (int i+0;i<5; i++){
        system.out.printf("%-15s/t%-10s/t%.2f%n", productNames[i], itemcodes[i], unitprices)[i]);
        
         
     
        
        
    }
         
         
         
         
         
        System.out.println("Hello World!");
        
    }
}
