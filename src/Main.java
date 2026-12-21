
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.view.MainWindow;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Membuat CharacterManager
            CharacterManager manager = new CharacterManager();

            // Menambahkan karakter
            manager.addCharacter(
                    new Character("Arjuna", 2, CharacterType.WARRIOR)
            );

            manager.addCharacter(
                    new Character("Merlin", 5, CharacterType.MAGE)
            );

            manager.addCharacter(
                    new Character("Luna", 3, CharacterType.ARCHER)
            );

            manager.addCharacter(
                    new Character("Aurora", 4, CharacterType.HEALER)
            );

            manager.addCharacter(
                    new Character("Ragnar", 8, CharacterType.WARRIOR)
            );

            manager.addCharacter(
                    new Character("Selena", 6, CharacterType.MAGE)
            );

            // Membuka jendela aplikasi
            MainWindow window = new MainWindow(manager);
            window.setVisible(true);

        });
    }
}
