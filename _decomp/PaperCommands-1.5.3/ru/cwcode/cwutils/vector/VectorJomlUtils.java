// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.vector;

import org.joml.Vector2f;
import org.bukkit.util.Vector;
import org.bukkit.block.BlockFace;

public class VectorJomlUtils
{
    public static Vector2f flatter(final BlockFace facing, final Vector point) {
        switch (facing) {
            case NORTH: {
                return new Vector2f((float)point.getX(), (float)point.getY());
            }
            case EAST: {
                return new Vector2f((float)point.getZ(), (float)point.getY());
            }
            case SOUTH: {
                return new Vector2f((float)(-point.getX()) + 1.0f, (float)point.getY());
            }
            case WEST: {
                return new Vector2f((float)(-point.getZ()) + 1.0f, (float)point.getY());
            }
            case UP: {
                return new Vector2f((float)point.getX(), (float)point.getZ());
            }
            case DOWN: {
                return new Vector2f((float)point.getX(), (float)(-point.getZ()) + 1.0f);
            }
            default: {
                throw new IllegalStateException("BlockFace is not cartesian");
            }
        }
    }
}
