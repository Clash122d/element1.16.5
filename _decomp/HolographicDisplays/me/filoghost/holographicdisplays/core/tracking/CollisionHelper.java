// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tracking;

import me.filoghost.holographicdisplays.common.PositionCoordinates;
import org.bukkit.Location;

public class CollisionHelper
{
    private static final double PLAYER_WIDTH_RADIUS = 0.3;
    private static final double PLAYER_HEIGHT_RADIUS = 0.9;
    private static final double ITEM_WIDTH_RADIUS = 0.125;
    private static final double ITEM_HEIGHT_RADIUS = 0.125;
    private static final double PLAYER_GROW_WIDTH = 1.0;
    private static final double PLAYER_GROW_HEIGHT = 0.5;
    private static final double REQUIRED_DISTANCE_X = 1.425;
    private static final double REQUIRED_DISTANCE_Z = 1.425;
    private static final double REQUIRED_DISTANCE_Y = 1.525;
    
    public static boolean isInPickupRange(final Location playerLocation, final PositionCoordinates itemPosition) {
        final double playerCenterY = playerLocation.getY() + 0.9;
        final double itemCenterY = itemPosition.getY() + 0.125;
        final double xDiff = Math.abs(playerLocation.getX() - itemPosition.getX());
        final double zDiff = Math.abs(playerLocation.getZ() - itemPosition.getZ());
        final double yDiff = Math.abs(playerCenterY - itemCenterY);
        return xDiff <= 1.425 && yDiff <= 1.525 && zDiff <= 1.425;
    }
}
