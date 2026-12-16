// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import java.sql.Savepoint;
import ru.elementcraft.commons.__libraries__.h2.message.TraceObject;

public final class JdbcSavepoint extends TraceObject implements Savepoint
{
    private static final String SYSTEM_SAVEPOINT_PREFIX = "SYSTEM_SAVEPOINT_";
    private final int savepointId;
    private final String name;
    private JdbcConnection conn;
    
    JdbcSavepoint(final JdbcConnection conn, final int savepointId, final String name, final Trace trace, final int n) {
        this.setTrace(trace, 6, n);
        this.conn = conn;
        this.savepointId = savepointId;
        this.name = name;
    }
    
    void release() {
        this.conn = null;
    }
    
    static String getName(final String s, final int i) {
        if (s != null) {
            return StringUtils.quoteJavaString(s);
        }
        return "SYSTEM_SAVEPOINT_" + i;
    }
    
    void rollback() {
        this.checkValid();
        this.conn.prepareCommand("ROLLBACK TO SAVEPOINT " + getName(this.name, this.savepointId), Integer.MAX_VALUE).executeUpdate(null);
    }
    
    private void checkValid() {
        if (this.conn == null) {
            throw DbException.get(90063, getName(this.name, this.savepointId));
        }
    }
    
    @Override
    public int getSavepointId() throws SQLException {
        try {
            this.debugCodeCall("getSavepointId");
            this.checkValid();
            if (this.name != null) {
                throw DbException.get(90065);
            }
            return this.savepointId;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getSavepointName() throws SQLException {
        try {
            this.debugCodeCall("getSavepointName");
            this.checkValid();
            if (this.name == null) {
                throw DbException.get(90064);
            }
            return this.name;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String toString() {
        return this.getTraceObjectName() + ": id=" + this.savepointId + " name=" + this.name;
    }
}
