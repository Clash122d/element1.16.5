// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.regexp;

public final class StringCharacterIterator implements CharacterIterator
{
    private final String src;
    
    public StringCharacterIterator(final String src) {
        this.src = src;
    }
    
    public char charAt(final int index) {
        return this.src.charAt(index);
    }
    
    public boolean isEnd(final int n) {
        return n >= this.src.length();
    }
    
    public String substring(final int beginIndex) {
        return this.src.substring(beginIndex);
    }
    
    public String substring(final int beginIndex, final int endIndex) {
        return this.src.substring(beginIndex, endIndex);
    }
}
