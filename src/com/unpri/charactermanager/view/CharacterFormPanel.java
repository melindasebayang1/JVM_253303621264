
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.text.ParseException;

public class CharacterFormPanel extends JPanel {

    private final CharacterManager manager;
    private final Runnable refreshCallback;

    private JTextField nameField;
    private JComboBox<CharacterType> typeComboBox;
    private JSpinner levelSpinner;
    private JLabel messageLabel;

    private Border normalNameBorder;
    private Border normalTypeBorder;
    private Border normalLevelBorder;

    public CharacterFormPanel(
            CharacterManager manager,
            Runnable refreshCallback) {

        this.manager = manager;
        this.refreshCallback = refreshCallback;

        setLayout(new BorderLayout(10, 8));
        setBackground(AppTheme.SURFACE);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Tambah Karakter Baru"),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));

        createForm();
    }

    private void createForm() {

        JPanel inputPanel = new JPanel(
                new GridLayout(2, 3, 10, 5)
        );

        inputPanel.setBackground(AppTheme.SURFACE);

        // Input nama
        nameField = new JTextField(15);

        // Input role
        typeComboBox = new JComboBox<>(CharacterType.values());

        // Input level 1 sampai 99
        levelSpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 99, 1)
        );

        normalNameBorder = nameField.getBorder();
        normalTypeBorder = typeComboBox.getBorder();
        normalLevelBorder = levelSpinner.getBorder();

        inputPanel.add(new JLabel("Nama Karakter"));
        inputPanel.add(new JLabel("Role"));
        inputPanel.add(new JLabel("Level"));

        inputPanel.add(nameField);
        inputPanel.add(typeComboBox);
        inputPanel.add(levelSpinner);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 5));
        bottomPanel.setBackground(AppTheme.SURFACE);

        messageLabel = new JLabel("Isi data karakter untuk menambahkan.");
        messageLabel.setForeground(AppTheme.MUTED);

        JButton addButton = new JButton("Tambah Karakter");
        addButton.addActionListener(e -> addCharacter());

        bottomPanel.add(messageLabel, BorderLayout.CENTER);
        bottomPanel.add(addButton, BorderLayout.EAST);

        add(inputPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        nameField.addActionListener(e -> addCharacter());
    }

    // Validasi nama hanya mengembalikan pesan.
    // Tidak mengubah komponen Swing.
    private String validateName(String name) {

        // 1. Kelengkapan
        if (name == null || name.isEmpty()) {
            return "Nama karakter wajib diisi.";
        }

        // 2. Panjang
        if (name.length() > 30) {
            return "Nama karakter maksimal 30 karakter.";
        }

        // 3. Format
        if (name.contains("  ")) {
            return "Nama tidak boleh mengandung dua spasi berurutan.";
        }

        // 4. Keunikan
        if (manager.isNameTaken(name)) {
            return "Nama karakter sudah digunakan.";
        }

        return null;
    }

    private void addCharacter() {

        restoreBorders();

        // Membersihkan spasi awal dan akhir
        String name = nameField.getText().trim();

        // Validasi nama
        String nameError = validateName(name);

        if (nameError != null) {
            showError(nameError, nameField);
            return;
        }

        // Memastikan nilai spinner sudah diterapkan
        try {
            levelSpinner.commitEdit();
        } catch (ParseException ex) {
            showError(
                    "Level harus berupa angka yang valid.",
                    levelSpinner
            );
            return;
        }

        CharacterType selectedType =
                (CharacterType) typeComboBox.getSelectedItem();

        int level =
                ((Number) levelSpinner.getValue()).intValue();

        // Membuat karakter dan mengirimkannya ke Model
        try {

            Character character = new Character(
                    name,
                    level,
                    selectedType
            );

            boolean added = manager.addCharacter(character);

            if (!added) {
                showError(
                        "Nama karakter sudah digunakan.",
                        nameField
                );
                return;
            }

            // Berhasil menambahkan karakter
            messageLabel.setForeground(new Color(20, 130, 70));
            messageLabel.setText(
                    "Karakter " + name + " berhasil ditambahkan."
            );

            nameField.setText("");
            levelSpinner.setValue(1);
            typeComboBox.setSelectedIndex(0);

            restoreBorders();
            nameField.requestFocusInWindow();

            // Memperbarui tampilan MainWindow
            refreshCallback.run();

        } catch (IllegalArgumentException ex) {

            // Pesan berasal langsung dari Model
            showError(ex.getMessage(), levelSpinner);
        }
    }

    private void showError(String message, JComponent component) {

        messageLabel.setForeground(Color.RED);
        messageLabel.setText(message);

        component.setBorder(
                BorderFactory.createLineBorder(Color.RED, 2)
        );

        component.requestFocusInWindow();
    }

    private void restoreBorders() {

        nameField.setBorder(normalNameBorder);
        typeComboBox.setBorder(normalTypeBorder);
        levelSpinner.setBorder(normalLevelBorder);
    }
}
