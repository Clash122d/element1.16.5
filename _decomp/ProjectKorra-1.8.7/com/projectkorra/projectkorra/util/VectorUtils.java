// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import lombok.Generated;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.util.Vector;
import org.bukkit.Location;

public final class VectorUtils
{
    public static final double DOUBLE_PI = 6.283185307179586;
    private static final double[][] ROTATION_90_DEGREES_MATRIX;
    
    public static List<Vector> createCircle(final Location loc, final double radius, final Vector direction) {
        return createCircle(loc, radius, 4.5, direction);
    }
    
    public static List<Vector> createCircle(final Location loc, final double radius, final double angleIncrement, final Vector direction) {
        return createCircle(loc, radius, angleIncrement, direction, false);
    }
    
    public static List<Vector> createCircle(final Location loc, final double radius, final double angleIncrement, final Vector direction, final boolean single) {
        return createCircle(loc, radius, angleIncrement, direction, single, new CircleHandler() {
            @Override
            public double onRadius(final double radius) {
                return radius;
            }
            
            @Override
            public Location onLocation(final Location location) {
                return location;
            }
            
            @Override
            public double onIncrement(final double currentValue, final double increment) {
                return currentValue + increment;
            }
        });
    }
    
    public static List<Vector> createCircle(final Location loc, final double radius, final double angleIncrement, final Vector direction, final boolean single, final CircleHandler circleHandler) {
        double tmpRadius = radius;
        final double increment = Math.toRadians(angleIncrement);
        Location circleDirection = loc.clone().setDirection(direction);
        final Vector dir = circleDirection.getDirection();
        final List<Vector> vectors = new ArrayList<Vector>();
        for (double t = 0.0; t <= 6.283185307179586 + increment; t = circleHandler.onIncrement(t, increment)) {
            tmpRadius = circleHandler.onRadius(tmpRadius);
            circleDirection = circleHandler.onLocation(circleDirection);
            final Vector p = new Vector(-dir.getZ(), dir.getY(), dir.getX());
            final Vector c = p.crossProduct(dir).clone();
            if (single) {
                vectors.add(createVectorInCircle(c, dir, t, circleDirection, tmpRadius));
            }
            else {
                final double offset = 6.283185307179586;
                final double angleFirst = t + offset;
                vectors.add(createVectorInCircle(c, dir, angleFirst, circleDirection, tmpRadius));
                final double angleSecond = 6.283185307179586 - (t + offset);
                vectors.add(createVectorInCircle(c, dir, angleSecond, circleDirection, tmpRadius));
            }
        }
        return vectors;
    }
    
    public static Vector createVectorInCircle(final Vector c, final Vector dir, final double angle, final Location loc, final double radius) {
        final Vector v = rotateAroundAxis(c.clone(), dir, angle).normalize().multiply(radius);
        final Location locP = loc.clone().add(v);
        return new Vector(locP.getX(), locP.getY(), locP.getZ());
    }
    
    public static Vector rotateAroundAxis(final Vector original, final Vector axis, final double angle) {
        return rotateAroundNonUnitAxis(original, isNormalized(axis) ? axis : axis.clone().normalize(), angle);
    }
    
    public static Vector rotateAroundNonUnitAxis(final Vector original, final Vector axis, final double angle) {
        final double x = original.getX();
        final double y = original.getY();
        final double z = original.getZ();
        final double x2 = axis.getX();
        final double y2 = axis.getY();
        final double z2 = axis.getZ();
        final double cosTheta = Math.cos(angle);
        final double sinTheta = Math.sin(angle);
        final double dotProduct = original.dot(axis);
        final double xPrime = x2 * dotProduct * (1.0 - cosTheta) + x * cosTheta + (-z2 * y + y2 * z) * sinTheta;
        final double yPrime = y2 * dotProduct * (1.0 - cosTheta) + y * cosTheta + (z2 * x - x2 * z) * sinTheta;
        final double zPrime = z2 * dotProduct * (1.0 - cosTheta) + z * cosTheta + (-y2 * x + x2 * y) * sinTheta;
        return original.setX(xPrime).setY(yPrime).setZ(zPrime);
    }
    
    public static boolean isNormalized(final Vector original) {
        return Math.abs(original.lengthSquared() - 1.0) < Vector.getEpsilon();
    }
    
    public static Vector rotateVector90(final Vector original) {
        final double newX = original.getX() * VectorUtils.ROTATION_90_DEGREES_MATRIX[0][0] + original.getZ() * VectorUtils.ROTATION_90_DEGREES_MATRIX[0][1];
        final double newY = original.getX() * VectorUtils.ROTATION_90_DEGREES_MATRIX[1][0] + original.getZ() * VectorUtils.ROTATION_90_DEGREES_MATRIX[1][1];
        return new Vector(newX, original.getY(), newY);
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
    
    public static List<Vector> createSphere(final double radius, final double ringsDensityRatio, final double densityRatio) {
        final List<Vector> result = new ArrayList<Vector>();
        for (double phi = 0.0; phi <= 3.141592653589793; phi += 3.141592653589793 * ringsDensityRatio) {
            for (double theta = 0.0; theta <= 6.283185307179586; theta += 3.141592653589793 * densityRatio) {
                final double x = radius * Math.cos(theta) * Math.sin(phi);
                final double y = radius * Math.cos(phi) + 1.5;
                final double z = radius * Math.sin(theta) * Math.sin(phi);
                result.add(new Vector(x, y, z));
            }
        }
        return result;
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
    
    @Generated
    private VectorUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        ROTATION_90_DEGREES_MATRIX = new double[][] { { 0.0, -1.0 }, { 1.0, 0.0 } };
    }
    
    public interface CircleHandler
    {
        double onRadius(final double radius);
        
        Location onLocation(final Location location);
        
        double onIncrement(final double currentValue, final double increment);
    }
}
