// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

public class JoinedCharSequence implements CharSequence
{
    private char join;
    private int len2;
    private int len1;
    private int length;
    private String a;
    private String b;
    
    public JoinedCharSequence init(final String a, final char join, final String b) {
        this.len1 = a.length();
        this.len2 = b.length();
        this.length = this.len1 + this.len2 + 1;
        this.join = join;
        this.a = a;
        this.b = b;
        return this;
    }
    
    @Override
    public int length() {
        return this.length;
    }
    
    @Override
    public char charAt(final int index) {
        if (index < this.len1) {
            return this.a.charAt(index);
        }
        if (index == this.len1) {
            return this.join;
        }
        return this.b.charAt(index - this.len1 - 1);
    }
    
    @Override
    public CharSequence subSequence(final int start, final int end) {
        final char[] chars = new char[end - start];
        for (int i = start, j = 0; i < end; ++i, ++j) {
            chars[j] = this.charAt(i);
        }
        return new String(chars);
    }
    
    @Override
    public int hashCode() {
        int h = 0;
        for (int i = 0; i < this.length; ++i) {
            h = 31 * h + this.charAt(i);
        }
        return h;
    }
    
    @Override
    public String toString() {
        return (String)this.subSequence(0, this.length);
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
}
