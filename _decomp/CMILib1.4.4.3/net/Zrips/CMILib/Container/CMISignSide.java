// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import org.bukkit.block.BlockFace;
import org.bukkit.Location;
import org.bukkit.block.Block;

public enum CMISignSide
{
    FRONT, 
    BACK;
    
    public static CMISignSide getSignSide(final Block sign, final Location fromLoc) {
        float playerAngle = (float)Math.toDegrees(Math.atan2(fromLoc.getX() - sign.getX() - 0.5, fromLoc.getZ() - sign.getZ() - 0.5));
        playerAngle = ((playerAngle < 0.0f) ? (playerAngle + 360.0f) : playerAngle);
        final BlockFace facing = new CMIBlock(sign).getFacing();
        final double blockAngle = Math.toDegrees(Math.atan2(facing.getModX(), facing.getModZ()));
        final double phi = Math.abs(blockAngle - playerAngle) % 360.0;
        return (((phi > 180.0) ? (360.0 - phi) : phi) < 90.0) ? CMISignSide.FRONT : CMISignSide.BACK;
    }
}
