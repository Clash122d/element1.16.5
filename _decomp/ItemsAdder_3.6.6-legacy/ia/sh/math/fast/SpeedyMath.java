// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.math.fast;

public final class SpeedyMath
{
    private SpeedyMath() {
        throw new AssertionError();
    }
    
    public static double cos(final double n) {
        return JafamaFastMath.cos(n);
    }
    
    public static double asin(final double n) {
        return JafamaFastMath.asin(n);
    }
    
    public static double acos(final double n) {
        return JafamaFastMath.acos(n);
    }
    
    public static double atan(final double n) {
        return JafamaFastMath.atan(n);
    }
    
    public static double atan2(final double n, final double n2) {
        return JafamaFastMath.atan2(n, n2);
    }
    
    public static double sinh(final double n) {
        return CommonsAccurateMath.sinh(n);
    }
    
    public static double cosh(final double n) {
        return CommonsAccurateMath.cosh(n);
    }
    
    public static double tanh(final double n) {
        return CommonsAccurateMath.tanh(n);
    }
    
    public static double hypot(final double n, final double n2) {
        return JafamaFastMath.hypot(n, n2);
    }
    
    public static double expm1(final double n) {
        return CommonsAccurateMath.expm1(n);
    }
}
