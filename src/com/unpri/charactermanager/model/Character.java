
package com.unpri.charactermanager.model;

import java.util.Objects;

public class Character {

    private String name;
    private int level;
    private CharacterType type;
    private int hitPoints;
    private int attack;
    private int mana;

    // Constructor pertama
    public Character(String name, CharacterType type) {
        this(name, 1, type);
    }

    // Constructor kedua
    public Character(String name, int level, CharacterType type) {

        setName(name);
        setType(type);
        setLevel(level);

        this.mana = 0;
    }

    // Getter dan Setter Name
    public String getName() {
        return name;
    }

    public void setName(String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama karakter tidak boleh kosong."
            );
        }

        if (name.trim().length() > 30) {
            throw new IllegalArgumentException(
                    "Nama karakter maksimal 30 karakter."
            );
        }

        this.name = name.trim();
    }

    // Getter dan Setter Level
    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {

        if (level < 1 || level > 99) {
            throw new IllegalArgumentException(
                    "Level harus berada antara 1 sampai 99."
            );
        }

        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException(
                    "Karakter MAGE tidak boleh memiliki level di atas 60."
            );
        }

        this.level = level;
        this.hitPoints = 100 + (level - 1) * 10;
        this.attack = 10 + (level - 1) * 2;
    }

    // Getter dan Setter Type
    public CharacterType getType() {
        return type;
    }

    public void setType(CharacterType type) {

        if (type == null) {
            throw new IllegalArgumentException(
                    "Role karakter harus dipilih."
            );
        }

        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException(
                    "Karakter MAGE tidak boleh memiliki level di atas 60."
            );
        }

        this.type = type;
    }

    // Getter dan Setter HitPoints
    public int getHitPoints() {
        return hitPoints;
    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    // Getter dan Setter Attack
    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    // Getter dan Setter Mana
    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {

        if (mana < 0) {
            throw new IllegalArgumentException(
                    "Mana tidak boleh negatif."
            );
        }

        this.mana = mana;
    }

    // Level Up
    public void levelUp() {
        setLevel(this.level + 1);
    }

    // Memeriksa karakter masih hidup
    public boolean isAlive() {
        return hitPoints > 0;
    }

    // Membandingkan karakter berdasarkan nama
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Character)) {
            return false;
        }

        Character other = (Character) obj;

        return name != null &&
                other.name != null &&
                name.equalsIgnoreCase(other.name);
    }

    // HashCode harus konsisten dengan equals
    @Override
    public int hashCode() {
        return Objects.hash(
                name == null ? null : name.toLowerCase()
        );
    }

    // Menampilkan informasi karakter
    @Override
    public String toString() {

        return "Character{" +
                "name='" + name + '\'' +
                ", level=" + level +
                ", type=" + type +
                ", hitPoints=" + hitPoints +
                ", attack=" + attack +
                ", mana=" + mana +
                '}';
    }
}
