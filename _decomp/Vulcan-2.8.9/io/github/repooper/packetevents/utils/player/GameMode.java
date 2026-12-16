// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.player;

public enum GameMode
{
    public static final GameMode SURVIVAL;
    public static final GameMode CREATIVE;
    public static final GameMode ADVENTURE;
    public static final GameMode SPECTATOR;
    
    private GameMode(final String name, final int ordinal) {
    }
    
    static {
        SURVIVAL = new GameMode("SURVIVAL", 0);
        CREATIVE = new GameMode("CREATIVE", 1);
        ADVENTURE = new GameMode("ADVENTURE", 2);
        SPECTATOR = new GameMode("SPECTATOR", 3);
    }
}
