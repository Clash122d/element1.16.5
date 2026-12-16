// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

import java.sql.SQLException;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;

public interface LimitHandler
{
    boolean supportsLimit();
    
    boolean supportsOffset();
    
    boolean supportsLimitOffset();
    
    String processSql(final String p0, final Limit p1);
    
    default String processSql(final String sql, final Limit limit, final QueryOptions queryOptions) {
        return this.processSql(sql, limit);
    }
    
    int bindLimitParametersAtStartOfQuery(final Limit p0, final PreparedStatement p1, final int p2) throws SQLException;
    
    int bindLimitParametersAtEndOfQuery(final Limit p0, final PreparedStatement p1, final int p2) throws SQLException;
    
    void setMaxRows(final Limit p0, final PreparedStatement p1) throws SQLException;
}
