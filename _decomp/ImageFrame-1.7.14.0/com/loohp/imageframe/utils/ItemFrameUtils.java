// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils;

import org.bukkit.util.Vector;
import org.bukkit.Rotation;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.ItemFrame;

public class ItemFrameUtils
{
    public static boolean isOnWalls(final ItemFrame itemFrame) {
        final BlockFace blockFace = itemFrame.getAttachedFace();
        return !blockFace.equals((Object)BlockFace.DOWN) && !blockFace.equals((Object)BlockFace.UP);
    }
    
    public static boolean isOnCeiling(final ItemFrame itemFrame) {
        return itemFrame.getAttachedFace().equals((Object)BlockFace.UP);
    }
    
    public static Rotation getClosestMapRotation(float yaw) {
        for (yaw -= 180.0f; yaw < 0.0f; yaw += 360.0f) {}
        if (yaw >= 360.0f) {
            yaw %= 360.0f;
        }
        Rotation rotation = Rotation.NONE;
        float i = 0.0f;
        while (true) {
            final float remaining = yaw - i;
            if (remaining < 45.0f) {
                break;
            }
            rotation = rotation.rotateClockwise();
            i += 90.0f;
        }
        return rotation;
    }
    
    public static Vector getClosestCardinalDirection(final float yaw) {
        double rotation = (yaw - 90.0f) % 360.0f;
        if (rotation < 0.0) {
            rotation += 360.0;
        }
        double alignedYaw;
        if (0.0 <= rotation && rotation < 45.0) {
            alignedYaw = 90.0;
        }
        else if (45.0 <= rotation && rotation < 135.0) {
            alignedYaw = 180.0;
        }
        else if (135.0 <= rotation && rotation < 225.0) {
            alignedYaw = -90.0;
        }
        else if (225.0 <= rotation && rotation < 315.0) {
            alignedYaw = 0.0;
        }
        else if (315.0 <= rotation && rotation < 360.0) {
            alignedYaw = 90.0;
        }
        else {
            alignedYaw = 0.0;
        }
        return new Vector(-Math.sin(Math.toRadians(alignedYaw)), 0.0, Math.cos(Math.toRadians(alignedYaw)));
    }
}
