/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package XIRPL;

/**
 *
 * @author Asus
 */
public class Main {
    public static void main(String[] args) {
       
        Processor p = new Processor("Intel Core i7", 8, 2.8);

     
        Laptop l = new Laptop("Toshiba", p);
        l.tampilData();

        System.out.println();

      
        Laptop l1 = new Laptop("HP", new Processor("AMD Turion", 2.2, 1.6));
        l1.tampilData();
    }
}
    