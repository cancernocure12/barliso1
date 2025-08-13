/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Airfare;

import java.util.Scanner;

public class Airfare {
    public static void main(String[] args) {
        
        
        Scanner inp = new Scanner(System.in);
        
        int distance;
        float totalc1;
        float totalc2;
        float discount1;
        float discount2;
        
        System.out.print("Distance(km): ");
        distance = inp.nextInt();
        
        System.out.print("Class: ");
        int clas = inp.nextInt();
        
        switch(clas){
            
            case 1:
                totalc1 = distance * 250;
                discount1 = (totalc1 * 0.1f) - distance;
                if(distance >= 1000){
                    System.out.println("Total fare: " +discount1);
                }else{
                    System.out.println("total fare: " +totalc1);
                }
            break;
            
            case 2:
                totalc2 = distance * 500;
                discount2 = (totalc2 * 0.1f) - distance;
                if(distance >= 1000){               
                    System.out.println("Total fare: " +discount2);
                }else{
                    System.out.println("Total fare: " +totalc2);
                }
            break;
        }
    }
}
