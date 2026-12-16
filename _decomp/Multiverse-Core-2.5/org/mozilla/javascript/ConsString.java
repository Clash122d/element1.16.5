// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.util.ArrayList;
import java.io.Serializable;

public class ConsString implements CharSequence, Serializable
{
    private static final long serialVersionUID = -8432806714471372570L;
    private CharSequence s1;
    private CharSequence s2;
    private final int length;
    private int depth;
    
    public ConsString(final CharSequence str1, final CharSequence str2) {
        this.s1 = str1;
        this.s2 = str2;
        this.length = str1.length() + str2.length();
        this.depth = 1;
        if (str1 instanceof ConsString) {
            this.depth += ((ConsString)str1).depth;
        }
        if (str2 instanceof ConsString) {
            this.depth += ((ConsString)str2).depth;
        }
    }
    
    private Object writeReplace() {
        return this.toString();
    }
    
    @Override
    public String toString() {
        return (String)((this.depth == 0) ? this.s1 : this.flatten());
    }
    
    private synchronized String flatten() {
        if (this.depth > 0) {
            final StringBuilder b = new StringBuilder(this.length);
            final ArrayList<CharSequence> buffer = new ArrayList<CharSequence>();
            buffer.add(this.s2);
            buffer.add(this.s1);
            while (!buffer.isEmpty()) {
                final CharSequence next = buffer.remove(buffer.size() - 1);
                if (next instanceof ConsString) {
                    final ConsString casted = (ConsString)next;
                    buffer.add(casted.s2);
                    buffer.add(casted.s1);
                }
                else {
                    b.append(next);
                }
            }
            this.s1 = b.toString();
            this.s2 = "";
            this.depth = 0;
        }
        return (String)this.s1;
    }
    
    @Override
    public int length() {
        return this.length;
    }
    
    @Override
    public char charAt(final int index) {
        final String str = (String)((this.depth == 0) ? this.s1 : this.flatten());
        return str.charAt(index);
    }
    
    @Override
    public CharSequence subSequence(final int start, final int end) {
        final String str = (String)((this.depth == 0) ? this.s1 : this.flatten());
        return str.substring(start, end);
    }
}
