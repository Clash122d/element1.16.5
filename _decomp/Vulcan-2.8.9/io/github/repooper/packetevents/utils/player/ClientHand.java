// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.player;

public enum ClientHand
{
    public static final ClientHand MAIN_HAND;
    public static final ClientHand OFF_HAND;
    
    private ClientHand(final String name, final int ordinal) {
    }
    
    static {
        MAIN_HAND = new ClientHand("MAIN_HAND", 0);
        OFF_HAND = new ClientHand("OFF_HAND", 1);
    }
}
