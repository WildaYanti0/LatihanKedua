package latihankedua;

import java.util.ArrayList;

public class HitungAngka {
    public static void main(String[] args) {
        
        // --- BAGIAN 1: ARRAY (Kapasitas Tetap) ---
        // Membuat Array untuk menampung 3 angka bulat
        int[] angkaArray = new int[3];
        
        // Mengisi laci Array dengan nilai angka murni
        angkaArray[0] = 10;
        angkaArray[1] = 20;
        angkaArray[2] = 30;
        
        // Melakukan penjumlahan angka di laci 0 dan laci 1
        int hasilArray = angkaArray[0] + angkaArray[1];
        System.out.println(hasilArray); 
        
        
        // --- BAGIAN 2: ARRAYLIST (Bisa Melar) ---
        // Membuat ArrayList khusus untuk menampung angka bulat (Integer)
        ArrayList<Integer> angkaList = new ArrayList<>();
        
        // Menambahkan data angka ke dalam list
        angkaList.add(100);
        angkaList.add(200);
        
        // Mengambil angka dari urutan pertama (indeks 0) dikalikan 2
        int hasilList = angkaList.get(0) * 2;
        System.out.println(hasilList);
    }
}