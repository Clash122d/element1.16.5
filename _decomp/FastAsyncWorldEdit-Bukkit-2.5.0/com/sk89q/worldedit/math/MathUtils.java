// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math;

public final class MathUtils
{
    public static final double SAFE_MIN = Double.MIN_NORMAL;
    
    private MathUtils() {
    }
    
    public static int divisorMod(final int a, final int n) {
        return (int)(a - n * Math.floor(Math.floor(a) / n));
    }
    
    public static double dCos(final double degrees) {
        int dInt = (int)degrees;
        if (degrees == dInt && dInt % 90 == 0) {
            dInt %= 360;
            if (dInt < 0) {
                dInt += 360;
            }
            switch (dInt) {
                case 0: {
                    return 1.0;
                }
                case 90: {
                    return 0.0;
                }
                case 180: {
                    return -1.0;
                }
                case 270: {
                    return 0.0;
                }
            }
        }
        return Math.cos(Math.toRadians(degrees));
    }
    
    public static double dSin(final double degrees) {
        int dInt = (int)degrees;
        if (degrees == dInt && dInt % 90 == 0) {
            dInt %= 360;
            if (dInt < 0) {
                dInt += 360;
            }
            switch (dInt) {
                case 0: {
                    return 0.0;
                }
                case 90: {
                    return 1.0;
                }
                case 180: {
                    return 0.0;
                }
                case 270: {
                    return -1.0;
                }
            }
        }
        return Math.sin(Math.toRadians(degrees));
    }
    
    public static double roundHalfUp(final double value) {
        return Math.signum(value) * Math.round(Math.abs(value));
    }
}
