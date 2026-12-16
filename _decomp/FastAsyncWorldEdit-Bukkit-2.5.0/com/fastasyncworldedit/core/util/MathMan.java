// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

public class MathMan
{
    public static int usqrt(final int a) {
        if (a < 65536) {
            return CachedMathMan.usqrt(a);
        }
        return (int)Math.round(Math.sqrt(a));
    }
    
    public static float sinInexact(final double paramFloat) {
        return CachedMathMan.sinInexact(paramFloat);
    }
    
    public static float cosInexact(final double paramFloat) {
        return CachedMathMan.cosInexact(paramFloat);
    }
    
    public static int log2nlz(final int bits) {
        return 32 - Integer.numberOfLeadingZeros(bits);
    }
    
    public static int floorZero(final double d0) {
        final int i = (int)d0;
        return (d0 < i) ? (i - 1) : i;
    }
    
    public static double max(final double... values) {
        double max = Double.MIN_VALUE;
        for (final double d : values) {
            if (d > max) {
                max = d;
            }
        }
        return max;
    }
    
    public static int max(final int... values) {
        int max = Integer.MIN_VALUE;
        for (final int d : values) {
            if (d > max) {
                max = d;
            }
        }
        return max;
    }
    
    public static int min(final int... values) {
        return Math.min(Math.min(values[0], values[1]), values[2]);
    }
    
    public static double min(final double... values) {
        return Math.min(Math.min(values[0], values[1]), values[2]);
    }
    
    public static int ceilZero(final float floatNumber) {
        final int floor = (int)floatNumber;
        return (floatNumber > floor) ? (floor + 1) : floor;
    }
    
    public static int sqr(final int val) {
        return val * val;
    }
    
    public static int clamp(final int check, final int min, final int max) {
        return (check > max) ? max : Math.max(check, min);
    }
    
    public static float clamp(final float check, final float min, final float max) {
        return (check > max) ? max : Math.max(check, min);
    }
    
    public static double hypot(final double... pars) {
        double sum = 0.0;
        for (final double d : pars) {
            sum += Math.pow(d, 2.0);
        }
        return Math.sqrt(sum);
    }
    
    public static double hypot2(final double... pars) {
        double sum = 0.0;
        for (final double d : pars) {
            sum += Math.pow(d, 2.0);
        }
        return sum;
    }
    
    public static int wrap(final int value, final int min, final int max) {
        if (max < min) {
            return value;
        }
        if (min == max) {
            return min;
        }
        final int diff = max - min + 1;
        if (value < min) {
            return max - (min - value) % diff;
        }
        if (value > max) {
            return min + (value - min) % diff;
        }
        return value;
    }
    
    public static long inverseRound(final double val) {
        final long round = Math.round(val);
        return (long)(round + Math.signum(val - round));
    }
    
    public static int pair(final short x, final short y) {
        return x << 16 | (y & 0xFFFF);
    }
    
    public static short unpairX(final int hash) {
        return (short)(hash >> 16);
    }
    
    public static short unpairY(final int hash) {
        return (short)(hash & 0xFFFF);
    }
    
    public static short pairByte(final int a, final int b) {
        return (short)(a << 8 | (b & 0xFF));
    }
    
    public static byte unpairShortX(final short pair) {
        return (byte)(pair >> 8);
    }
    
    public static byte unpairShortY(final short pair) {
        return (byte)pair;
    }
    
    public static long pairInt(final int a, final int b) {
        return (long)a << 32 | ((long)b & 0xFFFFFFFFL);
    }
    
    public static long tripleWorldCoord(final int x, final int y, final int z) {
        return (y + 256 & 0xFFFF) + (((long)x & 0xFFFFFFL) << 16) + (((long)z & 0xFFFFFFL) << 40);
    }
    
    public static long untripleWorldCoordX(final long triple) {
        return (triple >> 16 & 0xFFFFFFL) << 38 >> 38;
    }
    
    public static long untripleWorldCoordY(final long triple) {
        return (triple & 0xFFFFL) - 256L;
    }
    
