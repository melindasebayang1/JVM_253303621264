
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class MainWindow extends JFrame {

    private CharacterManager manager;
    private JPanel cardsPanel;
    private JLabel totalLabel;
    private JLabel averageLabel;

    public MainWindow(CharacterManager manager) {

        this.manager = manager;

        setTitle("Character Manager - TP10 v0.4");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(AppTheme.BACKGROUND);

        // Header aplikasi
        JLabel titleLabel = new JLabel(
                "CHARACTER MANAGER - SPRINT #4",
                SwingConstants.CENTER
        );

        titleLabel.setFont(AppTheme.TITLE_FONT);
        titleLabel.setForeground(AppTheme.TEXT);

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(AppTheme.SURFACE);
        headerPanel.setBorder(new EmptyBorder(20, 10, 10, 10));
        headerPanel.add(titleLabel);

        add(headerPanel, BorderLayout.NORTH);

        // Panel daftar kartu karakter
        cardsPanel = new JPanel(new GridLayout(0, 2, 12, 12));
        cardsPanel.setBackground(AppTheme.BACKGROUND);
        cardsPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(cardsPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(AppTheme.BACKGROUND);
        scrollPane.setPreferredSize(new Dimension(820, 390));

        add(scrollPane, BorderLayout.CENTER);

        // Panel statistik
        totalLabel = new JLabel();
        averageLabel = new JLabel();

        totalLabel.setFont(AppTheme.NORMAL_FONT);
        averageLabel.setFont(AppTheme.NORMAL_FONT);

        totalLabel.setForeground(AppTheme.TEXT);
        averageLabel.setForeground(AppTheme.TEXT);

        JPanel statisticsPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        statisticsPanel.setBackground(AppTheme.SURFACE);
        statisticsPanel.setBorder(
                new EmptyBorder(12, 20, 15, 20)
        );

        statisticsPanel.add(totalLabel);
        statisticsPanel.add(averageLabel);

        add(statisticsPanel, BorderLayout.SOUTH);

        refreshList();

        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    public void refreshList() {

        cardsPanel.removeAll();

        ArrayList<Character> characters = manager.getAllCharacters();

        for (Character character : characters) {

            // Kartu karakter
            JPanel card = new JPanel(new GridLayout(3, 1, 5, 5));

            card.setBackground(AppTheme.colorFor(character.getType()));
            card.setOpaque(true);
            card.setBorder(AppTheme.borderFor(character.getType()));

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

            // Highlight karakter level tinggi
            if (character.getLevel() >= AppTheme.HIGH_LEVEL_THRESHOLD) {

                levelLabel.setForeground(AppTheme.GOLD);
                levelLabel.setFont(
                        AppTheme.NORMAL_FONT.deriveFont(Font.BOLD, 14f)
                );

            } else {

                levelLabel.setForeground(AppTheme.TEXT);
            }

            // Tooltip informasi tambahan
            String tooltip = "HP: " + character.getHitPoints()
                    + " | ATK: " + character.getAttack();

            card.setToolTipText(tooltip);
            nameLabel.setToolTipText(tooltip);
            typeLabel.setToolTipText(tooltip);
            levelLabel.setToolTipText(tooltip);

            card.add(nameLabel);
            card.add(typeLabel);
            card.add(levelLabel);

            cardsPanel.add(card);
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

        cardsPanel.revalidate();
        cardsPanel.repaint();
    }
}
