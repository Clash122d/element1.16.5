// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import java.sql.SQLException;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcSelectExecutor;

public class StandardStatementCreator implements JdbcSelectExecutor.StatementCreator
{
    static final StandardStatementCreator[] INSTANCES;
    final ScrollMode scrollMode;
    
    public static JdbcSelectExecutor.StatementCreator getStatementCreator(final ScrollMode scrollMode) {
        return StandardStatementCreator.INSTANCES[(scrollMode == null) ? (StandardStatementCreator.INSTANCES.length - 1) : scrollMode.ordinal()];
    }
    
    private StandardStatementCreator(final ScrollMode scrollMode) {
        this.scrollMode = scrollMode;
    }
    
    @Override
    public PreparedStatement createStatement(final ExecutionContext executionContext, final String sql) throws SQLException {
        return executionContext.getSession().getJdbcCoordinator().getStatementPreparer().prepareQueryStatement(sql, false, this.scrollMode);
    }
    
    static {
        final ScrollMode[] values = ScrollMode.values();
        final StandardStatementCreator[] instances = new StandardStatementCreator[values.length + 1];
        for (int i = 0; i < values.length; ++i) {
            instances[i] = new StandardStatementCreator(values[i]);
        }
        instances[values.length] = new StandardStatementCreator(null);
        INSTANCES = instances;
    }
}