    public static long untripleWorldCoordZ(final long triple) {
        return (triple >> 40 & 0xFFFFFFL) << 38 >> 38;
    }
    
    public static int tripleBlockCoord(final int x, int y, final int z) {
        if (y < -2048 || y > 2047) {
            throw new UnsupportedOperationException("TripleBlockCoord Y value cannot be outside range -2048 <= y <= 2047");
        }
        y += 2048;
        return (x & 0xF) << 16 | (z & 0xF) << 12 | y;
    }
    
    public static char tripleBlockCoordChar(final int x, final int y, final int z) {
        return (char)((x & 0xF) << 16 | (z & 0xF) << 12 | y);
    }
    
    public static int untripleBlockCoordX(final int triple) {
        return triple >> 16 & 0xF;
    }
    
    public static int untripleBlockCoordY(final int triple) {
        return (triple & 0xFFF) - 2048;
    }
    
    public static int untripleBlockCoordZ(final int triple) {
        return triple >> 12 & 0xF;
    }
    
    public static int tripleSearchCoords(final int x, final int y, final int z) {
        if (x > 1023 || x < -1024 || y > 255 || y < -256 || z > 1023 || z < -1024) {
            throw new UnsupportedOperationException(String.format("Check range on x=%s, y=%s and z=%s!", x, y, z));
        }
        final int b1 = Math.abs(y) & 0xFF;
        final int b2 = x & 0xFF;
        final int b3 = z & 0xFF;
        final int x2 = (x >> 8 & 0x3) | ((x < 0) ? 4 : 0);
        final int z2 = (z >> 8 & 0x3) | ((z < 0) ? 4 : 0);
        final int y2 = (y < 0) ? 1 : 0;
        final int b4 = x2 + (z2 << 3) + (y2 << 6);
        return b1 | b4 << 8 | b2 << 15 | b3 << 23;
    }
    
    public static int pairSearchCoords(final int x, final int y) {
        final byte b1 = (byte)((x & 0xF) + ((y & 0xF) << 4));
        final byte b2 = (byte)(x >> 4 & 0xFF);
        final byte b3 = (byte)(y >> 4 & 0xFF);
        final int x2 = x >> 12 & 0xF;
        final int y2 = y >> 12 & 0xF;
        final byte b4 = (byte)((x2 & 0xF) + ((y2 & 0xF) << 4));
        return (b1 & 0xFF) + ((b2 & 0xFF) << 8) + ((b3 & 0xFF) << 16) + ((b4 & 0xFF) << 24);
    }
    
    public static int unpairSearchCoordsX(final int pair) {
        final int x1 = pair >> 24 & 0x7;
        final int x2 = pair >> 8 & 0xFF;
        final int x3 = pair & 0xF;
        return x3 + (x2 << 4) + (x1 << 12);
    }
    
    public static int unpairSearchCoordsY(final int pair) {
        final int y1 = (pair >> 24 & 0x7F) >> 3;
        final int y2 = pair >> 16 & 0xFF;
        final int y3 = (pair & 0xFF) >> 4;
        return y3 + (y2 << 4) + (y1 << 12);
    }
    
    public static long chunkXZ2Int(final int x, final int z) {
        return ((long)x & 0xFFFFFFFFL) | ((long)z & 0xFFFFFFFFL) << 32;
    }
    
    public static int unpairIntX(final long pair) {
        return (int)(pair >> 32);
    }
    
    public static int unpairIntY(final long pair) {
        return (int)pair;
    }
    
    public static byte pair16(final int x, final int y) {
        return (byte)(x + (y << 4));
    }
    
    public static byte unpair16x(final byte value) {
        return (byte)(value & 0xF);
    }
    
    public static byte unpair16y(final byte value) {
        return (byte)(value >> 4 & 0xF);
    }
    
    public static byte pair8(final int x, final int y) {
        return (byte)(x + (y << 3));
    }
    
    public static byte unpair8x(final int value) {
        return (byte)(value & 0x7);
    }
    
    public static byte unpair8y(final int value) {
        return (byte)(value >> 3 & 0x7F);
    }
    
