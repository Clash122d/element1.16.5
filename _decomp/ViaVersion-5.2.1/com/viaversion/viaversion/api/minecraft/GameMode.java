// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

public enum GameMode
{
    NOT_SET(""), 
    SURVIVAL("Survival Mode"), 
    CREATIVE("Creative Mode"), 
    ADVENTURE("Adventure Mode"), 
    SPECTATOR("Spectator Mode");
    
    private final String text;
    
    private GameMode(final String text) {
        this.text = text;
    }
    
    public String text() {
        return this.text;
    }
    
    public static GameMode getById(final int id) {
        return switch (id) {
            case -1 -> GameMode.NOT_SET;
            case 1 -> GameMode.CREATIVE;
            case 2 -> GameMode.ADVENTURE;
            case 3 -> GameMode.SPECTATOR;
            default -> GameMode.SURVIVAL;
        };
    }
}
