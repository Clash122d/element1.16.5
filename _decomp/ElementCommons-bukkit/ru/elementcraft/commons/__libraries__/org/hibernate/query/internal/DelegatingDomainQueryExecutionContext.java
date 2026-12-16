// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;

public class DelegatingDomainQueryExecutionContext implements DomainQueryExecutionContext
{
    private final DomainQueryExecutionContext delegate;
    
    public <R> DelegatingDomainQueryExecutionContext(final DomainQueryExecutionContext delegate) {
        this.delegate = delegate;
    }
    
    @Override
    public QueryOptions getQueryOptions() {
        return this.delegate.getQueryOptions();
    }
    
    @Override
    public QueryParameterBindings getQueryParameterBindings() {
        return this.delegate.getQueryParameterBindings();
    }
    
    @Override
    public Callback getCallback() {
        return this.delegate.getCallback();
    }
    
    @Override
    public boolean hasCallbackActions() {
        return this.delegate.hasCallbackActions();
    }
    
    @Override
    public SharedSessionContractImplementor getSession() {
        return this.delegate.getSession();
    }
}
