// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.analysis;

public enum WindowFrameExclusion
{
    EXCLUDE_CURRENT_ROW("EXCLUDE CURRENT ROW"), 
    EXCLUDE_GROUP("EXCLUDE GROUP"), 
    EXCLUDE_TIES("EXCLUDE TIES"), 
    EXCLUDE_NO_OTHERS("EXCLUDE NO OTHERS");
    
    private final String sql;
    
    private WindowFrameExclusion(final String sql) {
        this.sql = sql;
    }
    
    public boolean isGroupOrNoOthers() {
        return this == WindowFrameExclusion.EXCLUDE_GROUP || this == WindowFrameExclusion.EXCLUDE_NO_OTHERS;
    }
    
    public String getSQL() {
        return this.sql;
    }
}
