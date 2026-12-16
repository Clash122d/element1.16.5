// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;

public interface SingleEntityLoader<T> extends EntityLoader
{
    EntityMappingType getLoadable();
    
    T load(final Object p0, final LockOptions p1, final Boolean p2, final SharedSessionContractImplementor p3);
}
