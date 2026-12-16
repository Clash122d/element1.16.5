// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;

public abstract class AbstractNoOffsetLimitHandler extends AbstractLimitHandler
{
    private final boolean variableLimit;
    
    public AbstractNoOffsetLimitHandler(final boolean variableLimit) {
        this.variableLimit = variableLimit;
    }
    
    protected abstract String limitClause();
    
    protected abstract String insert(final String p0, final String p1);
    
    @Override
    public String processSql(final String sql, final Limit limit) {
        if (!AbstractLimitHandler.hasMaxRows(limit)) {
            return sql;
        }
        String limitClause = this.limitClause();
        if (!this.supportsVariableLimit()) {
            final String limitLiteral = String.valueOf(this.getMaxOrLimit(limit));
            limitClause = limitClause.replace("?", limitLiteral);
        }
        return this.insert(limitClause, sql);
    }
    
    @Override
    public final boolean supportsLimit() {
        return true;
    }
    
    @Override
    public final boolean supportsLimitOffset() {
        return false;
    }
    
    @Override
    public final boolean supportsVariableLimit() {
        return this.variableLimit;
    }
    
    @Override
    public abstract boolean bindLimitParametersFirst();
}
