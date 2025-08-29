/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package XIRPL;

/**
 *
 * @author Asus
 */
public class Laptop {
    String merk;
    Processor proc;
    
    public Laptop() {
    }

    public Laptop(String me, Processor pr) {
        merk = me;
        proc = pr;
    }

    public void tampilData() {
        System.out.println("Merk Laptop : " + merk);
        proc.tampilData();
    }
}
