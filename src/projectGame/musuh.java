/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectGame;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;

public class musuh {
    int x;
    int y;
    int kecepatan;  
    final int lebar = 40;
    final int tinggi = 40;      //ukuran musuh
    int jedaTembak;
    int hitungTembak = 0;
    private BufferedImage invader;
    public musuh(int x, int y, int kecepatan, int jedaTembak){
        this.x = x;
        this.y = y;                             //menerima kecepatan musuh yang berbeda
        this.kecepatan = kecepatan;
        this.jedaTembak = jedaTembak;
        
         URL url = musuh.class.getResource("/gameAsset/invader.png");   //mengambil file invader.png
    if (url == null){
     throw new IllegalStateException("Gambar invader tidak ditemukan");
}
    try{
        invader = ImageIO.read(url);         //membaca file gambar invader
        if (invader == null){
            throw new IllegalStateException("file bukan gambar yang valid");  //memastikan file gambar valid
    }
    }catch (IOException e){
            throw new IllegalStateException("Gagal membaca file", e);
            }
    } 
    public boolean siapMenembak(){
        hitungTembak++;
        
        if (hitungTembak >= jedaTembak){     //menentukan jeda tembak musuh
            hitungTembak = 0;
            return true;
        }
        return false;
    }
    public Peluru tembak(){
        return Peluru.peluruMusuh( x + lebar / 2, y + tinggi);
    }
    public void update(int LebarLayar){
        x += kecepatan;
        
        if (x <= 0) {
            x = 0;
            kecepatan = Math.abs(kecepatan);        //gerak musuh horizontal
        }else if (x + lebar >= LebarLayar){
            x = LebarLayar - lebar;
            kecepatan = -Math.abs(kecepatan);
        }
    }
    
    public void draw(Graphics2D g2d){
       g2d.drawImage(invader, x, y, lebar, tinggi, null);
    }  
    
    public Rectangle getBounds(){
        return new Rectangle(x, y, lebar, tinggi);
    }
    
    
}  

