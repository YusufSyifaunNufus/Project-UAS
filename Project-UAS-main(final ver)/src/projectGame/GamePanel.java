package projectGame;
import java.awt.Color;  
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import java.util.Random;

import javax.swing.JPanel;

public class GamePanel extends JPanel implements Runnable{//digunakan untuk mengatur tampilan dalam jendela
   //PENGATURAN SCREEN
    final int pixel = 16;
    final int skala = 3;
    Perisai perisai;
            
    final int kotak = pixel * skala; 
    final int MaksKolom = 18;
    final int MaksBaris = 14;
    final int LebarLayar = kotak * MaksKolom;
    final int PanjangLayar = kotak * MaksBaris;
    
    int FPS = 60;
    
    boolean gerakKiri;
    boolean gerakKanan;
    boolean tembak;
    boolean gameOver;
    
    int musuhSebelum = 0 ;
    int musuhSekarang = 1;
    
    int score = 0;
    int highscore = 0;
    String namaplayer;
    
    //menentukan titik awal pesawat muncul
    //player memiliki tinggi 48 piksel dengan ukuran layar 672 piksel
    int mouseX = LebarLayar / 2 ; //player muncul di tengah
    int mouseY = PanjangLayar - 48 - 10; //menempatkan player tepat dibawah
    
    // membuat objek pesawat sesuai program yang ada di player
    Player pesawat = new Player(mouseX, mouseY);
    java.util.ArrayList<Peluru>daftarpeluru = new java.util.ArrayList<>();
    int jedatembak = 0;
    
    // menambahkan musuh kedalam gamePanel
    java.util.ArrayList<musuh> daftarMusuh = new java.util.ArrayList<>();
    int jedaMusuh = 0;
    Random random = new Random();  
    Thread gamethread;
    
    //menambahkan peluru musuh kedalam gamePanel
    java.util.ArrayList<Peluru> peluruMusuh = new java.util.ArrayList<>(); 
    
    public GamePanel(String namaplayer) {
         this.namaplayer = namaplayer;
         highscore =bacahighscore();
         
         InputMap input = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
         ActionMap actions = getActionMap();
         
        // mengeluarkan peluru dengan input panah "ATAS"
        input.put(KeyStroke.getKeyStroke("pressed UP"), "tembakMulai");
        input.put(KeyStroke.getKeyStroke("released UP"), "tembakSelesai");
        
        actions.put("tembakMulai", new AbstractAction(){
        @Override public void  actionPerformed(ActionEvent e){ tembak = true;}
    });
        actions.put("tembakSelesai", new AbstractAction(){
            @Override public void actionPerformed(ActionEvent e){tembak = false;}
    });
        
        //gerak player horizontal(kiri - kanan)
        input.put(KeyStroke.getKeyStroke("pressed LEFT"), "kiriMulai");
        input.put(KeyStroke.getKeyStroke("released LEFT"), "kiriSelesai");
        input.put(KeyStroke.getKeyStroke("pressed RIGHT"), "kananMulai");
        input.put(KeyStroke.getKeyStroke("released RIGHT"), "kananSelesai");
        
    actions.put("kiriMulai", new AbstractAction(){ 
        @Override public void actionPerformed(ActionEvent e){ gerakKiri = true;}
    });
    actions.put("kiriSelesai", new AbstractAction(){
        @Override public void actionPerformed(ActionEvent e) { gerakKiri = false;}
    });
    actions.put("kananMulai", new AbstractAction(){
        @Override public void actionPerformed(ActionEvent e) {gerakKanan = true;}
    });
    actions.put("kananSelesai", new AbstractAction(){
        @Override public void actionPerformed(ActionEvent e){gerakKanan = false;}
    });
        
        this.setPreferredSize(new Dimension(LebarLayar, PanjangLayar));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        
        
    perisai = new Perisai();      //menambah perisai dalam frame
    
    //perisai muncul saat tombol panah DOWN ditekan
    input.put(KeyStroke.getKeyStroke("pressed SPACE"), "perisaiAktif");
    input.put(KeyStroke.getKeyStroke("released SPACE"), "perisaiNonaktif" );
    
    actions.put("perisaiAktif", new AbstractAction(){
        @Override public void actionPerformed(ActionEvent e){perisai.setAktif(true);}
    });
                                                                                     //memanggil method setAktif dalam class perisai
    actions.put("perisaiNonaktif", new AbstractAction(){
        @Override public void actionPerformed(ActionEvent e){perisai.setAktif(false);
            }
    });
    actions.put("perisaiAktif", new AbstractAction(){
        @Override public void actionPerformed(ActionEvent e){
            if(gameOver){
                pesawat.reset(mouseX, mouseY);
                daftarMusuh.clear();
                peluruMusuh.clear();
                daftarpeluru.clear();
                musuhSebelum = 0;
                musuhSekarang = 1;
                score = 0;
                gameOver = false;
            }else{
                perisai.setAktif(true);
            }
        }
    });
    }
    public void mulaigame() {
        gamethread = new Thread(this); 
        gamethread.start();  //start() dipanggil untuk menjalankan method run()
    }
    
    
    @Override
    public void run() {
        //mengatur kecepatan pembaruan per frame/fps
        double intervalgambar = 1000000000 / FPS; // frame digambar setiap 0,01666 detik 
        double delta = 0;
        long waktuterakhir = System.nanoTime();
        long waktusekarang;
        
        //menjalankan siklus game menggunakan gamethread selama game aktif
        while(gamethread != null) {
            waktusekarang = System.nanoTime();       //mengambil waktu saat ini dalam nanodetik
            delta += (waktusekarang - waktuterakhir) / intervalgambar; // menghitung jumlah frame yang harus diperbarui
            waktuterakhir = waktusekarang;
            
            if (delta >= 1) {
                update();  //mengirim koordinat terbaru
                repaint(); //menghapus dan menggambar ulang pesawat
                delta--;
            }
        }
    }
    
