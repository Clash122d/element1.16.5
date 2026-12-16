// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;

public interface SqmTreatedPath<T, S extends T> extends SqmPathWrapper<T, S>
{
    ManagedDomainType<S> getTreatTarget();
    
    SqmPath<T> getWrappedPath();
}
