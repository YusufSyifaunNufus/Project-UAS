/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectGame;
import javax.swing.JFrame;
public class Main {
    public static void main(String[] args) {
        JFrame jendela = new JFrame();
        jendela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//menghentikan program saat tombol tutup (X) diklik
        jendela.setResizable(false);//mencegah ukuran jendela diubah-ubah
        jendela.setTitle("Game Space Shooter 2D");//memberi judul jendela
        
        GamePanel gamepanel = new GamePanel(); // memanggil method game panel
        jendela.add(gamepanel);
        jendela.pack();
        
        jendela.setLocationRelativeTo(null);//memosisikan jendela di tengah layar
        jendela.setVisible(true);//menampilkan jendela ke layar
        
        gamepanel.mulaigame();
       
    }
}