package Main;
import java.awt.Color;  
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

import javax.swing.JPanel;

public class GamePanel extends JPanel implements Runnable, MouseMotionListener{//digunakan untuk mengatur tampilan dalam jendela
   //PENGATURAN SCREEN
    final int pixel = 16;
    final int skala = 3;
            
    final int kotak = pixel * skala; 
    final int MaksKolom = 18;
    final int MaksBaris = 14;
    final int LebarLayar = kotak * MaksKolom;
    final int PanjangLayar = kotak * MaksBaris;
    
    int FPS = 60;
    
    //menenrukan titik awal pesawat muncul
    int mouseX = LebarLayar / 2;
    int mouseY = PanjangLayar / 2;
    
    // membuat objek pesawat sesuai program yang ada di player
    Player pesawat = new Player(mouseX, mouseY);
    java.util.ArrayList<Peluru>daftarpeluru = new java.util.ArrayList<>();
    int jedatembak = 0;
    
    Thread gamethread;
    
    public GamePanel() {
         
        this.setPreferredSize(new Dimension(LebarLayar, PanjangLayar));
        this.setBackground(Color.white);
        this.setDoubleBuffered(true);
        
        this.addMouseMotionListener(this);
       
    }
    public void mulaigame() {
        gamethread = new Thread(this);
        gamethread.start();  //start() dipanggil untuk menjalankan method run()
    }
    
    
    @Override
    public void run() {
        double intervalgambar = 1000000000.0 / FPS;
        double delta = 0;
        long waktuterakhir = System.nanoTime();
        long waktusekarang;
        
        while(gamethread != null) {
            waktusekarang = System.nanoTime();
            delta += (waktusekarang - waktuterakhir) / intervalgambar;
            waktuterakhir = waktusekarang;
            
            if (delta >= 1) {
                update();  //mengirim koordinat mouse terbaru
                repaint(); //menghapus dan menggambar ulang pesawat
                delta--;
            }
        }
    }
    
    public void update() {   //memperbarui logika dibalik layar
        pesawat.updatePosition(mouseX, mouseY, LebarLayar, PanjangLayar);
        
        //memunculkan peluru setiap 15 frame
        jedatembak++;
        if (jedatembak >= 15) {
            daftarpeluru.add(pesawat.Tembak());
            jedatembak =0;
        }
        //gerakkan peluru dan hapus ketika keluar layar
        for (int i = 0; i < daftarpeluru.size(); i++) {
            Peluru p = daftarpeluru.get(i);
            p.update();
            if (p.y < 0) {
                daftarpeluru.remove(i );
                i--;
            }
        }
    }
    
    @Override     //menggambar ke layar
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);  //menghapus pesawat dari posisi sebelumnya
        Graphics2D g2d = (Graphics2D) g;  //mengubah Graphics menjadi Graphics2D yang kemampuannya lebih halus
        for (int i = 0; i < daftarpeluru.size(); i++) {
            daftarpeluru.get(i).draw(g2d);
        }
        // Panggil method draw milik Player
        pesawat.draw(g2d);
        
        g2d.dispose(); //menghapus bekas setelah menggambar satu frame
    }
    
    
    
    @Override
    public void mouseDragged(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
       mouseX = e.getX();
       mouseY = e.getY();
    }

}
