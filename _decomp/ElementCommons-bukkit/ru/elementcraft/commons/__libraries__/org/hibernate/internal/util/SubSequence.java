// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

public final class SubSequence implements CharSequence
{
    private final CharSequence sequence;
    private final int start;
    private final int length;
    
    public SubSequence(final CharSequence sequence, final int start, final int end) {
        this.sequence = sequence;
        this.start = start;
        this.length = end - start;
    }
    
    @Override
    public int length() {
        return this.length;
    }
    
    @Override
    public char charAt(final int index) {
        if (index < 0 || index >= this.length) {
            throw new StringIndexOutOfBoundsException(index);
        }
        return this.sequence.charAt(index + this.start);
    }
    
    @Override
    public CharSequence subSequence(final int start, final int end) {
        if (start < 0 || start >= this.length) {
            throw new StringIndexOutOfBoundsException(start);
        }
        if (end > this.length) {
            throw new StringIndexOutOfBoundsException(end);
        }
        return this.sequence.subSequence(this.start + start, this.start + end);
    }
    
    public int lastIndexOf(final char c, final int fromIndex, final int endIndex) {
        final int idx = CharSequenceHelper.lastIndexOf(this.sequence, c, this.start + fromIndex, this.start + endIndex);
        if (idx == -1) {
            return -1;
        }
        return idx - this.start;
    }
    
    public int indexOf(final char c, final int fromIndex, final int endIndex) {
        final int idx = CharSequenceHelper.indexOf(this.sequence, c, this.start + fromIndex, this.start + endIndex);
        if (idx == -1) {
            return -1;
        }
        return idx - this.start;
    }
    
    public int indexOf(final String s, final int fromIndex, final int endIndex) {
        final int idx = CharSequenceHelper.indexOf(this.sequence, s, this.start + fromIndex, this.start + endIndex);
        if (idx == -1) {
            return -1;
        }
        return idx - this.start;
    }
    
    @Override
    public String toString() {
        return this.sequence.subSequence(this.start, this.start + this.length).toString();
    }
}
