// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;

public class SqlOmittingQueryOptions extends DelegatingQueryOptions
{
    private final boolean omitLimit;
    private final boolean omitLocks;
    private final ListResultsConsumer.UniqueSemantic uniqueSemantic;
    
    public SqlOmittingQueryOptions(final QueryOptions queryOptions, final boolean omitLimit, final boolean omitLocks) {
        super(queryOptions);
        this.omitLimit = omitLimit;
        this.omitLocks = omitLocks;
        this.uniqueSemantic = null;
    }
    
    public SqlOmittingQueryOptions(final QueryOptions queryOptions, final boolean omitLimit, final boolean omitLocks, final ListResultsConsumer.UniqueSemantic semantic) {
        super(queryOptions);
        this.omitLimit = omitLimit;
        this.omitLocks = omitLocks;
        this.uniqueSemantic = semantic;
    }
    
    public static QueryOptions omitSqlQueryOptions(final QueryOptions originalOptions) {
        return omitSqlQueryOptions(originalOptions, true, true);
    }
    
    public static QueryOptions omitSqlQueryOptions(final QueryOptions originalOptions, final JdbcOperationQuerySelect select) {
        return omitSqlQueryOptions(originalOptions, !select.usesLimitParameters(), false);
    }
    
    public static QueryOptions omitSqlQueryOptions(final QueryOptions originalOptions, final boolean omitLimit, final boolean omitLocks) {
        final Limit limit = originalOptions.getLimit();
        if (originalOptions.getLockOptions().isEmpty() && (!omitLimit || limit == null || limit.isEmpty())) {
            return originalOptions;
        }
        if (!omitLocks && (!omitLimit || limit == null || limit.isEmpty())) {
            return originalOptions;
        }
        return new SqlOmittingQueryOptions(originalOptions, omitLimit, omitLocks);
    }
    
    public static QueryOptions omitSqlQueryOptionsWithUniqueSemanticFilter(final QueryOptions originalOptions, final boolean omitLimit, final boolean omitLocks) {
        final Limit limit = originalOptions.getLimit();
        if (originalOptions.getLockOptions().isEmpty() && (!omitLimit || limit == null || limit.isEmpty())) {
            return originalOptions;
        }
        if (!omitLocks && (!omitLimit || limit == null || limit.isEmpty())) {
            return originalOptions;
        }
        return new SqlOmittingQueryOptions(originalOptions, omitLimit, omitLocks, ListResultsConsumer.UniqueSemantic.FILTER);
    }
    
    @Override
    public LockOptions getLockOptions() {
        return this.omitLocks ? LockOptions.NONE : super.getLockOptions();
    }
    
    @Override
    public Integer getFetchSize() {
        return null;
    }
    
    @Override
    public Limit getLimit() {
        return this.omitLimit ? Limit.NONE : super.getLimit();
    }
    
    @Override
    public Integer getFirstRow() {
        return this.omitLimit ? null : super.getFirstRow();
    }
    
    @Override
    public Integer getMaxRows() {
        return this.omitLimit ? null : super.getMaxRows();
    }
    
    @Override
    public Limit getEffectiveLimit() {
        return this.omitLimit ? Limit.NONE : super.getEffectiveLimit();
    }
    
    @Override
    public boolean hasLimit() {
        return !this.omitLimit && super.hasLimit();
    }
    
    @Override
    public ListResultsConsumer.UniqueSemantic getUniqueSemantic() {
        return this.uniqueSemantic;
    }
}
