// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;

public class NoCallbackExecutionContext extends BaseExecutionContext
{
    public NoCallbackExecutionContext(final SharedSessionContractImplementor session) {
        super(session);
    }
    
    @Override
    public Callback getCallback() {
        return null;
    }
}
