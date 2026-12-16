// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import java.util.function.Supplier;

public class MutableCharSequence implements CharSequence
{
    private String str;
    private int start;
    private int length;
    private static final ThreadLocal<MutableCharSequence> mutableChar;
    
    public static MutableCharSequence getTemporal() {
        return MutableCharSequence.mutableChar.get();
    }
    
    public MutableCharSequence(final String parent, final int start, final int length) {
        this.str = parent;
        this.start = start;
        this.length = length;
    }
    
    public MutableCharSequence() {
    }
    
    public void setSubstring(final int start, final int end) {
        this.start = start;
        this.length = end - start;
    }
    
    public void setString(final String str) {
        this.str = str;
    }
    
    @Override
    public int length() {
        return this.length;
    }
    
    @Override
    public char charAt(final int index) {
        return this.str.charAt(index + this.start);
    }
    
    @Override
    public CharSequence subSequence(final int start, final int end) {
        return new MutableCharSequence(this.str, this.start + start, end - start + 1);
    }
    
    @Override
    public int hashCode() {
        int h = 0;
        for (int i = 0; i < this.length; ++i) {
            h = 31 * h + this.str.charAt(i + this.start);
        }
        return h;
    }
    
    @Override
    public String toString() {
        return this.str.substring(this.start, this.start + this.length);
    }
    
    public int indexOf(final char c) {
        for (int i = 0; i < this.length; ++i) {
            if (this.charAt(i) == c) {
                return i;
            }
        }
        return -1;
    }
    
    @Override
    public boolean equals(final Object obj) {
        final CharSequence anotherString = (CharSequence)obj;
        if (this.length == anotherString.length()) {
            for (int i = this.length - 1; i >= 0; --i) {
                if (this.charAt(i) != anotherString.charAt(i)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    static {
        mutableChar = ThreadLocal.withInitial((Supplier<? extends MutableCharSequence>)MutableCharSequence::new);
    }
}
