/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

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
    
    public Peluru(int Xawal, int Yawal) {
        this.x = Xawal - (lebar / 2);
        this.y = Yawal;
    }
    
    //menggerakkan peluru lurus ke atas
    public void update(){
        y -= kecepatan;
    }
    
    //menggambar bentuk peluru
    public void draw (Graphics2D g2d){
        g2d.setColor(Color.red);
        g2d.fillRect(x, y, lebar, panjang);
    }
    
    //mendeteksi tabrakan
    public Rectangle getBounds() {
        return new Rectangle (x, y, lebar, panjang);
    }
}
