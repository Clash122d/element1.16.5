// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;

public class EmptyStatementInspector implements StatementInspector
{
    public static final StatementInspector INSTANCE;
    
    @Override
    public String inspect(final String sql) {
        return sql;
    }
    
    protected EmptyStatementInspector() {
    }
    
    static {
        INSTANCE = new EmptyStatementInspector();
    }
}
