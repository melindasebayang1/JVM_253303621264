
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

        setTitle("Character Manager - Sprint #3 TP8");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Header
        JLabel titleLabel = new JLabel(
                "CHARACTER MANAGER",
                SwingConstants.CENTER
        );
        titleLabel.setFont(new Font("Arial", Font.BOLD, 25));
        titleLabel.setForeground(new Color(35, 55, 90));

        JPanel headerPanel = new JPanel();
        headerPanel.setBorder(new EmptyBorder(20, 10, 10, 10));
        headerPanel.add(titleLabel);

        add(headerPanel, BorderLayout.NORTH);

        // Daftar karakter
        cardsPanel = new JPanel(new GridLayout(0, 2, 12, 12));
        cardsPanel.setBackground(new Color(240, 244, 250));
        cardsPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(cardsPanel);
        scrollPane.setBorder(null);

        add(scrollPane, BorderLayout.CENTER);

        // Statistik
        totalLabel = new JLabel();
        averageLabel = new JLabel();

        totalLabel.setFont(new Font("Arial", Font.BOLD, 14));
        averageLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel statisticsPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        statisticsPanel.setBorder(new EmptyBorder(12, 20, 15, 20));

        statisticsPanel.add(totalLabel);
        statisticsPanel.add(averageLabel);

        add(statisticsPanel, BorderLayout.SOUTH);

        refreshList();
    }

    public void refreshList() {

        cardsPanel.removeAll();

        ArrayList<Character> characters = manager.getAllCharacters();

        for (Character character : characters) {

            JPanel card = new JPanel(new GridLayout(3, 1, 5, 5));
            card.setBackground(Color.WHITE);

            card.setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(
                                    new Color(200, 210, 225)
                            ),
                            new EmptyBorder(12, 15, 12, 15)
                    )
            );

            JLabel nameLabel = new JLabel(
                    "Nama: " + character.getName()
            );

            JLabel typeLabel = new JLabel(
                    "Tipe: " + character.getType()
            );

            JLabel levelLabel = new JLabel(
                    "Level: " + character.getLevel()
            );

            nameLabel.setFont(new Font("Arial", Font.BOLD, 16));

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