    public static int lossyFastDivide(final int a, final int b) {
        return a * (65536 / b) >> 16;
    }
    
    public static int gcd(final int a, final int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }
    
    public static int gcd(final int[] a) {
        int result = a[0];
        for (int i = 1; i < a.length; ++i) {
            result = gcd(result, a[i]);
        }
        return result;
    }
    
    public static double getMean(final int[] array) {
        double count = 0.0;
        for (final int i : array) {
            count += i;
        }
        return count / array.length;
    }
    
    public static double getMean(final double[] array) {
        double count = 0.0;
        for (final double i : array) {
            count += i;
        }
        return count / array.length;
    }
    
    public static float[] getDirection(final float yaw, final float pitch) {
        final double pitch_sin = Math.sin(pitch);
        return new float[] { (float)(pitch_sin * Math.cos(yaw)), (float)(pitch_sin * Math.sin(yaw)), (float)Math.cos(pitch) };
    }
    
    public static int roundInt(final double value) {
        return (int)((value < 0.0) ? ((value == (int)value) ? value : (value - 1.0)) : value);
    }
    
    public static float[] getPitchAndYaw(final float x, final float y, final float z) {
        final float distance = sqrtApprox(z * z + x * x);
        return new float[] { atan2(y, distance), atan2(x, z) };
    }
    
    public static float atan2(final float i, final float j) {
        return CachedMathMan.atan2(i, j);
    }
    
    public static float sqrtApprox(final float f) {
        return f * Float.intBitsToFloat(1597463174 - (Float.floatToIntBits(f) >> 1));
    }
    
    public static double sqrtApprox(final double d) {
        return Double.longBitsToDouble((Double.doubleToLongBits(d) - 4503599627370496L >> 1) + 2305843009213693952L);
    }
    
    public static float invSqrt(float x) {
        final float xhalf = 0.5f * x;
        int i = Float.floatToIntBits(x);
        i = 1597463007 - (i >> 1);
        x = Float.intBitsToFloat(i);
        x *= 1.5f - xhalf * x * x;
        return x;
    }
    
    public static boolean isInteger(final CharSequence str) {
        if (str == null) {
            return false;
        }
        final int length = str.length();
        if (length == 0) {
            return false;
        }
        int i = 0;
        if (str.charAt(0) == '-') {
            if (length == 1) {
                return false;
            }
            if (length > 11) {
                return false;
            }
            if (length == 11 && (str.charAt(0) > '2' || str.charAt(0) < '0') && (str.charAt(1) > '1' || str.charAt(1) < '0')) {
                return false;
            }
            i = 1;
        }
        else {
            if (length > 10) {
                return false;
            }
            if (length == 10 && (str.charAt(0) > '2' || str.charAt(0) < '0') && (str.charAt(1) > '1' || str.charAt(1) < '0')) {
                return false;
            }
        }
        while (i < length) {
            final char c = str.charAt(i);
            if (c <= '/' || c >= ':') {
                return false;
            }
            ++i;
        }
        return true;
    }
    
    public static double getSD(final double[] array, final double av) {
        double sd = 0.0;
        for (final double element : array) {
            sd += Math.pow(Math.abs(element - av), 2.0);
        }
        return Math.sqrt(sd / array.length);
    }
    
    public static double getSD(final int[] array, final double av) {
        double sd = 0.0;
        for (final int element : array) {
            sd += Math.pow(Math.abs(element - av), 2.0);
        }
        return Math.sqrt(sd / array.length);
    }
    
    public static int absByte(final int value) {
        return (value ^ value >> 8) - (value >> 8);
    }
    
    public static int mod(final int a, final int b) {
        if (isPowerOfTwo(b)) {
            return a & b - 1;
        }
        return a % b;
    }
    
    public static int unsignedMod(final int a, final int b) {
        if (isPowerOfTwo(b)) {
            return a & b - 1;
        }
        return a % b;
    }
    
    public static boolean isPowerOfTwo(final int a) {
        return (a & a - 1) == 0x0;
    }
}
