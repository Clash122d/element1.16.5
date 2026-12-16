// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.sql.SQLException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.h2.api.Trigger;

public abstract class TriggerAdapter implements Trigger
{
    protected String schemaName;
    protected String triggerName;
    protected String tableName;
    protected boolean before;
    protected int type;
    
    @Override
    public void init(final Connection connection, final String schemaName, final String triggerName, final String tableName, final boolean before, final int type) throws SQLException {
        this.schemaName = schemaName;
        this.triggerName = triggerName;
        this.tableName = tableName;
        this.before = before;
        this.type = type;
    }
    
    @Override
    public final void fire(final Connection connection, final Object[] array, final Object[] array2) throws SQLException {
        throw DbException.getInternalError();
    }
    
    public abstract void fire(final Connection p0, final ResultSet p1, final ResultSet p2) throws SQLException;
}
