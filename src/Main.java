
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

public class Main {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("       CHARACTER MANAGER - TP3");
        System.out.println("====================================");

        // Membuat tiga karakter
        Character character1 =
                new Character("Arjuna", CharacterType.WARRIOR);

        Character character2 =
                new Character("Merlin", 3, CharacterType.MAGE);

        Character character3 =
                new Character("Luna", 2, CharacterType.ARCHER);

        // Menampilkan tiga karakter
        System.out.println("\nDAFTAR KARAKTER:");

        System.out.println(character1);
        System.out.println(character2);
        System.out.println(character3);

        // Demonstrasi Level Up
        System.out.println("\nDEMO LEVEL UP:");

        System.out.println("Sebelum Level Up:");
        System.out.println(character1);

        character1.levelUp();

        System.out.println("Sesudah Level Up:");
        System.out.println(character1);

        // Mini Challenge: Mana dan isAlive
        System.out.println("\nDEMO MINI CHALLENGE:");

        Character character4 =
                new Character("Aurora", 4, CharacterType.HEALER);

        character4.setMana(75);

        System.out.println("Karakter baru:");
        System.out.println(character4);

        System.out.println(
            "Mana Aurora: " + character4.getMana()
        );

        System.out.println(
            "Apakah Aurora masih hidup? " +
            character4.isAlive()
        );

        // Pengujian validasi mana negatif
        System.out.println("\nDEMO VALIDASI MANA:");

        try {
            character4.setMana(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Validasi berhasil: " + e.getMessage());
        }

        System.out.println("\n====================================");
        System.out.println("          PROGRAM SELESAI");
        System.out.println("====================================");
    }
}
