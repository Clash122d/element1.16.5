// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math;

import java.security.SecureRandom;
import com.flowpowered.math.vector.VectorNd;
import com.flowpowered.math.vector.VectorNf;
import com.flowpowered.math.vector.Vector4d;
import com.flowpowered.math.vector.Vector4f;
import com.flowpowered.math.imaginary.Quaterniond;
import com.flowpowered.math.imaginary.Quaternionf;
import java.awt.Color;
import com.flowpowered.math.vector.Vector2d;
import com.flowpowered.math.vector.Vector2f;
import com.flowpowered.math.vector.Vector3d;
import com.flowpowered.math.vector.Vector3f;
import java.util.Random;

public class GenericMath
{
    public static final double DBL_EPSILON;
    public static final float FLT_EPSILON;
    private static final ThreadLocal<Random> THREAD_LOCAL_RANDOM;
    
    private GenericMath() {
    }
    
    public static float getDegreeDifference(final float angle1, final float angle2) {
        return Math.abs(wrapAngleDeg(angle1 - angle2));
    }
    
    public static double getRadianDifference(final double radian1, final double radian2) {
        return Math.abs(wrapAngleRad(radian1 - radian2));
    }
    
    public static float wrapAngleDeg(float angle) {
        angle %= 360.0f;
        if (angle <= -180.0f) {
            return angle + 360.0f;
        }
        if (angle > 180.0f) {
            return angle - 360.0f;
        }
        return angle;
    }
    
    public static double wrapAngleRad(double angle) {
        angle %= 6.283185307179586;
        if (angle <= -3.141592653589793) {
            return angle + 6.283185307179586;
        }
        if (angle > 3.141592653589793) {
            return angle - 6.283185307179586;
        }
        return angle;
    }
    
    public static float wrapAnglePitchDeg(float angle) {
        angle = wrapAngleDeg(angle);
        if (angle < -90.0f) {
            return -90.0f;
        }
        if (angle > 90.0f) {
            return 90.0f;
        }
        return angle;
    }
    
    public static byte wrapByte(int value) {
        value %= 256;
        if (value < 0) {
            value += 256;
        }
        return (byte)value;
    }
    
    public static double round(final double input, final int decimals) {
        final double p = Math.pow(10.0, decimals);
        return Math.round(input * p) / p;
    }
    
    public static double lerp(final double a, final double b, final double percent) {
        return (1.0 - percent) * a + percent * b;
    }
    
    public static float lerp(final float a, final float b, final float percent) {
        return (1.0f - percent) * a + percent * b;
    }
    
    public static int lerp(final int a, final int b, final int percent) {
        return (1 - percent) * a + percent * b;
    }
    
    public static Vector3f lerp(final Vector3f a, final Vector3f b, final float percent) {
        return a.mul(1.0f - percent).add(b.mul(percent));
    }
    
    public static Vector3d lerp(final Vector3d a, final Vector3d b, final double percent) {
        return a.mul(1.0 - percent).add(b.mul(percent));
    }
    
    public static Vector2f lerp(final Vector2f a, final Vector2f b, final float percent) {
        return a.mul(1.0f - percent).add(b.mul(percent));
    }
    
    public static Vector2d lerp(final Vector2d a, final Vector2d b, final double percent) {
        return a.mul(1.0 - percent).add(b.mul(percent));
    }
    
    public static double lerp(final double x, final double x1, final double x2, final double q0, final double q1) {
        return (x2 - x) / (x2 - x1) * q0 + (x - x1) / (x2 - x1) * q1;
    }
    
    public static Color lerp(final Color a, final Color b, final float percent) {
        final int red = (int)lerp((float)a.getRed(), (float)b.getRed(), percent);
        final int blue = (int)lerp((float)a.getBlue(), (float)b.getBlue(), percent);
        final int green = (int)lerp((float)a.getGreen(), (float)b.getGreen(), percent);
        final int alpha = (int)lerp((float)a.getAlpha(), (float)b.getAlpha(), percent);
        return new Color(red, green, blue, alpha);
    }
    
    public static Quaternionf slerp(final Quaternionf a, final Quaternionf b, final float percent) {
        float cosineTheta = a.dot(b);
        float inverted;
        if (cosineTheta < 0.0f) {
            cosineTheta = -cosineTheta;
            inverted = -1.0f;
        }
        else {
            inverted = 1.0f;
        }
        if (1.0f - cosineTheta < GenericMath.FLT_EPSILON) {
            return a.mul(1.0f - percent).add(b.mul(percent * inverted));
        }
        final float theta = (float)TrigMath.acos(cosineTheta);
        final float sineTheta = TrigMath.sin(theta);
        final float coefficient1 = TrigMath.sin((1.0f - percent) * theta) / sineTheta;
        final float coefficient2 = TrigMath.sin(percent * theta) / sineTheta * inverted;
        return a.mul(coefficient1).add(b.mul(coefficient2));
    }
    
