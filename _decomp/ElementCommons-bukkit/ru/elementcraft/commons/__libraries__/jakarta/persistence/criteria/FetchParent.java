// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import java.util.Set;

public interface FetchParent<Z, X>
{
    Set<Fetch<X, ?>> getFetches();
    
     <Y> Fetch<X, Y> fetch(final SingularAttribute<? super X, Y> p0);
    
     <Y> Fetch<X, Y> fetch(final SingularAttribute<? super X, Y> p0, final JoinType p1);
    
     <Y> Fetch<X, Y> fetch(final PluralAttribute<? super X, ?, Y> p0);
    
     <Y> Fetch<X, Y> fetch(final PluralAttribute<? super X, ?, Y> p0, final JoinType p1);
    
     <X, Y> Fetch<X, Y> fetch(final String p0);
    
     <X, Y> Fetch<X, Y> fetch(final String p0, final JoinType p1);
}
