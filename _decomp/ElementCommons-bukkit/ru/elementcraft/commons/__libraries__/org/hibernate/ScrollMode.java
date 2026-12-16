// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public enum ScrollMode
{
    FORWARD_ONLY(1003), 
    SCROLL_SENSITIVE(1005), 
    SCROLL_INSENSITIVE(1004);
    
    private final int resultSetType;
    
    private ScrollMode(final int level) {
        this.resultSetType = level;
    }
    
    public int toResultSetType() {
        return this.resultSetType;
    }
    
    public boolean lessThan(final ScrollMode other) {
        return this.resultSetType < other.resultSetType;
    }
}
