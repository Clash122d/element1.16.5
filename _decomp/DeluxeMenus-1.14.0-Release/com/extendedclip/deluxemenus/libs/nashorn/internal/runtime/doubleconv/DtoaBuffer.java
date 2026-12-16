// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.doubleconv;

public class DtoaBuffer
{
    final char[] chars;
    int length;
    int decimalPoint;
    boolean isNegative;
    public static final int kFastDtoaMaximalLength = 17;
    
    public DtoaBuffer(final int capacity) {
        this.length = 0;
        this.decimalPoint = 0;
        this.isNegative = false;
        this.chars = new char[capacity];
    }
    
    void append(final char c) {
        this.chars[this.length++] = c;
    }
    
    public void reset() {
        this.length = 0;
        this.decimalPoint = 0;
    }
    
    public String getRawDigits() {
        return new String(this.chars, 0, this.length);
    }
    
    public int getDecimalPoint() {
        return this.decimalPoint;
    }
    
    public int getLength() {
        return this.length;
    }
    
    public String format(final DtoaMode mode, final int digitsAfterPoint) {
        final StringBuilder buffer = new StringBuilder();
        if (this.isNegative) {
            buffer.append('-');
        }
        switch (mode) {
            case SHORTEST: {
                if (this.decimalPoint < -5 || this.decimalPoint > 21) {
                    this.toExponentialFormat(buffer);
                    break;
                }
                this.toFixedFormat(buffer, digitsAfterPoint);
                break;
            }
            case FIXED: {
                this.toFixedFormat(buffer, digitsAfterPoint);
                break;
            }
            case PRECISION: {
                if (this.decimalPoint < -5 || this.decimalPoint > this.length) {
                    this.toExponentialFormat(buffer);
                    break;
                }
                this.toFixedFormat(buffer, digitsAfterPoint);
                break;
            }
        }
        return buffer.toString();
    }
    
    private void toFixedFormat(final StringBuilder buffer, final int digitsAfterPoint) {
        if (this.decimalPoint <= 0) {
            buffer.append('0');
            if (this.length > 0) {
                buffer.append('.');
                for (int padding = -this.decimalPoint, i = 0; i < padding; ++i) {
                    buffer.append('0');
                }
                buffer.append(this.chars, 0, this.length);
            }
            else {
                this.decimalPoint = 1;
            }
        }
        else if (this.decimalPoint >= this.length) {
            buffer.append(this.chars, 0, this.length);
            for (int j = this.length; j < this.decimalPoint; ++j) {
                buffer.append('0');
            }
        }
        else if (this.decimalPoint < this.length) {
            buffer.append(this.chars, 0, this.decimalPoint);
            buffer.append('.');
            buffer.append(this.chars, this.decimalPoint, this.length - this.decimalPoint);
        }
        if (digitsAfterPoint > 0) {
            if (this.decimalPoint >= this.length) {
                buffer.append('.');
            }
            for (int j = Math.max(0, this.length - this.decimalPoint); j < digitsAfterPoint; ++j) {
                buffer.append('0');
            }
        }
    }
    
    private void toExponentialFormat(final StringBuilder buffer) {
        buffer.append(this.chars[0]);
        if (this.length > 1) {
            buffer.append('.');
            buffer.append(this.chars, 1, this.length - 1);
        }
        buffer.append('e');
        final int exponent = this.decimalPoint - 1;
        if (exponent > 0) {
            buffer.append('+');
        }
        buffer.append(exponent);
    }
    
    @Override
    public String toString() {
        return "[chars:" + new String(this.chars, 0, this.length) + ", decimalPoint:" + this.decimalPoint;
    }
}
