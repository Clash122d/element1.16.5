// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.regexp;

public class SubString
{
    public static final SubString emptySubString;
    String str;
    int index;
    int length;
    
    static {
        emptySubString = new SubString();
    }
    
    public SubString() {
    }
    
    public SubString(final String str) {
        this.str = str;
        this.index = 0;
        this.length = str.length();
    }
    
    public SubString(final String source, final int start, final int len) {
        this.str = source;
        this.index = start;
        this.length = len;
    }
    
    @Override
    public String toString() {
        return (this.str == null) ? "" : this.str.substring(this.index, this.index + this.length);
    }
}
