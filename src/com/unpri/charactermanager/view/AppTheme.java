
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;

import javax.swing.BorderFactory;
import javax.swing.border.Border;
import java.awt.Color;
import java.awt.Font;

public class AppTheme {

    // Warna utama aplikasi
    public static final Color BACKGROUND = new Color(240, 244, 250);
    public static final Color SURFACE = Color.WHITE;
    public static final Color TEXT = new Color(25, 35, 55);
    public static final Color MUTED = new Color(110, 120, 140);
    public static final Color GOLD = new Color(190, 135, 20);
    public static final Color BORDER_COLOR = new Color(200, 210, 225);

    // Warna berdasarkan role karakter
    public static final Color WARRIOR_COLOR = new Color(255, 230, 225);
    public static final Color MAGE_COLOR = new Color(230, 225, 255);
    public static final Color ARCHER_COLOR = new Color(225, 245, 230);
    public static final Color HEALER_COLOR = new Color(225, 240, 255);

    // Font aplikasi
    public static final Font TITLE_FONT =
            new Font(Font.SANS_SERIF, Font.BOLD, 25);

    public static final Font NAME_FONT =
            new Font(Font.SANS_SERIF, Font.BOLD, 16);

    public static final Font NORMAL_FONT =
            new Font(Font.SANS_SERIF, Font.PLAIN, 14);

    // Batas level untuk Mini-Challenge
    public static final int HIGH_LEVEL_THRESHOLD = 5;

    // Border utama
    public static final Border CARD_BORDER =
            BorderFactory.createEmptyBorder(12, 15, 12, 15);

    // Mengatur warna kartu berdasarkan role
    public static Color colorFor(CharacterType type) {

        if (type == null) {
            return SURFACE;
        }

        switch (type) {
            case WARRIOR:
                return WARRIOR_COLOR;

            case MAGE:
                return MAGE_COLOR;

            case ARCHER:
                return ARCHER_COLOR;

            case HEALER:
                return HEALER_COLOR;

            default:
                return SURFACE;
        }
    }

    // Mengatur border berdasarkan role
    public static Border borderFor(CharacterType type) {

        Color borderColor;

        if (type == null) {
            borderColor = BORDER_COLOR;
        } else {
            switch (type) {
                case WARRIOR:
                    borderColor = new Color(210, 100, 80);
                    break;

                case MAGE:
                    borderColor = new Color(130, 90, 200);
                    break;

                case ARCHER:
                    borderColor = new Color(70, 150, 90);
                    break;

                case HEALER:
                    borderColor = new Color(70, 130, 190);
                    break;

                default:
                    borderColor = BORDER_COLOR;
            }
        }

        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 2),
                CARD_BORDER
        );
    }
}

