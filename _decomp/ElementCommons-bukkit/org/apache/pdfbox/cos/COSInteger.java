// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

import java.io.OutputStream;
import java.io.IOException;

public final class COSInteger extends COSNumber
{
    private static final int LOW = -100;
    private static final int HIGH = 256;
    private static final COSInteger[] STATIC;
    public static final COSInteger ZERO;
    public static final COSInteger ONE;
    public static final COSInteger TWO;
    public static final COSInteger THREE;
    private final long value;
    
    public static COSInteger get(final long val) {
        if (-100L <= val && val <= 256L) {
            final int index = (int)val + 100;
            if (COSInteger.STATIC[index] == null) {
                COSInteger.STATIC[index] = new COSInteger(val);
            }
            return COSInteger.STATIC[index];
        }
        return new COSInteger(val);
    }
    
    private COSInteger(final long val) {
        this.value = val;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof COSInteger && ((COSInteger)o).intValue() == this.intValue();
    }
    
    @Override
    public int hashCode() {
        return (int)(this.value ^ this.value >> 32);
    }
    
    @Override
    public String toString() {
        return "COSInt{" + this.value + "}";
    }
    
    @Override
    public float floatValue() {
        return (float)this.value;
    }
    
    @Override
    @Deprecated
    public double doubleValue() {
        return (double)this.value;
    }
    
    @Override
    public int intValue() {
        return (int)this.value;
    }
    
    @Override
    public long longValue() {
        return this.value;
    }
    
    @Override
    public Object accept(final ICOSVisitor visitor) throws IOException {
        return visitor.visitFromInt(this);
    }
    
    public void writePDF(final OutputStream output) throws IOException {
        output.write(String.valueOf(this.value).getBytes("ISO-8859-1"));
    }
    
    static {
        STATIC = new COSInteger[357];
        ZERO = get(0L);
        ONE = get(1L);
        TWO = get(2L);
        THREE = get(3L);
    }
}
