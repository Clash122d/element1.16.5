// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

import java.sql.SQLException;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;

public class NoopLimitHandler extends AbstractLimitHandler
{
    public static final NoopLimitHandler INSTANCE;
    
    @Override
    public String processSql(final String sql, final Limit limit) {
        return sql;
    }
    
    @Override
    public int bindLimitParametersAtStartOfQuery(final Limit limit, final PreparedStatement statement, final int index) {
        return 0;
    }
    
    @Override
    public int bindLimitParametersAtEndOfQuery(final Limit limit, final PreparedStatement statement, final int index) {
        return 0;
    }
    
    @Override
    public void setMaxRows(final Limit limit, final PreparedStatement statement) throws SQLException {
        if (limit != null && limit.getMaxRows() != null && limit.getMaxRows() > 0) {
            final int maxRows = limit.getMaxRows() + this.convertToFirstRowValue((limit.getFirstRow() == null) ? 0 : ((int)limit.getFirstRow()));
            if (maxRows < 0) {
                statement.setMaxRows(Integer.MAX_VALUE);
            }
            else {
                statement.setMaxRows(maxRows);
            }
        }
    }
    
    static {
        INSTANCE = new NoopLimitHandler();
    }
}
