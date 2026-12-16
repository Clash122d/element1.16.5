// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.codec.tiff;

import java.io.Serializable;

public class TIFFField implements Comparable, Serializable
{
    public static final int TIFF_BYTE = 1;
    public static final int TIFF_ASCII = 2;
    public static final int TIFF_SHORT = 3;
    public static final int TIFF_LONG = 4;
    public static final int TIFF_RATIONAL = 5;
    public static final int TIFF_SBYTE = 6;
    public static final int TIFF_UNDEFINED = 7;
    public static final int TIFF_SSHORT = 8;
    public static final int TIFF_SLONG = 9;
    public static final int TIFF_SRATIONAL = 10;
    public static final int TIFF_FLOAT = 11;
    public static final int TIFF_DOUBLE = 12;
    private static final long serialVersionUID = 207783128222415437L;
    int tag;
    int type;
    int count;
    Object data;
    
    TIFFField() {
    }
    
    public TIFFField(final int tag, final int type, final int count, final Object data) {
        this.tag = tag;
        this.type = type;
        this.count = count;
        this.data = data;
    }
    
    public int getTag() {
        return this.tag;
    }
    
    public int getType() {
        return this.type;
    }
    
    public int getCount() {
        return this.count;
    }
    
    public byte[] getAsBytes() {
        return (byte[])this.data;
    }
    
    public char[] getAsChars() {
        return (char[])this.data;
    }
    
    public short[] getAsShorts() {
        return (short[])this.data;
    }
    
    public int[] getAsInts() {
        return (int[])this.data;
    }
    
    public long[] getAsLongs() {
        return (long[])this.data;
    }
    
    public float[] getAsFloats() {
        return (float[])this.data;
    }
    
    public double[] getAsDoubles() {
        return (double[])this.data;
    }
    
    public int[][] getAsSRationals() {
        return (int[][])this.data;
    }
    
    public long[][] getAsRationals() {
        return (long[][])this.data;
    }
    
    public int getAsInt(final int index) {
        switch (this.type) {
            case 1:
            case 7: {
                return ((byte[])this.data)[index] & 0xFF;
            }
            case 6: {
                return ((byte[])this.data)[index];
            }
            case 3: {
                return ((char[])this.data)[index] & '\uffff';
            }
            case 8: {
                return ((short[])this.data)[index];
            }
            case 9: {
                return ((int[])this.data)[index];
            }
            default: {
                throw new ClassCastException();
            }
        }
    }
    
    public long getAsLong(final int index) {
        switch (this.type) {
            case 1:
            case 7: {
                return ((byte[])this.data)[index] & 0xFF;
            }
            case 6: {
                return ((byte[])this.data)[index];
            }
            case 3: {
                return ((char[])this.data)[index] & '\uffff';
            }
            case 8: {
                return ((short[])this.data)[index];
            }
            case 9: {
                return ((int[])this.data)[index];
            }
            case 4: {
                return ((long[])this.data)[index];
            }
            default: {
                throw new ClassCastException();
            }
        }
    }
    
    public float getAsFloat(final int index) {
        switch (this.type) {
            case 1: {
                return (float)(((byte[])this.data)[index] & 0xFF);
            }
            case 6: {
                return ((byte[])this.data)[index];
            }
            case 3: {
                return (float)(((char[])this.data)[index] & '\uffff');
            }
            case 8: {
                return ((short[])this.data)[index];
            }
            case 9: {
                return (float)((int[])this.data)[index];
            }
            case 4: {
                return (float)((long[])this.data)[index];
            }
            case 11: {
                return ((float[])this.data)[index];
            }
            case 12: {
                return (float)((double[])this.data)[index];
            }
            case 10: {
                final int[] ivalue = this.getAsSRational(index);
                return (float)(ivalue[0] / (double)ivalue[1]);
            }
            case 5: {
                final long[] lvalue = this.getAsRational(index);
                return (float)(lvalue[0] / (double)lvalue[1]);
            }
            default: {
                throw new ClassCastException();
            }
        }
    }
    
    public double getAsDouble(final int index) {
        switch (this.type) {
            case 1: {
                return ((byte[])this.data)[index] & 0xFF;
            }
            case 6: {
                return ((byte[])this.data)[index];
            }
            case 3: {
                return ((char[])this.data)[index] & '\uffff';
            }
            case 8: {
                return ((short[])this.data)[index];
            }
            case 9: {
                return ((int[])this.data)[index];
            }
            case 4: {
                return (double)((long[])this.data)[index];
            }
            case 11: {
                return ((float[])this.data)[index];
            }
            case 12: {
                return ((double[])this.data)[index];
            }
            case 10: {
                final int[] ivalue = this.getAsSRational(index);
                return ivalue[0] / (double)ivalue[1];
            }
            case 5: {
                final long[] lvalue = this.getAsRational(index);
                return lvalue[0] / (double)lvalue[1];
            }
            default: {
                throw new ClassCastException();
            }
        }
    }
    
    public String getAsString(final int index) {
        return ((String[])this.data)[index];
    }
    
    public int[] getAsSRational(final int index) {
        return ((int[][])this.data)[index];
    }
    
    public long[] getAsRational(final int index) {
        return ((long[][])this.data)[index];
    }
    
    @Override
    public int compareTo(final Object o) {
        if (o == null) {
            throw new NullPointerException();
        }
        final int oTag = ((TIFFField)o).getTag();
        if (this.tag < oTag) {
            return -1;
        }
        if (this.tag > oTag) {
            return 1;
        }
        return 0;
    }
}
