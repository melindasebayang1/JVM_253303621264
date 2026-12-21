
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.model.CharacterManager;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("     CHARACTER MANAGER - SPRINT #2");
        System.out.println("========================================");

        // Membuat CharacterManager
        CharacterManager manager = new CharacterManager();

        // Membuat karakter
        Character arjuna = new Character("Arjuna", 2, CharacterType.WARRIOR);
        Character merlin = new Character("Merlin", 5, CharacterType.MAGE);
        Character luna = new Character("Luna", 3, CharacterType.ARCHER);
        Character aurora = new Character("Aurora", 4, CharacterType.HEALER);
        Character ragnar = new Character("Ragnar", 8, CharacterType.WARRIOR);

        // A. Menambahkan karakter
        System.out.println("\nA. MENAMBAHKAN KARAKTER");

        System.out.println("Arjuna: " + manager.addCharacter(arjuna));
        System.out.println("Merlin: " + manager.addCharacter(merlin));
        System.out.println("Luna: " + manager.addCharacter(luna));
        System.out.println("Aurora: " + manager.addCharacter(aurora));
        System.out.println("Ragnar: " + manager.addCharacter(ragnar));

        // Menguji nama duplikat
        Character duplicate = new Character("Arjuna", 9, CharacterType.MAGE);

        System.out.println("\nMenguji nama duplikat Arjuna:");
        System.out.println("Berhasil ditambahkan? " +
                manager.addCharacter(duplicate));

        // Menampilkan seluruh karakter
        System.out.println("\nDAFTAR SELURUH KARAKTER:");

        for (Character character : manager.getAllCharacters()) {
            System.out.println(character);
        }

        // Mencari karakter
        System.out.println("\nB. PENCARIAN KARAKTER");

        Character found = manager.findByName("Merlin");

        if (found != null) {
            System.out.println("Karakter ditemukan: " + found);
        } else {
            System.out.println("Karakter tidak ditemukan.");
        }

        // Jumlah karakter
        System.out.println("\nC. JUMLAH KARAKTER");
        System.out.println("Total karakter: " +
                manager.getTotalCharacters());

        // Rata-rata level
        System.out.println("\nD. ANALISIS RATA-RATA LEVEL");
        System.out.println("Rata-rata level: " +
                manager.getAverageLevel());

        // Mencari karakter berdasarkan tipe
        System.out.println("\nE. MENCARI KARAKTER BERDASARKAN TIPE");

        ArrayList<Character> warriors =
                manager.findByType(CharacterType.WARRIOR);

        System.out.println("Daftar WARRIOR:");

        for (Character character : warriors) {
            System.out.println(character);
        }

        // Fitur tambahan
        System.out.println("\nF. FITUR TAMBAHAN - FIND STRONGEST");

        Character strongest = manager.findStrongest();

        if (strongest != null) {
            System.out.println("Karakter terkuat: " + strongest);
        }

        // Menguji salinan ArrayList
        System.out.println("\nG. EKSPERIMEN OBJECT REFERENCE");

        ArrayList<Character> copy = manager.getAllCharacters();

        System.out.println("Jumlah data asli: " +
                manager.getTotalCharacters());

        System.out.println("Jumlah data salinan: " + copy.size());

        copy.clear();

        System.out.println("\nSetelah ArrayList salinan dihapus:");

        System.out.println("Jumlah data salinan: " + copy.size());

        System.out.println("Jumlah data asli: " +
                manager.getTotalCharacters());

        // Menguji equals
        System.out.println("\nH. EKSPERIMEN EQUALS");

        Character test1 = new Character("Arjuna", CharacterType.WARRIOR);
        Character test2 = new Character("ARJUNA", CharacterType.MAGE);

        System.out.println("test1.equals(test2): " +
                test1.equals(test2));

        // Menghapus karakter
        System.out.println("\nI. MENGHAPUS KARAKTER");

        System.out.println("Hapus Luna: " +
                manager.removeCharacter("Luna"));

        System.out.println("Total setelah penghapusan: " +
                manager.getTotalCharacters());

        // Menguji rata-rata saat kosong
        System.out.println("\nJ. UJI RATA-RATA SAAT DATA KOSONG");

        CharacterManager emptyManager = new CharacterManager();

        System.out.println("Rata-rata level saat kosong: " +
                emptyManager.getAverageLevel());

        System.out.println("\n========================================");
        System.out.println("       PROGRAM SPRINT #2 SELESAI");
        System.out.println("========================================");
    }
}
