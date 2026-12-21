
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
    private JLabel totalLabel;
    private JLabel averageLabel;
    private JLabel statusLabel;

    public MainWindow(CharacterManager manager) {

        this.manager = manager;

        setTitle("Character Manager - TP12 v0.5");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Layout utama empat wilayah
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(AppTheme.BACKGROUND);

        // Membuat seluruh bagian tampilan
        add(createHeaderPanel(), BorderLayout.NORTH);
        add(createCharacterScrollPane(), BorderLayout.CENTER);
        add(createLegendPanel(), BorderLayout.EAST);
        add(createStatusPanel(), BorderLayout.SOUTH);

        refreshList();

        pack();
        setMinimumSize(new Dimension(750, 450));
        setLocationRelativeTo(null);
    }

    // =====================================================
    // HEADER DAN PANEL STATISTIK TAMBAHAN
    // =====================================================

    private JPanel createHeaderPanel() {

        JPanel headerPanel = new JPanel(new BorderLayout(5, 10));
        headerPanel.setBackground(AppTheme.SURFACE);
        headerPanel.setBorder(
                new EmptyBorder(15, 20, 15, 20)
        );

        JLabel titleLabel = new JLabel(
                "CHARACTER MANAGER - SPRINT #5",
                SwingConstants.CENTER
        );

        titleLabel.setFont(AppTheme.TITLE_FONT);
        titleLabel.setForeground(AppTheme.TEXT);

        headerPanel.add(titleLabel, BorderLayout.NORTH);

        // Panel tambahan: statistik dengan GridLayout
        JPanel statisticsPanel = new JPanel(
                new GridLayout(1, 2, 15, 5)
        );

        statisticsPanel.setBackground(AppTheme.SURFACE);

        totalLabel = new JLabel();
        averageLabel = new JLabel();

        totalLabel.setFont(AppTheme.NORMAL_FONT);
        averageLabel.setFont(AppTheme.NORMAL_FONT);

        totalLabel.setForeground(AppTheme.TEXT);
        averageLabel.setForeground(AppTheme.TEXT);

        statisticsPanel.add(totalLabel);
        statisticsPanel.add(averageLabel);

        headerPanel.add(statisticsPanel, BorderLayout.SOUTH);

        return headerPanel;
    }

    // =====================================================
    // DAFTAR KARAKTER DAN SCROLL PANE
    // =====================================================

    private JScrollPane createCharacterScrollPane() {

        cardsPanel = new JPanel(
                new GridLayout(0, 2, 12, 12)
        );

        cardsPanel.setBackground(AppTheme.BACKGROUND);
        cardsPanel.setBorder(
                new EmptyBorder(15, 15, 15, 15)
        );

        // Panel pembungkus: kartu ditempatkan di NORTH
        JPanel wrapperPanel = new JPanel(new BorderLayout());

        wrapperPanel.setBackground(AppTheme.BACKGROUND);
        wrapperPanel.add(cardsPanel, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(wrapperPanel);

        scrollPane.setPreferredSize(new Dimension(650, 380));
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(AppTheme.BACKGROUND);

        return scrollPane;
    }

    // =====================================================
    // LEGENDA ROLE DENGAN BOXLAYOUT
    // =====================================================

    private JPanel createLegendPanel() {

        JPanel legendPanel = new JPanel();

        legendPanel.setLayout(
                new BoxLayout(legendPanel, BoxLayout.Y_AXIS)
        );

        legendPanel.setBackground(AppTheme.SURFACE);
        legendPanel.setBorder(
                new EmptyBorder(20, 15, 20, 15)
        );

        JLabel legendTitle = new JLabel("LEGENDA ROLE");

        legendTitle.setFont(AppTheme.NAME_FONT);
        legendTitle.setForeground(AppTheme.TEXT);
        legendTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        legendPanel.add(legendTitle);
        legendPanel.add(Box.createVerticalStrut(20));

       // Legenda dibuat otomatis berdasarkan enum
// sekaligus menampilkan jumlah karakter setiap role
for (CharacterType type : CharacterType.values()) {

    long jumlah = manager.getAllCharacters()
            .stream()
            .filter(character -> character.getType() == type)
            .count();

    JLabel roleLabel = new JLabel(
            "●  " + type.name() + " (" + jumlah + ")"
    );

    roleLabel.setFont(AppTheme.NORMAL_FONT);
    roleLabel.setForeground(AppTheme.colorFor(type));
    roleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

    legendPanel.add(roleLabel);
    legendPanel.add(Box.createVerticalStrut(15));
}

        // Mengisi ruang kosong pada panel legenda
        legendPanel.add(Box.createVerticalGlue());

        legendPanel.setPreferredSize(new Dimension(180, 300));

        return legendPanel;
    }

    // =====================================================
    // STATUS BAR: TEKS KIRI DAN V0.5 KANAN
    // =====================================================

    private JPanel createStatusPanel() {

        JPanel statusPanel = new JPanel(new BorderLayout());

        statusPanel.setBackground(AppTheme.SURFACE);
        statusPanel.setBorder(
                new EmptyBorder(10, 20, 10, 20)
        );

        statusLabel = new JLabel("Aplikasi siap digunakan");

        statusLabel.setFont(AppTheme.NORMAL_FONT);
        statusLabel.setForeground(AppTheme.MUTED);

        JLabel versionLabel = new JLabel("v0.5");

        versionLabel.setFont(AppTheme.NAME_FONT);
        versionLabel.setForeground(AppTheme.TEXT);

        statusPanel.add(statusLabel, BorderLayout.WEST);
        statusPanel.add(versionLabel, BorderLayout.EAST);

        return statusPanel;
    }

    // =====================================================
    // MEMBUAT KARTU KARAKTER
    // =====================================================

    private JPanel createCharacterCard(Character character) {

        JPanel card = new JPanel(
                new GridLayout(3, 1, 5, 5)
        );

        card.setBackground(
                AppTheme.colorFor(character.getType())
        );

        card.setOpaque(true);
        card.setBorder(
                AppTheme.borderFor(character.getType())
        );

        JLabel nameLabel = new JLabel(
                "Nama: " + character.getName()
        );

        JLabel typeLabel = new JLabel(
                "Role: " + character.getType()
        );

        JLabel levelLabel = new JLabel(
                "Level: " + character.getLevel()
        );

        nameLabel.setFont(AppTheme.NAME_FONT);
        typeLabel.setFont(AppTheme.NORMAL_FONT);
        levelLabel.setFont(AppTheme.NORMAL_FONT);

        nameLabel.setForeground(AppTheme.TEXT);
        typeLabel.setForeground(AppTheme.MUTED);

        if (character.getLevel() >= AppTheme.HIGH_LEVEL_THRESHOLD) {

            levelLabel.setForeground(AppTheme.GOLD);

            levelLabel.setFont(
                    AppTheme.NORMAL_FONT.deriveFont(Font.BOLD)
            );

        } else {

            levelLabel.setForeground(AppTheme.TEXT);
        }

        String tooltip = "HP: " + character.getHitPoints()
                + " | ATK: " + character.getAttack();

        card.setToolTipText(tooltip);
        nameLabel.setToolTipText(tooltip);
        typeLabel.setToolTipText(tooltip);
        levelLabel.setToolTipText(tooltip);

        card.add(nameLabel);
        card.add(typeLabel);
        card.add(levelLabel);

        return card;
    }

    // =====================================================
    // REFRESH DAFTAR KARAKTER
    // =====================================================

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
                        + " karakter"
        );

        cardsPanel.revalidate();
        cardsPanel.repaint();
    }
}
