package com.costumemod;

public final class CostumeInfo {
    public final String id, title, bonus, material;
    public final String[] pieces;
    public final int[] armor;
    public final int durability;

    public CostumeInfo(String id, String title, String[] pieces, int[] armor, int durability, String bonus, String material) {
        this.id = id; this.title = title; this.pieces = pieces; this.armor = armor;
        this.durability = durability; this.bonus = bonus; this.material = material;
    }
}
