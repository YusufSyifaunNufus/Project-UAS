/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectGame;
import java.util.Scanner;
import javax.swing.JFrame;
public class Main {
    public static void main(String[] args) {
        
        Scanner aa = new Scanner(System.in);
        System.out.print("Masukkan nama player: ");
        String namaplayer = aa.nextLine();
        
        namaplayer = namaplayer.trim();
        if(namaplayer.isEmpty()){
            namaplayer = "PILOT";
        }else{
            namaplayer = namaplayer.toUpperCase();
        }
        
        JFrame jendela = new JFrame();
        jendela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//menghentikan program saat tombol tutup (X) diklik
        jendela.setResizable(false);//mencegah ukuran jendela diubah-ubah
        jendela.setTitle("Game Space Shooter 2D");//memberi judul jendela
        
        GamePanel gamepanel = new GamePanel(namaplayer); // memanggil method game panel
        jendela.add(gamepanel);
        jendela.pack();
        
        jendela.setLocationRelativeTo(null);//memosisikan jendela di tengah layar
        jendela.setVisible(true);//menampilkan jendela ke layar
        
        gamepanel.mulaigame();
       
    }
}
