// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.util;

import com.sekwah.advancedportals.core.serializeddata.Vector;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;

public class PlayerUtils
{
    public static void throwPlayerBack(final PlayerContainer player, final double strength) {
        final Vector playerLoc = player.getLoc().getDirection();
        player.setVelocity(playerLoc.setY(0.0).normalize().multiply(-1.0).setY(0.5).multiply(strength));
    }
}
