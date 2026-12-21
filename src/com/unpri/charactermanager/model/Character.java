
package com.unpri.charactermanager.model;

public class Character {

    // Atribut karakter
    private String name;
    private int level;
    private CharacterType type;
    private int hitPoints;
    private int attack;
    private int mana;

    // Constructor pertama
    // Level otomatis dimulai dari 1
    public Character(String name, CharacterType type) {
        this(name, 1, type);
    }

    // Constructor kedua
    // Level ditentukan saat objek dibuat
    public Character(String name, int level, CharacterType type) {
        this.name = name;
        this.type = type;
        this.mana = 0;
        setLevel(level);
    }

    // Getter dan Setter Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter dan Setter Level
    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level < 1) {
            throw new IllegalArgumentException(
                "Level harus minimal 1"
            );
        }

        this.level = level;

        // Menghitung ulang HP dan Attack
        this.hitPoints = 100 + (level - 1) * 10;
        this.attack = 10 + (level - 1) * 2;
    }

    // Getter dan Setter Type
    public CharacterType getType() {
        return type;
    }

    public void setType(CharacterType type) {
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

    // Getter Mana
    public int getMana() {
        return mana;
    }

    // Setter Mana dengan validasi
    public void setMana(int mana) {
        if (mana < 0) {
            throw new IllegalArgumentException(
                "Mana tidak boleh negatif"
            );
        }

        this.mana = mana;
    }

    // Method Level Up
    public void levelUp() {
        setLevel(this.level + 1);
    }

    // Memeriksa apakah karakter masih hidup
    public boolean isAlive() {
        return hitPoints > 0;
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
