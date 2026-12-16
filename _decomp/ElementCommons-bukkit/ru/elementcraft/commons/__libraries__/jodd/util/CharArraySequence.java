// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

public class CharArraySequence implements CharSequence
{
    public static final CharSequence EMPTY;
    private final char[] buffer;
    private final int off;
    private final int len;
    
    public static CharArraySequence of(final char... value) {
        return new CharArraySequence(value);
    }
    
    public static CharArraySequence of(final char[] value, final int offset, final int len) {
        return new CharArraySequence(value, offset, len);
    }
    
    public static CharArraySequence from(final char[] value, final int offset, final int len) {
        final char[] buffer = new char[value.length];
        System.arraycopy(value, offset, buffer, 0, len);
        return new CharArraySequence(buffer);
    }
    
    public CharArraySequence(final char[] value) {
        this.buffer = value;
        this.off = 0;
        this.len = value.length;
    }
    
    public CharArraySequence(final char[] value, final int offset, final int length) {
        if ((offset | length | offset + length | value.length - offset - length) < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.buffer = value;
        this.off = offset;
        this.len = length;
    }
    
    private CharArraySequence(final int offset, final int length, final char[] value) {
        this.off = offset;
        this.len = length;
        this.buffer = value;
    }
    
    @Override
    public int length() {
        return this.len;
    }
    
    @Override
    public String toString() {
        return String.valueOf(this.buffer, this.off, this.len);
    }
    
    @Override
    public char charAt(final int index) {
        if (index < 0) {
            throw new IndexOutOfBoundsException();
        }
        return this.buffer[this.off + index];
    }
    
    @Override
    public CharSequence subSequence(final int start, final int end) {
        final int count = end - start;
        final int rem = this.len - end;
        if ((start | end | count | rem) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if ((start | rem) == 0x0) {
            return this;
        }
        return new CharArraySequence(this.off + start, count, this.buffer);
    }
    
    static {
        EMPTY = of(new char[0]);
    }
}
