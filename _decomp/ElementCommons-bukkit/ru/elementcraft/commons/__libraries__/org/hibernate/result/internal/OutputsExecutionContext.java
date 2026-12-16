// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.result.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.CallbackImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;

public class OutputsExecutionContext extends BaseExecutionContext
{
    private final Callback callback;
    
    public OutputsExecutionContext(final SharedSessionContractImplementor session) {
        super(session);
        this.callback = new CallbackImpl();
    }
    
    @Override
    public QueryOptions getQueryOptions() {
        return QueryOptions.READ_WRITE;
    }
    
    @Override
    public Callback getCallback() {
        return this.callback;
    }
}
