// 
// Decompiled by Procyon v0.6.0
// 

package net.royawesome.jlibnoise;

import java.awt.Color;

public class MathHelper
{
    public static final double DBL_EPSILON;
    public static final float FLT_EPSILON;
    public static final double PI = 3.141592653589793;
    public static final double SQUARED_PI = 9.869604401089358;
    public static final double HALF_PI = 1.5707963267948966;
    public static final double QUARTER_PI = 0.7853981633974483;
    public static final double TWO_PI = 6.283185307179586;
    public static final double THREE_PI_HALVES = 4.71238898038469;
    public static final double DEGTORAD = 0.017453292519943295;
    public static final double RADTODEG = 57.29577951308232;
    public static final double SQRTOFTWO;
    public static final double HALF_SQRTOFTWO;
    private static final double sin_a = -0.4052847345693511;
    private static final double sin_b = 1.2732395447351628;
    private static final double sin_p = 0.225;
    private static final double asin_a = -0.048129527683101345;
    private static final double asin_b = -0.3438359939479152;
    private static final double asin_c = 0.9627618484259132;
    private static final double asin_d = 1.0013894086010704;
    private static final double atan_a = 0.280872;
    
    public static double lengthSquared(final double... values) {
        double rval = 0.0;
        for (final double value : values) {
            rval += value * value;
        }
        return rval;
    }
    
    public static double length(final double... values) {
        return Math.sqrt(lengthSquared(values));
    }
    
    public static float getAngleDifference(final float angle1, final float angle2) {
        return Math.abs(wrapAngle(angle1 - angle2));
    }
    
    public static double getRadianDifference(final double radian1, final double radian2) {
        return Math.abs(wrapRadian(radian1 - radian2));
    }
    
    public static float wrapAngle(float angle) {
        angle %= 360.0f;
        if (angle <= -180.0f) {
            return angle + 360.0f;
        }
        if (angle > 180.0f) {
            return angle - 360.0f;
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
    
    public static double wrapRadian(double radian) {
        radian %= 6.283185307179586;
        if (radian <= -3.141592653589793) {
            return radian + 6.283185307179586;
        }
        if (radian > 3.141592653589793) {
            return radian - 6.283185307179586;
        }
        return radian;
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
    
    public static int lerp(final int a, final int b, final double percent) {
        return (int)((1.0 - percent) * a + percent * b);
    }
    
    public static Color lerp(final Color a, final Color b, final double percent) {
        final int red = lerp(a.getRed(), b.getRed(), percent);
        final int blue = lerp(a.getBlue(), b.getBlue(), percent);
        final int green = lerp(a.getGreen(), b.getGreen(), percent);
        final int alpha = lerp(a.getAlpha(), b.getAlpha(), percent);
        return new Color(red, green, blue, alpha);
    }
    
    public static Color blend(final Color a, final Color b) {
        final int red = lerp(a.getRed(), b.getRed(), a.getAlpha() / 255.0);
        final int blue = lerp(a.getBlue(), b.getBlue(), a.getAlpha() / 255.0);
        final int green = lerp(a.getGreen(), b.getGreen(), a.getAlpha() / 255.0);
        final int alpha = lerp(a.getAlpha(), b.getAlpha(), a.getAlpha() / 255.0);
        return new Color(red, green, blue, alpha);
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
    
    public static final double cos(final double x) {
        return sin(x + ((x > 1.5707963267948966) ? -4.71238898038469 : 1.5707963267948966));
    }
    
    public static final double sin(double x) {
        x = -0.4052847345693511 * x * Math.abs(x) + 1.2732395447351628 * x;
        return 0.225 * (x * Math.abs(x) - x) + x;
    }
    
    public static final double tan(final double x) {
        return sin(x) / cos(x);
    }
    
    public static final double asin(final double x) {
        return x * (Math.abs(x) * (Math.abs(x) * -0.048129527683101345 - 0.3438359939479152) + 0.9627618484259132) + Math.signum(x) * (1.0013894086010704 - Math.sqrt(1.0 - x * x));
    }
    
    public static final double acos(final double x) {
        return 1.5707963267948966 - asin(x);
    }
    
    public static final double atan(final double x) {
        return (Math.abs(x) < 1.0) ? (x / (1.0 + 0.280872 * x * x)) : (Math.signum(x) * 1.5707963267948966 - x / (x * x + 0.280872));
    }
    
    public static final double inverseSqrt(double x) {
        final double xhalves = 0.5 * x;
        x = Double.longBitsToDouble(6910469410427058090L - (Double.doubleToRawLongBits(x) >> 1));
        return x * (1.5 - xhalves * x * x);
    }
    
    public static final double sqrt(final double x) {
        return x * inverseSqrt(x);
    }
    
    public static int floor(final double x) {
        final int y = (int)x;
        if (x < y) {
            return y - 1;
        }
        return y;
    }
    
    public static int floor(final float x) {
        final int y = (int)x;
        if (x < y) {
            return y - 1;
        }
        return y;
    }
    
    public static byte max(final byte value1, final byte value2) {
        return (value1 > value2) ? value1 : value2;
    }
    
    public static int roundUpPow2(int x) {
        if (x <= 0) {
            return 1;
        }
        if (x > 1073741824) {
            throw new IllegalArgumentException("Rounding " + x + " to the next highest power of two would exceed the int range");
        }
        x = (--x | x >> 1);
        x |= x >> 2;
        x |= x >> 4;
        x |= x >> 8;
        x |= x >> 16;
        return ++x;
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
    
    static {
        DBL_EPSILON = Double.longBitsToDouble(4372995238176751616L);
        FLT_EPSILON = Float.intBitsToFloat(872415232);
        SQRTOFTWO = Math.sqrt(2.0);
        HALF_SQRTOFTWO = 0.5 * MathHelper.SQRTOFTWO;
    }
}
