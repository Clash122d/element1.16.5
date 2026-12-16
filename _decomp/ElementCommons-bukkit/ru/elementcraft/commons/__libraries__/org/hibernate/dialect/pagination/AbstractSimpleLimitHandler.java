// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;

public abstract class AbstractSimpleLimitHandler extends AbstractLimitHandler
{
    protected abstract String limitClause(final boolean p0);
    
    protected String offsetOnlyClause() {
        return null;
    }
    
    @Override
    public String processSql(final String sql, final Limit limit) {
        if (AbstractLimitHandler.hasMaxRows(limit)) {
            return this.insert(this.limitClause(AbstractLimitHandler.hasFirstRow(limit)), sql);
        }
        final String offsetOnlyClause = this.offsetOnlyClause();
        if (offsetOnlyClause != null && AbstractLimitHandler.hasFirstRow(limit)) {
            return this.insert(offsetOnlyClause, sql);
        }
        return sql;
    }
    
    protected String insert(final String limitClause, final String sql) {
        return this.insertBeforeForUpdate(limitClause, sql);
    }
    
    @Override
    public final boolean supportsLimit() {
        return true;
    }
    
    @Override
    public final boolean supportsVariableLimit() {
        return true;
    }
    
    @Override
    public boolean supportsOffset() {
        return super.supportsOffset();
    }
}
