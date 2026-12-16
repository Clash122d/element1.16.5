// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExecuteUpdateResultCheckStyle;

public class CustomSql
{
    private final String sql;
    private final boolean isCallable;
    private final ExecuteUpdateResultCheckStyle checkStyle;
    
    public CustomSql(final String sql, final boolean callable, final ExecuteUpdateResultCheckStyle checkStyle) {
        this.sql = sql;
        this.isCallable = callable;
        this.checkStyle = checkStyle;
    }
    
    public String getSql() {
        return this.sql;
    }
    
    public boolean isCallable() {
        return this.isCallable;
    }
    
    public ExecuteUpdateResultCheckStyle getCheckStyle() {
        return this.checkStyle;
    }
}
