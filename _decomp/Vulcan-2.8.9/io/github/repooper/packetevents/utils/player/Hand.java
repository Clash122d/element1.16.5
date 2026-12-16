// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.player;

public enum Hand
{
    public static final Hand MAIN_HAND;
    public static final Hand OFF_HAND;
    
    private Hand(final String name, final int ordinal) {
    }
    
    static {
        MAIN_HAND = new Hand("MAIN_HAND", 0);
        OFF_HAND = new Hand("OFF_HAND", 1);
    }
}
