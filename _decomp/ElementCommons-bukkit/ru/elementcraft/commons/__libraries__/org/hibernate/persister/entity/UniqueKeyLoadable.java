// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

@Deprecated
public interface UniqueKeyLoadable extends Loadable
{
    Object loadByUniqueKey(final String p0, final Object p1, final SharedSessionContractImplementor p2);
    
    int getPropertyIndex(final String p0);
}
