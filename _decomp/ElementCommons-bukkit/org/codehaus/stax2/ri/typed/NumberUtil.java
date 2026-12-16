// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.typed;

public final class NumberUtil
{
    public static final int MAX_INT_CLEN = 11;
    public static final int MAX_LONG_CLEN = 21;
    public static final int MAX_DOUBLE_CLEN = 32;
    public static final int MAX_FLOAT_CLEN = 32;
    private static final char NULL_CHAR = '\0';
    private static final int MILLION = 1000000;
    private static final int BILLION = 1000000000;
    private static final long TEN_BILLION_L = 10000000000L;
    private static final long THOUSAND_L = 1000L;
    private static final byte BYTE_HYPHEN = 45;
    private static final byte BYTE_1 = 49;
    private static final byte BYTE_2 = 50;
    private static long MIN_INT_AS_LONG;
    private static long MAX_INT_AS_LONG;
    static final char[] LEADING_TRIPLETS;
    static final char[] FULL_TRIPLETS;
    
    public static int writeInt(int value, final char[] buffer, int offset) {
        if (value < 0) {
            if (value == Integer.MIN_VALUE) {
                return writeLong(value, buffer, offset);
            }
            buffer[offset++] = '-';
            value = -value;
        }
        if (value < 1000000) {
            if (value < 1000) {
                if (value < 10) {
                    buffer[offset++] = (char)(48 + value);
                }
                else {
                    offset = writeLeadingTriplet(value, buffer, offset);
                }
            }
            else {
                final int thousands = value / 1000;
                value -= thousands * 1000;
                offset = writeLeadingTriplet(thousands, buffer, offset);
                offset = writeFullTriplet(value, buffer, offset);
            }
            return offset;
        }
        final boolean hasBillions = value >= 1000000000;
        if (hasBillions) {
            value -= 1000000000;
            if (value >= 1000000000) {
                value -= 1000000000;
                buffer[offset++] = '2';
            }
            else {
                buffer[offset++] = '1';
            }
        }
        int newValue = value / 1000;
        final int ones = value - newValue * 1000;
        value = newValue;
        newValue /= 1000;
        final int thousands2 = value - newValue * 1000;
        if (hasBillions) {
            offset = writeFullTriplet(newValue, buffer, offset);
        }
        else {
            offset = writeLeadingTriplet(newValue, buffer, offset);
        }
        offset = writeFullTriplet(thousands2, buffer, offset);
        offset = writeFullTriplet(ones, buffer, offset);
        return offset;
    }
    
    public static int writeInt(int value, final byte[] buffer, int offset) {
        if (value < 0) {
            if (value == Integer.MIN_VALUE) {
                return writeLong(value, buffer, offset);
            }
            buffer[offset++] = 45;
            value = -value;
        }
        if (value < 1000000) {
            if (value < 1000) {
                if (value < 10) {
                    buffer[offset++] = (byte)(48 + value);
                }
                else {
                    offset = writeLeadingTriplet(value, buffer, offset);
                }
            }
            else {
                final int thousands = value / 1000;
                value -= thousands * 1000;
                offset = writeLeadingTriplet(thousands, buffer, offset);
                offset = writeFullTriplet(value, buffer, offset);
            }
            return offset;
        }
        final boolean hasBillions = value >= 1000000000;
        if (hasBillions) {
            value -= 1000000000;
            if (value >= 1000000000) {
                value -= 1000000000;
                buffer[offset++] = 50;
            }
            else {
                buffer[offset++] = 49;
            }
        }
        int newValue = value / 1000;
        final int ones = value - newValue * 1000;
        value = newValue;
        newValue /= 1000;
        final int thousands2 = value - newValue * 1000;
        if (hasBillions) {
            offset = writeFullTriplet(newValue, buffer, offset);
        }
        else {
            offset = writeLeadingTriplet(newValue, buffer, offset);
        }
        offset = writeFullTriplet(thousands2, buffer, offset);
        offset = writeFullTriplet(ones, buffer, offset);
        return offset;
    }
    
    public static int writeLong(long value, final char[] buffer, int offset) {
        if (value < 0L) {
            if (value >= NumberUtil.MIN_INT_AS_LONG) {
                return writeInt((int)value, buffer, offset);
            }
            if (value == Long.MIN_VALUE) {
                return getChars(String.valueOf(value), buffer, offset);
            }
            buffer[offset++] = '-';
            value = -value;
        }
        else if (value <= NumberUtil.MAX_INT_AS_LONG) {
            return writeInt((int)value, buffer, offset);
        }
        final int origOffset = offset;
        int ptr;
        offset = (ptr = offset + calcLongStrLength(value));
        while (value > NumberUtil.MAX_INT_AS_LONG) {
            ptr -= 3;
            final long newValue = value / 1000L;
            final int triplet = (int)(value - newValue * 1000L);
            writeFullTriplet(triplet, buffer, ptr);
            value = newValue;
        }
        int ivalue;
        int newValue2;
        for (ivalue = (int)value; ivalue >= 1000; ivalue = newValue2) {
            ptr -= 3;
            newValue2 = ivalue / 1000;
            final int triplet = ivalue - newValue2 * 1000;
            writeFullTriplet(triplet, buffer, ptr);
        }
        writeLeadingTriplet(ivalue, buffer, origOffset);
        return offset;
    }
    
