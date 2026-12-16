// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;

public class BaseExecutionContext implements ExecutionContext
{
    private final SharedSessionContractImplementor session;
    
    public BaseExecutionContext(final SharedSessionContractImplementor session) {
        this.session = session;
    }
    
    @Override
    public final SharedSessionContractImplementor getSession() {
        return this.session;
    }
    
    @Override
    public final LoadQueryInfluencers getLoadQueryInfluencers() {
        return this.session.getLoadQueryInfluencers();
    }
    
    @Override
    public QueryOptions getQueryOptions() {
        return QueryOptions.NONE;
    }
    
    @Override
    public String getQueryIdentifier(final String sql) {
        return sql;
    }
    
    @Override
    public Callback getCallback() {
        return null;
    }
    
    @Override
    public QueryParameterBindings getQueryParameterBindings() {
        return QueryParameterBindingsImpl.EMPTY;
    }
}
