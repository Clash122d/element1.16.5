// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.AfterLoadAction;

public interface Callback
{
    void registerAfterLoadAction(final AfterLoadAction p0);
    
    void invokeAfterLoadActions(final Object p0, final EntityMappingType p1, final SharedSessionContractImplementor p2);
    
    @Deprecated(since = "6", forRemoval = true)
    default void invokeAfterLoadActions(final SharedSessionContractImplementor session, final Object entity, final Loadable persister) {
        this.invokeAfterLoadActions(entity, persister, session);
    }
    
    boolean hasAfterLoadActions();
}
