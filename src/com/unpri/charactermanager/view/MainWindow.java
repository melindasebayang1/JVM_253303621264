
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class MainWindow extends JFrame {

    private final CharacterManager manager;

    private JPanel cardsPanel;
    private JPanel legendPanel;

    private JLabel totalLabel;
    private JLabel averageLabel;
    private JLabel statusLabel;

    public MainWindow(CharacterManager manager) {
        this.manager = manager;

        setTitle("Character Manager - TP14 v0.6");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 650));
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(AppTheme.BACKGROUND);

        createHeaderPanel();
        createCharacterPanel();
        createLegendPanel();
        createStatusPanel();

        refreshList();

        setSize(1100, 750);
        setLocationRelativeTo(null);
    }

    // HEADER DAN FORM INPUT
    private void createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout(10, 10));
        headerPanel.setBackground(AppTheme.SURFACE);
        headerPanel.setBorder(new EmptyBorder(15, 15, 10, 15));

        JLabel titleLabel = new JLabel(
                "CHARACTER MANAGER - SPRINT #6"
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(AppTheme.TEXT);

        headerPanel.add(titleLabel, BorderLayout.NORTH);

        // Form untuk menambahkan karakter
        CharacterFormPanel formPanel =
                new CharacterFormPanel(manager, this::refreshList);

        headerPanel.add(formPanel, BorderLayout.CENTER);

        // Informasi jumlah karakter dan rata-rata level
        JPanel statsPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        statsPanel.setBackground(AppTheme.SURFACE);

        totalLabel = new JLabel("Total Karakter: 0");
        averageLabel = new JLabel("Rata-rata Level: 0");

        totalLabel.setFont(new Font("Arial", Font.BOLD, 14));
        averageLabel.setFont(new Font("Arial", Font.BOLD, 14));

        totalLabel.setForeground(AppTheme.TEXT);
        averageLabel.setForeground(AppTheme.TEXT);

        statsPanel.add(totalLabel);
        statsPanel.add(averageLabel);

        headerPanel.add(statsPanel, BorderLayout.SOUTH);

        add(headerPanel, BorderLayout.NORTH);
    }

    // DAFTAR KARTU KARAKTER
    private void createCharacterPanel() {
        cardsPanel = new JPanel(new GridLayout(0, 2, 12, 12));
        cardsPanel.setBackground(AppTheme.BACKGROUND);
        cardsPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(cardsPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(AppTheme.BACKGROUND);

        add(scrollPane, BorderLayout.CENTER);
    }

    // PANEL KETERANGAN ROLE
    private void createLegendPanel() {
        legendPanel = new JPanel();
        legendPanel.setLayout(new BoxLayout(legendPanel, BoxLayout.Y_AXIS));
        legendPanel.setBackground(AppTheme.SURFACE);
        legendPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Role Karakter"),
                new EmptyBorder(10, 10, 10, 10)
        ));

        legendPanel.setPreferredSize(new Dimension(180, 200));

        add(legendPanel, BorderLayout.EAST);
    }

    // STATUS BAR
    private void createStatusPanel() {
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBackground(AppTheme.SURFACE);
        statusPanel.setBorder(new EmptyBorder(8, 15, 8, 15));

        statusLabel = new JLabel("Aplikasi siap digunakan.");
        JLabel versionLabel = new JLabel("v0.6");

        statusLabel.setForeground(AppTheme.MUTED);
        versionLabel.setForeground(AppTheme.MUTED);

        statusPanel.add(statusLabel, BorderLayout.WEST);
        statusPanel.add(versionLabel, BorderLayout.EAST);

        add(statusPanel, BorderLayout.SOUTH);
    }

    // MEMBUAT KARTU KARAKTER
    private JPanel createCharacterCard(Character character) {
        JPanel card = new JPanel(new BorderLayout(5, 8));

        card.setBackground(AppTheme.SURFACE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        getRoleColor(character.getType()), 2
                ),
                new EmptyBorder(12, 12, 12, 12)
        ));

        JLabel nameLabel = new JLabel(character.getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 17));
        nameLabel.setForeground(AppTheme.TEXT);

        JLabel roleLabel = new JLabel(
                "Role: " + character.getType()
        );

        JLabel levelLabel = new JLabel(
                "Level: " + character.getLevel()
        );

        JLabel hpLabel = new JLabel(
                "HP: " + character.getHitPoints()
        );

        JLabel attackLabel = new JLabel(
                "Attack: " + character.getAttack()
        );

        roleLabel.setForeground(getRoleColor(character.getType()));

        JPanel detailPanel = new JPanel();
        detailPanel.setLayout(new BoxLayout(detailPanel, BoxLayout.Y_AXIS));
        detailPanel.setBackground(AppTheme.SURFACE);

        detailPanel.add(roleLabel);
        detailPanel.add(levelLabel);
        detailPanel.add(hpLabel);
        detailPanel.add(attackLabel);

        card.add(nameLabel, BorderLayout.NORTH);
        card.add(detailPanel, BorderLayout.CENTER);

        card.setToolTipText(
                "Karakter " + character.getName()
                        + " - HP: " + character.getHitPoints()
                        + " - Attack: " + character.getAttack()
        );

        return card;
    }

    // WARNA BERDASARKAN ROLE
    private Color getRoleColor(CharacterType type) {
        switch (type) {
            case WARRIOR:
                return AppTheme.WARRIOR_COLOR;
            case MAGE:
                return AppTheme.MAGE_COLOR;
            case ARCHER:
                return AppTheme.ARCHER_COLOR;
            case HEALER:
                return AppTheme.HEALER_COLOR;
            default:
                return AppTheme.TEXT;
        }
    }

    // MEMPERBARUI DAFTAR KARAKTER DAN STATISTIK
    public void refreshList() {
        cardsPanel.removeAll();

        ArrayList<Character> characters = manager.getAllCharacters();

        for (Character character : characters) {
            cardsPanel.add(createCharacterCard(character));
        }

        totalLabel.setText(
                "Total Karakter: " + manager.getTotalCharacters()
        );

        averageLabel.setText(
                String.format(
                        "Rata-rata Level: %.2f",
                        manager.getAverageLevel()
                )
        );

        statusLabel.setText(
                "Menampilkan " + manager.getTotalCharacters()
                        + " karakter."
        );

        refreshLegend();

        cardsPanel.revalidate();
        cardsPanel.repaint();
    }

    // MEMPERBARUI JUMLAH SETIAP ROLE
    private void refreshLegend() {
        legendPanel.removeAll();

        for (CharacterType type : CharacterType.values()) {
            int count = manager.findByType(type).size();

            JLabel roleLabel = new JLabel(
                    type + " : " + count + " karakter"
            );

            roleLabel.setForeground(getRoleColor(type));
            roleLabel.setFont(new Font("Arial", Font.BOLD, 12));

            roleLabel.setBorder(new EmptyBorder(8, 5, 8, 5));

            legendPanel.add(roleLabel);
        }

        legendPanel.revalidate();
        legendPanel.repaint();
    }
}
