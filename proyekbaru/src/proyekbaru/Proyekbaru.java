package proyekbaru;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author Bardan Sulaiman
 */
public class Proyekbaru {

    public static String variabel1;
    public static String variabel2;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        // TODO code application logic here

        // contoh output biasa
//        System.out.print("hallo world");
//        System.out.println("Halo" + " " + "Dunia");
//        System.out.println(2 + " " + 5);
//        System.out.println(2 + 5);
//        System.out.println("Angka " + " " + 5);
//        System.out.println("2 + 5" + " = " + 2 + 5);
//        System.out.println("2 + 5" + " = " + (2 + 5));
//        input menggunakan Scanner String namaDepan = "";
//        String namaBelakang = "";
//        Scanner input = new Scanner(System.in);
//        System.out.println("Nama Depan : ");
//// membaca inputan user
//        namaDepan = input.next();
//        System.out.println("Nama Belakang : ");
//// membaca inputan user
//        namaBelakang = input.next();
//        System.out.println("Nama Saya adalah :");
//        System.out.println(namaDepan + " " + namaBelakang);
//        input menggunakan BufferedReader String namaDepan = "";
//        String namaBelakang = "";
//// buat objek dari inputStream
//        InputStreamReader ireader = new InputStreamReader(System.in);
//// buat objek bufferreader
//        BufferedReader breader = new BufferedReader(ireader);
//        System.out.println("Nama Depan : ");
//// membaca inputan user
//        namaDepan = breader.readLine();
//        System.out.println("Nama Belakang : ");
//// membaca inputan user
//        namaBelakang = breader.readLine();
//        System.out.println("Nama Saya adalah :");
//        System.out.println(namaDepan + " " + namaBelakang);
//        input menggunakan JOptionPane method ini menampilkan dialog untuk menerima input dari user
//        String nama = JOptionPane.showInputDialog("Masukan Nama :");
//        // menampilkan hasil input di console
//        System.out.println("halo ges, nama ak  " + nama + ", salam kenal semwa");
//
//        String a = JOptionPane.showInputDialog("Masukan nilaiuntuk variabel a : ");
//        String b
//                = JOptionPane.showInputDialog("Masukan nilaiuntuk variabel b : ");
//
//        System.out.println("Hasil :" + (Integer.parseInt(a) * Integer.parseInt(b)));
//        String nama = "Muhammad Bardan Sulaiman";
//        String jurusan = "pengembangan perangkat lunak dan gim";
//        JOptionPane.showMessageDialog(null, "Halo " + nama
//                + ",jurusan Kamu " + jurusan);
//        JOptionPane.showMessageDialog(
//                null, "Sebuah Informasi.", "Informasi",
//                JOptionPane.INFORMATION_MESSAGE);
//        JOptionPane.showMessageDialog(
//                null, "Sebuah Error !", "Error",
//                JOptionPane.ERROR_MESSAGE);
//        JOptionPane.showMessageDialog(
//                null, "Sebuah Peringatan.", "Peringatan",
//                JOptionPane.WARNING_MESSAGE);
//        JOptionPane.showMessageDialog(
//                null, "Sebuah Pertanyaan.", "Pertanyaan",
//                JOptionPane.QUESTION_MESSAGE);
        JOptionPane.showConfirmDialog(null, "Pilih Yes atau No?", "Pertanyaan", JOptionPane.YES_NO_OPTION);
        int pertanyaan = 0;

        if (JOptionPane.YES_OPTION == pertanyaan) {
            JOptionPane.showMessageDialog(null, "Kamu memilih Yes.");
        } else if (JOptionPane.NO_OPTION == pertanyaan) {
            JOptionPane.showMessageDialog(null, "Kamu memilih No.");

        }
    }
}
