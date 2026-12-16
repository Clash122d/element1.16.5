// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.connector.containers;

import java.awt.Color;
import com.sekwah.advancedportals.core.serializeddata.Vector;
import java.util.UUID;

public interface PlayerContainer extends EntityContainer, HasPermission
{
    UUID getUUID();
    
    void sendMessage(final String p0);
    
    void sendActionBar(final String p0);
    
    void giveItem(final String p0, final String p1, final String... p2);
    
    boolean sendPacket(final String p0, final byte[] p1);
    
    void playSound(final String p0, final float p1, final float p2);
    
    ServerContainer getServer();
    
    GameMode getGameMode();
    
    default void drawLine(final Vector start, final Vector end, final Color color, final float particleDensity) {
        Vector direction = end.subtract(start);
        final double length = direction.length();
        if (length == 0.0) {
            return;
        }
        direction = direction.normalize();
        for (double i = 0.0; i <= length; i += particleDensity) {
            final Vector pos = start.add(direction.multiply(i));
            this.spawnColoredDust(pos, 1, color);
        }
    }
    
    default void spawnColoredDust(final Vector pos, final int count, final Color color) {
        this.spawnColoredDust(pos, 0.0, 0.0, 0.0, count, color);
    }
    
    void spawnColoredDust(final Vector p0, final double p1, final double p2, final double p3, final int p4, final Color p5);
}
