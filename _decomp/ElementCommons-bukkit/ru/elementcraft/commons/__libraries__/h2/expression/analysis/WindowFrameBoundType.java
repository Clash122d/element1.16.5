// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.analysis;

public enum WindowFrameBoundType
{
    UNBOUNDED_PRECEDING("UNBOUNDED PRECEDING"), 
    PRECEDING("PRECEDING"), 
    CURRENT_ROW("CURRENT ROW"), 
    FOLLOWING("FOLLOWING"), 
    UNBOUNDED_FOLLOWING("UNBOUNDED FOLLOWING");
    
    private final String sql;
    
    private WindowFrameBoundType(final String sql) {
        this.sql = sql;
    }
    
    public String getSQL() {
        return this.sql;
    }
}
