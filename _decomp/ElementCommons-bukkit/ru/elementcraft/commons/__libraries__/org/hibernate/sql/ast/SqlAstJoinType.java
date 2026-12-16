// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast;

public enum SqlAstJoinType
{
    INNER(""), 
    LEFT("left "), 
    RIGHT("right "), 
    CROSS("cross "), 
    FULL("full ");
    
    private final String text;
    
    private SqlAstJoinType(final String text) {
        this.text = text;
    }
    
    @Override
    public String toString() {
        return this.text;
    }
    
    public String getText() {
        return this.text;
    }
}
