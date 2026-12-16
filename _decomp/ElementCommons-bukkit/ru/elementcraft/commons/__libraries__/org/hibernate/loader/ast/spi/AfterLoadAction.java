// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;

public interface AfterLoadAction
{
    void afterLoad(final Object p0, final EntityMappingType p1, final SharedSessionContractImplementor p2);
    
    @Deprecated(since = "6", forRemoval = true)
    default void afterLoad(final SharedSessionContractImplementor session, final Object entity, final Loadable persister) {
        this.afterLoad(entity, persister, session);
    }
}
