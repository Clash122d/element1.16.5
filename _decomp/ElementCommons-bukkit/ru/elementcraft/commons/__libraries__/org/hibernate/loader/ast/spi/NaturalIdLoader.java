// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface NaturalIdLoader<T> extends EntityLoader, MultiKeyLoader
{
    T load(final Object p0, final NaturalIdLoadOptions p1, final SharedSessionContractImplementor p2);
    
    Object resolveNaturalIdToId(final Object p0, final SharedSessionContractImplementor p1);
    
    Object resolveIdToNaturalId(final Object p0, final SharedSessionContractImplementor p1);
}
