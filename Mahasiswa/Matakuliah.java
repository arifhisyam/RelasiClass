/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package XIRPL;

/**
 *
 * @author Asus
 */
public class Matakuliah {
    public String namaMk;
    public int sks;
    
    public Matakuliah() {
        
    }
    
    public Matakuliah(String na, int sk) {
        namaMk = na;
        sks = sk;
    }
    
    public void tampilData(){
        System.out.println("Nama matkul : " + namaMk);
        System.out.println("Sks : " + sks);
    }
}