    public static Quaterniond slerp(final Quaterniond a, final Quaterniond b, final double percent) {
        double cosineTheta = a.dot(b);
        double inverted;
        if (cosineTheta < 0.0) {
            cosineTheta = -cosineTheta;
            inverted = -1.0;
        }
        else {
            inverted = 1.0;
        }
        if (1.0 - cosineTheta < GenericMath.DBL_EPSILON) {
            return a.mul(1.0 - percent).add(b.mul(percent * inverted));
        }
        final double theta = TrigMath.acos(cosineTheta);
        final double sineTheta = TrigMath.sin(theta);
        final double coefficient1 = TrigMath.sin((1.0 - percent) * theta) / sineTheta;
        final double coefficient2 = TrigMath.sin(percent * theta) / sineTheta * inverted;
        return a.mul(coefficient1).add(b.mul(coefficient2));
    }
    
    public static Quaternionf lerp(final Quaternionf a, final Quaternionf b, final float percent) {
        return a.mul(1.0f - percent).add(b.mul(percent));
    }
    
    public static Quaterniond lerp(final Quaterniond a, final Quaterniond b, final double percent) {
        return a.mul(1.0 - percent).add(b.mul(percent));
    }
    
    public static double biLerp(final double x, final double y, final double q00, final double q01, final double q10, final double q11, final double x1, final double x2, final double y1, final double y2) {
        final double q12 = lerp(x, x1, x2, q00, q10);
        final double q13 = lerp(x, x1, x2, q01, q11);
        return lerp(y, y1, y2, q12, q13);
    }
    
    public static double triLerp(final double x, final double y, final double z, final double q000, final double q001, final double q010, final double q011, final double q100, final double q101, final double q110, final double q111, final double x1, final double x2, final double y1, final double y2, final double z1, final double z2) {
        final double q112 = lerp(x, x1, x2, q000, q100);
        final double q113 = lerp(x, x1, x2, q010, q110);
        final double q114 = lerp(x, x1, x2, q001, q101);
        final double q115 = lerp(x, x1, x2, q011, q111);
        final double q116 = lerp(y, y1, y2, q112, q114);
        final double q117 = lerp(y, y1, y2, q113, q115);
        return lerp(z, z1, z2, q116, q117);
    }
    
    public static Color blend(final Color a, final Color b) {
        return lerp(a, b, a.getAlpha() / 255.0f);
    }
    
    public static double clamp(final double value, final double low, final double high) {
        if (value < low) {
            return low;
        }
        if (value > high) {
            return high;
        }
        return value;
    }
    
    public static int clamp(final int value, final int low, final int high) {
        if (value < low) {
            return low;
        }
        if (value > high) {
            return high;
        }
        return value;
    }
    
    public static double inverseSqrt(double a) {
        final double halfA = 0.5 * a;
        a = Double.longBitsToDouble(6910469410427058090L - (Double.doubleToRawLongBits(a) >> 1));
        return a * (1.5 - halfA * a * a);
    }
    
    public static double sqrt(final double a) {
        return a * inverseSqrt(a);
    }
    
    public static int floor(final double a) {
        final int y = (int)a;
        if (a < y) {
            return y - 1;
        }
        return y;
    }
    
    public static int floor(final float a) {
        final int y = (int)a;
        if (a < y) {
            return y - 1;
        }
        return y;
    }
    
    public static long floorl(final double a) {
        final long y = (long)a;
        if (a < y) {
            return y - 1L;
        }
        return y;
    }
    
    public static long floorl(final float a) {
        final long y = (long)a;
        if (a < y) {
            return y - 1L;
        }
        return y;
    }
    
    public static byte max(final byte value1, final byte value2) {
        return (value1 > value2) ? value1 : value2;
    }
    
    public static int roundUpPow2(int a) {
        if (a <= 0) {
            return 1;
        }
        if (a > 1073741824) {
            throw new IllegalArgumentException("Rounding " + a + " to the next highest power of two would exceed the int range");
        }
        a = (--a | a >> 1);
        a |= a >> 2;
        a |= a >> 4;
        a |= a >> 8;
        a |= a >> 16;
        return ++a;
    }
    
    public static long roundUpPow2(long a) {
        if (a <= 0L) {
            return 1L;
        }
        if (a > 4611686018427387904L) {
            throw new IllegalArgumentException("Rounding " + a + " to the next highest power of two would exceed the int range");
        }
        --a;
        a |= a >> 1;
        a |= a >> 2;
        a |= a >> 4;
        a |= a >> 8;
        a |= a >> 16;
        a |= a >> 32;
        ++a;
        return a;
    }
    