    public static int writeLong(long value, final byte[] buffer, int offset) {
        if (value < 0L) {
            if (value >= NumberUtil.MIN_INT_AS_LONG) {
                return writeInt((int)value, buffer, offset);
            }
            if (value == Long.MIN_VALUE) {
                return getAsciiBytes(String.valueOf(value), buffer, offset);
            }
            buffer[offset++] = 45;
            value = -value;
        }
        else if (value <= NumberUtil.MAX_INT_AS_LONG) {
            return writeInt((int)value, buffer, offset);
        }
        final int origOffset = offset;
        int ptr;
        offset = (ptr = offset + calcLongStrLength(value));
        while (value > NumberUtil.MAX_INT_AS_LONG) {
            ptr -= 3;
            final long newValue = value / 1000L;
            final int triplet = (int)(value - newValue * 1000L);
            writeFullTriplet(triplet, buffer, ptr);
            value = newValue;
        }
        int ivalue;
        int newValue2;
        for (ivalue = (int)value; ivalue >= 1000; ivalue = newValue2) {
            ptr -= 3;
            newValue2 = ivalue / 1000;
            final int triplet = ivalue - newValue2 * 1000;
            writeFullTriplet(triplet, buffer, ptr);
        }
        writeLeadingTriplet(ivalue, buffer, origOffset);
        return offset;
    }
    
    public static int writeFloat(final float value, final char[] buffer, final int offset) {
        return getChars(String.valueOf(value), buffer, offset);
    }
    
    public static int writeFloat(final float value, final byte[] buffer, final int offset) {
        return getAsciiBytes(String.valueOf(value), buffer, offset);
    }
    
    public static int writeDouble(final double value, final char[] buffer, final int offset) {
        return getChars(String.valueOf(value), buffer, offset);
    }
    
    public static int writeDouble(final double value, final byte[] buffer, final int offset) {
        return getAsciiBytes(String.valueOf(value), buffer, offset);
    }
    
    private static int writeLeadingTriplet(final int triplet, final char[] buffer, int offset) {
        int digitOffset = triplet << 2;
        char c = NumberUtil.LEADING_TRIPLETS[digitOffset++];
        if (c != '\0') {
            buffer[offset++] = c;
        }
        c = NumberUtil.LEADING_TRIPLETS[digitOffset++];
        if (c != '\0') {
            buffer[offset++] = c;
        }
        buffer[offset++] = NumberUtil.LEADING_TRIPLETS[digitOffset];
        return offset;
    }
    
    private static int writeLeadingTriplet(final int triplet, final byte[] buffer, int offset) {
        int digitOffset = triplet << 2;
        char c = NumberUtil.LEADING_TRIPLETS[digitOffset++];
        if (c != '\0') {
            buffer[offset++] = (byte)c;
        }
        c = NumberUtil.LEADING_TRIPLETS[digitOffset++];
        if (c != '\0') {
            buffer[offset++] = (byte)c;
        }
        buffer[offset++] = (byte)NumberUtil.LEADING_TRIPLETS[digitOffset];
        return offset;
    }
    
    private static int writeFullTriplet(final int triplet, final char[] buffer, int offset) {
        int digitOffset = triplet << 2;
        buffer[offset++] = NumberUtil.FULL_TRIPLETS[digitOffset++];
        buffer[offset++] = NumberUtil.FULL_TRIPLETS[digitOffset++];
        buffer[offset++] = NumberUtil.FULL_TRIPLETS[digitOffset];
        return offset;
    }
    
    private static int writeFullTriplet(final int triplet, final byte[] buffer, int offset) {
        int digitOffset = triplet << 2;
        buffer[offset++] = (byte)NumberUtil.FULL_TRIPLETS[digitOffset++];
        buffer[offset++] = (byte)NumberUtil.FULL_TRIPLETS[digitOffset++];
        buffer[offset++] = (byte)NumberUtil.FULL_TRIPLETS[digitOffset];
        return offset;
    }
    
    private static int calcLongStrLength(final long posValue) {
        int len = 10;
        for (long comp = 10000000000L; posValue >= comp && len != 19; ++len, comp = (comp << 3) + (comp << 1)) {}
        return len;
    }
    
    private static int getChars(final String str, final char[] buffer, final int ptr) {
        final int len = str.length();
        str.getChars(0, len, buffer, ptr);
        return ptr + len;
    }
    
    private static int getAsciiBytes(final String str, final byte[] buffer, int ptr) {
        for (int i = 0, len = str.length(); i < len; ++i) {
            buffer[ptr++] = (byte)str.charAt(i);
        }
        return ptr;
    }
    
    static {
        NumberUtil.MIN_INT_AS_LONG = -2147483647L;
        NumberUtil.MAX_INT_AS_LONG = 2147483647L;
        LEADING_TRIPLETS = new char[4000];
        FULL_TRIPLETS = new char[4000];
        int ix = 0;
        for (int i1 = 0; i1 < 10; ++i1) {
            final char f1 = (char)(48 + i1);
            final char l1 = (i1 == 0) ? '\0' : f1;
            for (int i2 = 0; i2 < 10; ++i2) {
                final char f2 = (char)(48 + i2);
                final char l2 = (i1 == 0 && i2 == 0) ? '\0' : f2;
                for (int i3 = 0; i3 < 10; ++i3) {
                    final char f3 = (char)(48 + i3);
                    NumberUtil.LEADING_TRIPLETS[ix] = l1;
                    NumberUtil.LEADING_TRIPLETS[ix + 1] = l2;
                    NumberUtil.LEADING_TRIPLETS[ix + 2] = f3;
                    NumberUtil.FULL_TRIPLETS[ix] = f1;
                    NumberUtil.FULL_TRIPLETS[ix + 1] = f2;
                    NumberUtil.FULL_TRIPLETS[ix + 2] = f3;
                    ix += 4;
                }
            }
        }
    }
}
