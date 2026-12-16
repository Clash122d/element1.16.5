// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SqlOmittingQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;

public class SqmJdbcExecutionContextAdapter extends BaseExecutionContext
{
    private final DomainQueryExecutionContext sqmExecutionContext;
    private final QueryOptions queryOptions;
    
    public static SqmJdbcExecutionContextAdapter omittingLockingAndPaging(final DomainQueryExecutionContext sqmExecutionContext) {
        return new SqmJdbcExecutionContextAdapter(sqmExecutionContext);
    }
    
    public static SqmJdbcExecutionContextAdapter usingLockingAndPaging(final DomainQueryExecutionContext sqmExecutionContext) {
        return new SqmJdbcExecutionContextAdapter(sqmExecutionContext, sqmExecutionContext.getQueryOptions());
    }
    
    private SqmJdbcExecutionContextAdapter(final DomainQueryExecutionContext sqmExecutionContext) {
        this(sqmExecutionContext, SqlOmittingQueryOptions.omitSqlQueryOptions(sqmExecutionContext.getQueryOptions()));
    }
    
    private SqmJdbcExecutionContextAdapter(final DomainQueryExecutionContext sqmExecutionContext, final QueryOptions queryOptions) {
        super(sqmExecutionContext.getSession());
        this.sqmExecutionContext = sqmExecutionContext;
        this.queryOptions = queryOptions;
    }
    
    public SqmJdbcExecutionContextAdapter(final DomainQueryExecutionContext sqmExecutionContext, final JdbcOperationQuerySelect jdbcSelect) {
        this(sqmExecutionContext, SqlOmittingQueryOptions.omitSqlQueryOptions(sqmExecutionContext.getQueryOptions(), jdbcSelect));
    }
    
    @Override
    public QueryOptions getQueryOptions() {
        return this.queryOptions;
    }
    
    @Override
    public QueryParameterBindings getQueryParameterBindings() {
        return this.sqmExecutionContext.getQueryParameterBindings();
    }
    
    @Override
    public Callback getCallback() {
        return this.sqmExecutionContext.getCallback();
    }
    
    @Override
    public boolean hasCallbackActions() {
        return this.sqmExecutionContext.hasCallbackActions();
    }
    
    @Override
    public boolean hasQueryExecutionToBeAddedToStatistics() {
        return true;
    }
    
    @Override
    public boolean upgradeLocks() {
        return true;
    }
}
