// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.AfterLoadAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;

public class CallbackNoOp implements Callback
{
    public static final CallbackNoOp NO_OP_CALLBACK;
    
    @Override
    public void registerAfterLoadAction(final AfterLoadAction afterLoadAction) {
    }
    
    @Override
    public void invokeAfterLoadActions(final Object entity, final EntityMappingType entityMappingType, final SharedSessionContractImplementor session) {
    }
    
    @Override
    public boolean hasAfterLoadActions() {
        return false;
    }
    
    static {
        NO_OP_CALLBACK = new CallbackNoOp();
    }
}