    public static Float castFloat(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof Number) {
            return ((Number)o).floatValue();
        }
        try {
            return Float.valueOf(o.toString());
        }
        catch (final NumberFormatException e) {
            return null;
        }
    }
    
    public static Byte castByte(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof Number) {
            return ((Number)o).byteValue();
        }
        try {
            return Byte.valueOf(o.toString());
        }
        catch (final NumberFormatException e) {
            return null;
        }
    }
    
    public static Short castShort(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof Number) {
            return ((Number)o).shortValue();
        }
        try {
            return Short.valueOf(o.toString());
        }
        catch (final NumberFormatException e) {
            return null;
        }
    }
    
    public static Integer castInt(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof Number) {
            return ((Number)o).intValue();
        }
        try {
            return Integer.valueOf(o.toString());
        }
        catch (final NumberFormatException e) {
            return null;
        }
    }
    
    public static Double castDouble(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof Number) {
            return ((Number)o).doubleValue();
        }
        try {
            return Double.valueOf(o.toString());
        }
        catch (final NumberFormatException e) {
            return null;
        }
    }
    
    public static Long castLong(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof Number) {
            return ((Number)o).longValue();
        }
        try {
            return Long.valueOf(o.toString());
        }
        catch (final NumberFormatException e) {
            return null;
        }
    }
    
    public static Boolean castBoolean(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof Boolean) {
            return (Boolean)o;
        }
        if (o instanceof String) {
            try {
                return Boolean.parseBoolean((String)o);
            }
            catch (final IllegalArgumentException e) {
                return null;
            }
        }
        return null;
    }
    
    public static int mean(final int... values) {
        int sum = 0;
        for (final int v : values) {
            sum += v;
        }
        return sum / values.length;
    }
    
    public static double mean(final double... values) {
        double sum = 0.0;
        for (final double v : values) {
            sum += v;
        }
        return sum / values.length;
    }
    
    public static String decToHex(final int dec, final int minDigits) {
        String ret;
        for (ret = Integer.toHexString(dec); ret.length() < minDigits; ret = '0' + ret) {}
        return ret;
    }
    
    public static int mod(final int a, final int div) {
        final int remainder = a % div;
        return (remainder < 0) ? (remainder + div) : remainder;
    }
    
    public static float mod(final float a, final float div) {
        final float remainder = a % div;
        return (remainder < 0.0f) ? (remainder + div) : remainder;
    }
    
    public static double mod(final double a, final double div) {
        final double remainder = a % div;
        return (remainder < 0.0) ? (remainder + div) : remainder;
    }
    
    public static Random getRandom() {
        return GenericMath.THREAD_LOCAL_RANDOM.get();
    }
    
    public static boolean isPowerOfTwo(final int num) {
        return num > 0 && (num & num - 1) == 0x0;
    }
    
    public static int multiplyToShift(final int a) {
        if (a < 1) {
            throw new IllegalArgumentException("Multiplicand must be at least 1");
        }
        final int shift = 31 - Integer.numberOfLeadingZeros(a);
        if (1 << shift != a) {
            throw new IllegalArgumentException("Multiplicand must be a power of 2");
        }
        return shift;
    }
    
    public static Vector2f normalizeSafe(final Vector2f v) {
        try {
            return v.normalize();
        }
        catch (final ArithmeticException ex) {
            return Vector2f.ZERO;
        }
    }
    
    public static Vector2d normalizeSafe(final Vector2d v) {
        try {
            return v.normalize();
        }
        catch (final ArithmeticException ex) {
            return Vector2d.ZERO;
        }
    }
    
    public static Vector3f normalizeSafe(final Vector3f v) {
        try {
            return v.normalize();
        }
        catch (final ArithmeticException ex) {
            return Vector3f.ZERO;
        }
    }
    
    public static Vector3d normalizeSafe(final Vector3d v) {
        try {
            return v.normalize();
        }
        catch (final ArithmeticException ex) {
            return Vector3d.ZERO;
        }
    }
    
    public static Vector4f normalizeSafe(final Vector4f v) {
        try {
            return v.normalize();
        }
        catch (final ArithmeticException ex) {
            return Vector4f.ZERO;
        }
    }
    
    public static Vector4d normalizeSafe(final Vector4d v) {
        try {
            return v.normalize();
        }
        catch (final ArithmeticException ex) {
            return Vector4d.ZERO;
        }
    }
    
    public static VectorNf normalizeSafe(final VectorNf v) {
        try {
            return v.normalize();
        }
        catch (final ArithmeticException ex) {
            return new VectorNf(v.size());
        }
    }
    
    public static VectorNd normalizeSafe(final VectorNd v) {
        try {
            return v.normalize();
        }
        catch (final ArithmeticException ex) {
            return new VectorNd(v.size());
        }
    }
    
    static {
        DBL_EPSILON = Double.longBitsToDouble(4372995238176751616L);
        FLT_EPSILON = Float.intBitsToFloat(872415232);
        THREAD_LOCAL_RANDOM = new ThreadLocal<Random>() {
            private final Random random = new SecureRandom();
            
            @Override
            protected Random initialValue() {
                synchronized (this.random) {
                    return new Random(this.random.nextLong());
                }
            }
        };
    }
}
