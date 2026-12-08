/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectGame;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

/**
 *
 * @author YUSUF SYIFA
 */
public class Peluru {
    int x;
    int y;
    final int panjang = 12;
    final int lebar = 5;
    int kecepatan = 10;
    int kecepatanY;
    Color warna;
    
    public Peluru peluruPemain(int Xawal, int Yawal) {  //membuat objek peluru pemain
    return new Peluru(Xawal, Yawal, -10, Color.GREEN); // peluru pemain ke atas
}
    public static Peluru peluruMusuh(int Xawal, int Yawal){    //membuat objek peluru musuh
    return new Peluru(Xawal, Yawal, 6,Color.RED);               //peluru musuh bergerak kebawah
}
    public Peluru(int Xawal, int Yawal, int kecepatanY, Color warna) {
        this.x = Xawal - (lebar / 2);
        this.y = Yawal;
        this.kecepatanY = kecepatanY;       //membuat peluru dalam ke dalam frame
        this.warna = warna;
    }
    
    //menggerakkan peluru lurus ke atas
    public void update(){
        y += kecepatanY;
    }
    
    //menggambar bentuk peluru
    public void draw (Graphics2D g2d){
        g2d.setColor(warna);
        g2d.fillRect(x, y, lebar, panjang);
    }
    
    //mendeteksi tabrakan
    public Rectangle getBounds() {
        return new Rectangle (x, y, lebar, panjang);
    }
}
