// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;

public class Oracle12LimitHandler extends AbstractLimitHandler
{
    private boolean bindLimitParametersInReverseOrder;
    private boolean useMaxForLimit;
    private boolean supportOffset;
    public static final Oracle12LimitHandler INSTANCE;
    
    Oracle12LimitHandler() {
    }
    
    @Override
    public String processSql(final String sql, final Limit limit, final QueryOptions queryOptions) {
        final boolean hasFirstRow = AbstractLimitHandler.hasFirstRow(limit);
        final boolean hasMaxRows = AbstractLimitHandler.hasMaxRows(limit);
        if (!hasFirstRow && !hasMaxRows) {
            return sql;
        }
        return this.processSql(sql, hasFirstRow, hasMaxRows, queryOptions.getLockOptions());
    }
    
    @Deprecated(forRemoval = true)
    protected String processSql(final String sql, final boolean hasFirstRow, final LockOptions lockOptions) {
        return this.processSql(sql, hasFirstRow, true, lockOptions);
    }
    
    protected String processSql(final String sql, final boolean hasFirstRow, final boolean hasMaxRows, final LockOptions lockOptions) {
        if (lockOptions == null) {
            return this.processSqlOffsetFetch(sql, hasFirstRow, hasMaxRows);
        }
        final LockMode lockMode = lockOptions.getLockMode();
        switch (lockMode) {
            case PESSIMISTIC_READ:
            case PESSIMISTIC_WRITE:
            case UPGRADE_NOWAIT:
            case PESSIMISTIC_FORCE_INCREMENT:
            case UPGRADE_SKIPLOCKED: {
                return this.processSql(sql, this.getForUpdateIndex(sql), hasFirstRow, hasMaxRows);
            }
            default: {
                return this.processSqlOffsetFetch(sql, hasFirstRow, hasMaxRows);
            }
        }
    }
    
    @Deprecated(forRemoval = true)
    protected String processSqlOffsetFetch(final String sql, final boolean hasFirstRow) {
        return this.processSqlOffsetFetch(sql, hasFirstRow, true);
    }
    
    protected String processSqlOffsetFetch(final String sql, final boolean hasFirstRow, final boolean hasMaxRows) {
        final int forUpdateLastIndex = this.getForUpdateIndex(sql);
        if (forUpdateLastIndex > -1) {
            return this.processSql(sql, forUpdateLastIndex, hasFirstRow, hasMaxRows);
        }
        this.bindLimitParametersInReverseOrder = false;
        this.useMaxForLimit = false;
        this.supportOffset = true;
        String offsetFetchString;
        if (hasFirstRow && hasMaxRows) {
            offsetFetchString = " offset ? rows fetch next ? rows only";
        }
        else if (hasFirstRow) {
            offsetFetchString = " offset ? rows";
        }
        else {
            offsetFetchString = " fetch first ? rows only";
        }
        return this.insertAtEnd(offsetFetchString, sql);
    }
    
    @Deprecated(forRemoval = true)
    protected String processSql(final String sql, final int forUpdateIndex, final boolean hasFirstRow) {
        return this.processSql(sql, forUpdateIndex, hasFirstRow, true);
    }
    
    protected String processSql(String sql, final int forUpdateIndex, final boolean hasFirstRow, final boolean hasMaxRows) {
        this.bindLimitParametersInReverseOrder = true;
        this.useMaxForLimit = true;
        this.supportOffset = false;
        String forUpdateClause = null;
        boolean isForUpdate = false;
        if (forUpdateIndex > -1) {
            forUpdateClause = sql.substring(forUpdateIndex);
            sql = sql.substring(0, forUpdateIndex - 1);
            isForUpdate = true;
        }
        int forUpdateClauseLength;
        if (forUpdateClause == null) {
            forUpdateClauseLength = 0;
        }
        else {
            forUpdateClauseLength = forUpdateClause.length() + 1;
        }
        StringBuilder pagingSelect;
        if (hasFirstRow && hasMaxRows) {
            pagingSelect = new StringBuilder(sql.length() + forUpdateClauseLength + 98);
            pagingSelect.append("select * from (select row_.*,rownum rownum_ from (");
            pagingSelect.append(sql);
            pagingSelect.append(") row_ where rownum<=?) where rownum_>?");
        }
        else if (hasFirstRow) {
            pagingSelect = new StringBuilder(sql.length() + forUpdateClauseLength + 98);
            pagingSelect.append("select * from (");
            pagingSelect.append(sql);
            pagingSelect.append(") row_ where rownum>?");
        }
        else {
            pagingSelect = new StringBuilder(sql.length() + forUpdateClauseLength + 37);
            pagingSelect.append("select * from (");
            pagingSelect.append(sql);
            pagingSelect.append(") where rownum<=?");
        }
        if (isForUpdate) {
            pagingSelect.append(" ");
            pagingSelect.append(forUpdateClause);
        }
        return pagingSelect.toString();
    }
    
    private int getForUpdateIndex(final String sql) {
        final int forUpdateLastIndex = sql.toLowerCase(Locale.ROOT).lastIndexOf("for update");
        final int lastIndexOfQuote = sql.lastIndexOf(39);
        if (forUpdateLastIndex <= -1) {
            return forUpdateLastIndex;
        }
        if (lastIndexOfQuote == -1) {
            return forUpdateLastIndex;
        }
        if (lastIndexOfQuote > forUpdateLastIndex) {
            return -1;
        }
        return forUpdateLastIndex;
    }
    
    @Override
    public final boolean supportsLimit() {
        return true;
    }
    
    @Override
    public boolean supportsOffset() {
        return this.supportOffset;
    }
    
    @Override
    public boolean bindLimitParametersInReverseOrder() {
        return this.bindLimitParametersInReverseOrder;
    }
    
    @Override
    public boolean useMaxForLimit() {
        return this.useMaxForLimit;
    }
    
    static {
        INSTANCE = new Oracle12LimitHandler();
    }
}
