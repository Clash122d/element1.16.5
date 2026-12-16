// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.vector;

import org.bukkit.block.BlockFace;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public class VectorUtils
{
    public static Vector getClosestPointOnLine(final Vector point, final Vector startPoint, final Vector endPoint) {
        final Vector segmentDir = endPoint.clone().subtract(startPoint);
        final Vector pointDir = point.clone().subtract(startPoint);
        final double projectedLength = pointDir.dot(segmentDir) / segmentDir.length();
        if (projectedLength < 0.0 || projectedLength > segmentDir.length()) {
            return null;
        }
        return startPoint.clone().add(segmentDir.clone().normalize().multiply(projectedLength));
    }
    
    public static Vector rotateVector(final Vector v, final double angleX, final double angleY, final double angleZ) {
        rotateAroundAxisX(v, angleX);
        rotateAroundAxisY(v, angleY);
        rotateAroundAxisZ(v, angleZ);
        return v;
    }
    
    public static Vector rotateAroundAxisX(final Vector v, final double angle) {
        final double cos = Math.cos(angle);
        final double sin = Math.sin(angle);
        final double y = v.getY() * cos - v.getZ() * sin;
        final double z = v.getY() * sin + v.getZ() * cos;
        return v.setY(y).setZ(z);
    }
    
    public static Vector rotateAroundAxisY(final Vector v, final double angle) {
        final double cos = Math.cos(angle);
        final double sin = Math.sin(angle);
        final double x = v.getX() * cos + v.getZ() * sin;
        final double z = v.getX() * -sin + v.getZ() * cos;
        return v.setX(x).setZ(z);
    }
    
    public static Vector rotateAroundAxisZ(final Vector v, final double angle) {
        final double cos = Math.cos(angle);
        final double sin = Math.sin(angle);
        final double x = v.getX() * cos - v.getY() * sin;
        final double y = v.getX() * sin + v.getY() * cos;
        return v.setX(x).setY(y);
    }
    
    public static Vector rotateVector(final Vector v, final Location location) {
        return rotateVector(v, location.getYaw(), location.getPitch());
    }
    
    public static Vector rotateVector(final Vector v, final float yawDegrees, final float pitchDegrees) {
        final double yaw = Math.toRadians(-1.0f * (yawDegrees + 90.0f));
        final double pitch = Math.toRadians(-pitchDegrees);
        final double cosYaw = Math.cos(yaw);
        final double cosPitch = Math.cos(pitch);
        final double sinYaw = Math.sin(yaw);
        final double sinPitch = Math.sin(pitch);
        double initialX = v.getX();
        final double initialY = v.getY();
        double x = initialX * cosPitch - initialY * sinPitch;
        final double y = initialX * sinPitch + initialY * cosPitch;
        final double initialZ = v.getZ();
        initialX = x;
        final double z = initialZ * cosYaw - initialX * sinYaw;
        x = initialZ * sinYaw + initialX * cosYaw;
        return new Vector(x, y, z);
    }
    
    public static double angleToXAxis(final Vector vector) {
        return Math.atan2(vector.getX(), vector.getY());
    }
    
    public static Vector directional(final float pitch, final float yaw) {
        final Vector vector = new Vector();
        vector.setY(-Math.sin(Math.toRadians(pitch)));
        final double xz = Math.cos(Math.toRadians(pitch));
        vector.setX(-xz * Math.sin(Math.toRadians(yaw)));
        vector.setZ(xz * Math.cos(Math.toRadians(yaw)));
        return vector;
    }
    
    public static void rotateLocationToFace(final Location center, final BlockFace blockFace) {
        switch (blockFace) {
            case NORTH: {
                center.setYaw(180.0f);
                center.setPitch(0.0f);
                break;
            }
            case EAST: {
                center.setYaw(-90.0f);
                center.setPitch(0.0f);
                break;
            }
            case SOUTH: {
                center.setYaw(0.0f);
                center.setPitch(0.0f);
                break;
            }
            case WEST: {
                center.setYaw(90.0f);
                center.setPitch(0.0f);
                break;
            }
            case UP: {
                center.setYaw(180.0f);
                center.setPitch(-90.0f);
                break;
            }
            case DOWN: {
                center.setYaw(180.0f);
                center.setPitch(90.0f);
                break;
            }
        }
    }
}