    public void update() {   //memperbarui logika dibalik layar
        if (gameOver){
            return;
        }
        //memperbarui posisi player tiap frame (bergerak 7 piksel tiap frame)
        if (gerakKiri){
                    pesawat.gerakHorizontal(-7, LebarLayar);
                }
        if (gerakKanan){
                    pesawat.gerakHorizontal(7, LebarLayar);
                }
       
        
        //memunculkan peluru dengan input panah atas per 7 frame jika ditahan
       if (tembak && !perisai.aktif){    //peluru pemain hanya bisa ditembakkan jika perisai tidak aktif
           jedatembak++;
           
           if (jedatembak >= 15){
               daftarpeluru.add(pesawat.peluru());
               jedatembak = 0;
           }
       }else{
           jedatembak = 0;
       }
       
       for (int i = 0; i < daftarpeluru.size(); i++){
           Peluru p = daftarpeluru.get(i);             //peluru muncul diatas pemain
           p.update();
           
           if(p.y + p.panjang < 0) {
               daftarpeluru.remove(i);   //menghapus peluru saat mencapai batas frame
               i--;
           }
       }
       
       //membuat dan memperbarui gerak musuh tiap frame
       jedaMusuh++;
       if (jedaMusuh >= 10){
       
       if (daftarMusuh.isEmpty()){
           int jumlahGelombang = musuhSekarang;
           
       for (int i = 0; i < jumlahGelombang; i++){
            int x = random.nextInt(LebarLayar - 40 + 1);             // musuh muncul di posisi horizontal acak
            int y = random.nextInt(290) + 10;                       // posisi musuh di daerah atas
            int kecepatanAcak = random.nextInt(8) + 1;
            int tembakAcak = random.nextInt(80) + 15;                       //menentukan jeda tembak musuh secara acak
            daftarMusuh.add(new musuh(x, y, kecepatanAcak, tembakAcak));    //tiap musuh memiliki kecepatan yang berbeda(bisa juga sama) 
            }  
            int berikutnya = musuhSebelum + musuhSekarang;
            musuhSebelum = musuhSekarang;                                       //jumlah musuh bertambah tiap gelombang
            musuhSekarang = berikutnya;
       
       }
     
       jedaMusuh = 0;
       }
       for (int i = 0; i < daftarMusuh.size() ; i++){
           musuh Musuh = daftarMusuh.get(i);                //memunculkan musuh dari atas
           Musuh.update(LebarLayar);                 //memperbarui posisi musuh tiap frame
           if (Musuh.siapMenembak()){              
               peluruMusuh.add(Musuh.tembak());    //menambahkan peluru musuh kedalam frame
           }
       }
      
       for(int i = 0; i < peluruMusuh.size(); i++){
           Peluru p = peluruMusuh.get(i);
           p.update();
           
           if (p.y > PanjangLayar){
               peluruMusuh.remove(i);   //peluru dihapus saat menacapai batas frame
               i--;
           }
       }
       // pemain terkena peluru musuh
       for (int i = 0; i < daftarpeluru.size(); i++){
           Peluru peluru = daftarpeluru.get(i);
           for (int j = 0; j < daftarMusuh.size(); j++){
               musuh MUSUH = daftarMusuh.get(j);
               
               if (peluru.getBounds().intersects(MUSUH.getBounds())){
                   daftarMusuh.remove(j);
                   daftarpeluru.remove(i);                               //menghapus musuh dan peluru saat bertemuan
                   score += 10;
                   i--;     
                   break;
               }
           }
       }

       for(int i = 0; i < peluruMusuh.size(); i++){
           if (perisai.menyentuh(pesawat, peluruMusuh.get(i))){
               peluruMusuh.remove(i);                                 //peluru musuh dihapus saat menyentuh perisai
               i--;
           }
       }
       for(int i = 0; i < peluruMusuh.size(); i++){
           if(peluruMusuh.get(i).getBounds().intersects(pesawat.getBounds())){
               peluruMusuh.remove(i);
               i--;
               pesawat.takedamage(1);
               if(pesawat.hp <= 0){
                   gameOver = true;
                   if(score > highscore){
                       highscore = score;
                       simpanhighscore(highscore);
                   }
               }
           }
       }
    }
    public int bacahighscore(){
        int nilaitersimpan = 0;
        try {
            FileReader pembacafile = new FileReader("highscore.txt");
            BufferedReader pembacabuffered = new BufferedReader(pembacafile);
           
            String baris;
            while ((baris = pembacabuffered.readLine()) != null){
                String[] pemisah = baris.split(",");
                
                if(pemisah !=null){
                    String nama = pemisah[0];
                    
                    if(nama.equals(namaplayer)){
                        nilaitersimpan = Integer.parseInt(pemisah[1]);
                        break;
                    }
                    
                }
            }
            
            pembacabuffered.close();
        }catch(IOException e){
            System.out.println("File highscore belum ada, akan muncul setelah memainkan");
        }
        return nilaitersimpan;
    }
    public void simpanhighscore(int scorebaru){
        try{
            ArrayList<String> dataTersimpan = new ArrayList<>();
            File fileHighscore = new File("highscore.txt");
            boolean pemainketemu = false;
            
            if (fileHighscore.exists()){
                  BufferedReader bacafile = new BufferedReader(new FileReader(fileHighscore));
                
                  String baris;
                 while ((baris = bacafile.readLine()) != null){
                    String[] pemisah = baris.split(",",2);
                    if(pemisah.length == 2 && pemisah[0].equals(namaplayer)){
                        if(!pemainketemu){
                        dataTersimpan.add(namaplayer + "," + scorebaru);
                        pemainketemu = true;
                        }
                    }else{
                        dataTersimpan.add(baris);
                    }
                }
                bacafile.close();
            }if (!pemainketemu){
                dataTersimpan.add(namaplayer + "," + scorebaru);
            }
           BufferedWriter bw = new BufferedWriter(new FileWriter("highscore.txt", false));
           
           for (String data : dataTersimpan){
               bw.write(data);
               bw.newLine();
           }
           bw.close();
        }catch(IOException e){
            System.out.println("Gagal menyimpan high score: " + e.getMessage());
        }
    }

    
    @Override     //menggambar ke layar
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);  //menghapus pesawat dari posisi sebelumnya
        Graphics2D g2d = (Graphics2D) g;  //mengubah Graphics menjadi Graphics2D yang kemampuannya lebih halus
        for (int i = 0; i < daftarpeluru.size(); i++) {
            daftarpeluru.get(i).draw(g2d); //memunculkan peluru pemain dalam frame
        }
        // Panggil method draw milik class Player
        pesawat.draw(g2d);
        
        // panggil method draw milik class Perisai
        perisai.draw(g2d, pesawat);
       
        for (musuh Musuh : daftarMusuh){
            Musuh.draw(g2d);               //memunculkan musuh dalam frame      
        }
        for(Peluru p : peluruMusuh){
            p.draw(g2d);
        }
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD,15));
        g2d.drawString("Player: " + namaplayer , 15, 25);
        g2d.drawString("HP: " + pesawat.hp, 600, 15);
        g2d.drawString("Score: " + score + " | High Score: " + highscore, 300, 15);
        
        if(gameOver){
            g2d.setColor(Color.red);
            g2d.setFont(new Font("Arial",Font.BOLD, 48));
            g2d.drawString("GAME OVER", LebarLayar / 2 - 150, PanjangLayar / 2);
            
            g2d.setColor(Color.YELLOW);
            g2d.setFont(new Font("Arial", Font.BOLD, 20));
            g2d.drawString("Tekan SPACE Untuk Main Lagi", LebarLayar / 2 - 145, PanjangLayar / 2 + 40);
        }
        g2d.dispose(); //menghapus bekas setelah menggambar satu frame
    }
}