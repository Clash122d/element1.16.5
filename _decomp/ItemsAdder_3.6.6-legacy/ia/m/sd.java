// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.util.Vector;

public class sD
{
    public static double cos(final double a) {
        return Math.cos(a);
    }
    
    public static double sin(final double a) {
        return Math.sin(a);
    }
    
    public static double tan(final double a) {
        return Math.tan(a);
    }
    
    public static double j(final double a) {
        return Math.acos(a);
    }
    
    public static double k(final double a) {
        return Math.asin(a);
    }
    
    public static double l(final double a) {
        return Math.atan(a);
    }
    
    public static double toRadians(final double angdeg) {
        return Math.toRadians(angdeg);
    }
    
    public static double m(final double angrad) {
        return Math.toDegrees(angrad);
    }
    
    public static double d(double n, double n2) {
        if (n < 0.0) {
            n *= -1.0;
        }
        if (n2 < 0.0) {
            n2 *= -1.0;
        }
        if (n == 0.0 || n2 == 0.0) {
            return 0.0;
        }
        return l(n2 / n);
    }
    
    public static Vector a(Vector vector, double radians, double radians2) {
        radians = toRadians(radians);
        radians2 = toRadians(radians2);
        vector = a(vector, radians2);
        vector = b(vector, -radians);
        return vector;
    }
    
    public static Vector a(final Vector vector, final double n) {
        return vector.setY(cos(n) * vector.getY() - sin(n) * vector.getZ()).setZ(sin(n) * vector.getY() + cos(n) * vector.getZ());
    }
    
    public static Vector b(final Vector vector, final double n) {
        return vector.setX(cos(n) * vector.getX() + sin(n) * vector.getZ()).setZ(-sin(n) * vector.getX() + cos(n) * vector.getZ());
    }
    
    public static Vector c(final Vector vector, final double n) {
        return vector.setX(cos(n) * vector.getX() - sin(n) * vector.getY()).setY(sin(n) * vector.getX() + cos(n) * vector.getY());
    }
}
