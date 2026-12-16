// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;

public interface SingleIdEntityLoader<T> extends SingleEntityLoader<T>
{
    T load(final Object p0, final LockOptions p1, final Boolean p2, final SharedSessionContractImplementor p3);
    
    T load(final Object p0, final Object p1, final LockOptions p2, final Boolean p3, final SharedSessionContractImplementor p4);
    
    default T load(final Object pkValue, final Object entityInstance, final LockOptions lockOptions, final SharedSessionContractImplementor session) {
        return this.load(pkValue, entityInstance, lockOptions, null, session);
    }
    
    Object[] loadDatabaseSnapshot(final Object p0, final SharedSessionContractImplementor p1);
}
