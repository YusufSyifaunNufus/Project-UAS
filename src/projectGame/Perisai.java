package projectGame;

import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;

public class Perisai {
    private static final int UKURAN = 72;  // Ukuran perisai dalam piksel
    private BufferedImage gambar;       
    public boolean aktif;

    public Perisai() {
        URL url = Perisai.class.getResource("/gameAsset/perisai.png");  // Mengambil file perisai.png
        if (url == null) {
            throw new IllegalStateException("Gambar perisai tidak ditemukan");
        }

        try {
            gambar = ImageIO.read(url);      // Membaca file gambar perisai
            if (gambar == null) {
                throw new IllegalStateException("File perisai bukan gambar yang valid");
            }
        } catch (IOException e) {
            throw new IllegalStateException("Gagal membaca gambar perisai", e);
        }
    }

    public boolean menyentuh(Player pemain, Peluru peluru) {
        return aktif && getBounds(pemain).intersects(peluru.getBounds());
    }

    public void draw(Graphics2D g2d, Player pemain) {      // memunculkan perisai hanya saat aktif
        if (!aktif) {
            return;
        }

        Ellipse2D.Double bounds = getBounds(pemain);
        g2d.drawImage(
            gambar,
            (int) bounds.x,
            (int) bounds.y,
            (int) bounds.width,
            (int) bounds.height,
            null
        );
    }
    
    public void setAktif(boolean aktif) {
    this.aktif = aktif;                                           //method untuk mengaktifkan perisai
}

    private Ellipse2D.Double getBounds(Player pemain) {
        
        //mengatur posisi perisai
        double posisiX = 0;    //posisi horizontal
        double posisiY = -20;   //posisi vertikal        
        
        //area perisai untuk menghapus peluru musuh
        double x = pemain.x + (pemain.lebar - UKURAN) / 2.0 + posisiX;
        double y = pemain.y + (pemain.panjang - UKURAN) / 2.0 + posisiY;       
        return new Ellipse2D.Double(x, y, UKURAN, UKURAN);
    }
}
