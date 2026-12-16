// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel;

import java.util.Set;

public interface IdentifiableType<X> extends ManagedType<X>
{
     <Y> SingularAttribute<? super X, Y> getId(final Class<Y> p0);
    
     <Y> SingularAttribute<X, Y> getDeclaredId(final Class<Y> p0);
    
     <Y> SingularAttribute<? super X, Y> getVersion(final Class<Y> p0);
    
     <Y> SingularAttribute<X, Y> getDeclaredVersion(final Class<Y> p0);
    
    IdentifiableType<? super X> getSupertype();
    
    boolean hasSingleIdAttribute();
    
    boolean hasVersionAttribute();
    
    Set<SingularAttribute<? super X, ?>> getIdClassAttributes();
    
    Type<?> getIdType();
}
