// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;

public class OffsetFetchLimitHandler extends AbstractLimitHandler
{
    public static final OffsetFetchLimitHandler INSTANCE;
    private final boolean variableLimit;
    
    public OffsetFetchLimitHandler(final boolean variableLimit) {
        this.variableLimit = variableLimit;
    }
    
    @Override
    public String processSql(final String sql, final Limit limit) {
        final boolean hasFirstRow = AbstractLimitHandler.hasFirstRow(limit);
        final boolean hasMaxRows = AbstractLimitHandler.hasMaxRows(limit);
        if (!hasFirstRow && !hasMaxRows) {
            return sql;
        }
        final StringBuilder offsetFetch = new StringBuilder();
        this.begin(sql, offsetFetch, hasFirstRow, hasMaxRows);
        if (hasFirstRow) {
            offsetFetch.append(" offset ");
            if (this.supportsVariableLimit()) {
                offsetFetch.append("?");
            }
            else {
                offsetFetch.append(limit.getFirstRow());
            }
            if (this.renderOffsetRowsKeyword()) {
                offsetFetch.append(" rows");
            }
        }
        if (hasMaxRows) {
            if (hasFirstRow) {
                offsetFetch.append(" fetch next ");
            }
            else {
                offsetFetch.append(" fetch first ");
            }
            if (this.supportsVariableLimit()) {
                offsetFetch.append("?");
            }
            else {
                offsetFetch.append(this.getMaxOrLimit(limit));
            }
            offsetFetch.append(" rows only");
        }
        return this.insert(offsetFetch.toString(), sql);
    }
    
    void begin(final String sql, final StringBuilder offsetFetch, final boolean hasFirstRow, final boolean hasMaxRows) {
    }
    
    String insert(final String offsetFetch, final String sql) {
        return this.insertBeforeForUpdate(offsetFetch, sql);
    }
    
    @Override
    public final boolean supportsLimit() {
        return true;
    }
    
    @Override
    public boolean supportsOffset() {
        return true;
    }
    
    @Override
    public final boolean supportsVariableLimit() {
        return this.variableLimit;
    }
    
    protected boolean renderOffsetRowsKeyword() {
        return true;
    }
    
    static {
        INSTANCE = new OffsetFetchLimitHandler(true);
    }
}
