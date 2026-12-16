// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SubselectFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;

class ExecutionContextWithSubselectFetchHandler extends BaseExecutionContext
{
    private final SubselectFetch.RegistrationHandler subSelectFetchableKeysHandler;
    
    public ExecutionContextWithSubselectFetchHandler(final SharedSessionContractImplementor session, final SubselectFetch.RegistrationHandler subSelectFetchableKeysHandler) {
        super(session);
        this.subSelectFetchableKeysHandler = subSelectFetchableKeysHandler;
    }
    
    @Override
    public void registerLoadingEntityHolder(final EntityHolder holder) {
        if (this.subSelectFetchableKeysHandler != null) {
            this.subSelectFetchableKeysHandler.addKey(holder);
        }
    }
}
