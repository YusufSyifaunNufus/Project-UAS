package projectGame;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;

public class Player {
    int x;
    int y;
    final int lebar = 48;
    final int panjang = 48;
    int hp;
    final int maxHp = 5;
    private BufferedImage shooter;
    
    //menggerakkan pesawat mengikuti mouse tanpa keluar dari batas layar
    public Player(int Xawal, int Yawal) {
        x = Xawal;
        y = Yawal;
        hp = maxHp;
        
         URL url =Player.class.getResource("/gameAsset/shooter.png");  //mengambil file shooter.png
    if (url == null){
    throw new IllegalStateException("Asset Player tidak ditemukan");  
    }
    try{
        shooter = ImageIO.read(url);            //membaca file gambar shooter
        if (shooter == null){
            throw new IllegalStateException("file bukan gambar yang valid");
    }
    }catch (IOException e){
            throw new IllegalStateException("Gagal membaca file", e);
    }
    }
    
    public void gerakHorizontal(int dx, int lebarlayar){
        x += dx;
        if (x < 0){
            x = 0;
        }else if (x + lebar > lebarlayar){
            x = lebarlayar - lebar;
        }
    }

    // Menggambar objek pesawat ke layar                                      
    public void draw(Graphics2D g2d) {                                
        // mengambil file shooter.png
        g2d.drawImage(shooter, x, y, lebar, panjang, null);
    }
    public Rectangle getBounds() {
        return new Rectangle(x, y, lebar, panjang);
    }
   
    public void takedamage(int damage) {
        hp -= damage;
        if (hp < 0) {
            hp = 0;
        }
    }   
        
    public void reset(int Xawal, int Yawal) {
        x = Xawal;
        y = Yawal;
        hp = maxHp;
    }
    
    public Peluru peluru () {
        return new Peluru(x + lebar / 2, y, -10, Color.GREEN);
    }
}