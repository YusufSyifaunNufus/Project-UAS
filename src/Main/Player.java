package Main;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.Rectangle;


public class Player {
    int x;
    int y;
    final int lebar = 48;
    final int panjang = 48;
    int hp;
    final int maxHp = 5;
    
    //menggerakkan pesawat mengikuti mouse tanpa keluar dari batas layar
    public Player(int Xawal, int Yawal) {
        this.x = Xawal;
        this.y = Yawal;
        this.hp = maxHp;
    }
    
    public void updatePosition(int mouseX, int mouseY, int lebarlayar, int panjanglayar) {
        //menempatkan pesawat agar berada di tengah dengan membagi lebar dan tinggi kotak dengan angka 2
        int targetX = mouseX - (lebar / 2);
        int targetY = mouseY - (panjang - 12);
        
        /*
        ==== BAGIAN INI MENGATUR BATAS MOUSE ====
        */
        
        //batas horizontal atau lebar
        if (targetX < 0) {
            targetX = 0;
        } else if(targetX + lebar > lebarlayar) {
            targetX = lebarlayar - lebar;
        }
        
        //batas vertikal atau panjang
        int minY = 80;
        if (targetY < minY) {
            targetY = minY; //membuat pesawat tidak bisa terlalu ke atas
        } else if (targetY + panjang > panjanglayar - 10) {
            targetY = panjanglayar - panjang - 10;
        }

        this.x = targetX;
        this.y = targetY;
    }

    // Menggambar objek pesawat ke layar                              //          /\          
    public void draw(Graphics2D g2d) {                                //         /  \
        // menggambar pesawat                                         //        /    \
        Polygon badanpesawat = new Polygon();                         //       /      \       
        badanpesawat.addPoint(x + lebar / 2, y);     //moncong pesawat        /        \
        badanpesawat.addPoint(x + lebar, y + panjang); //sayap kanan         /          \
        badanpesawat.addPoint(x + lebar / 2, y + panjang - 12); //lekukan   /     /\     \   
        badanpesawat.addPoint(x, y + panjang);   //sayap kiri              /_____/  \_____\   

        
        g2d.setColor(Color.BLUE); // Sementara kotak biru
        g2d.fillPolygon(badanpesawat);
        g2d.fillOval(x + (lebar / 2) - 5, y + 16, 10, 14);
    }   
    public Rectangle getBounds() {
            return new Rectangle(x + 4, y + 4, lebar - 8, panjang - 8);
    }
        
    public void takedamage(int damage) {
        hp -= damage;
        if (hp < 0) {
            hp = 0;
        }
    }   
        
    public void reset(int Xawal, int Yawal) {
        this.x = Xawal;
        this.y = Yawal;
        this.hp = maxHp;
    }
    
    public Peluru Tembak () {
        return new Peluru (x + (lebar / 2), y);
    }
}
