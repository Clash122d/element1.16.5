// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel;

import java.util.Set;

public interface ManagedType<X> extends Type<X>
{
    Set<Attribute<? super X, ?>> getAttributes();
    
    Set<Attribute<X, ?>> getDeclaredAttributes();
    
     <Y> SingularAttribute<? super X, Y> getSingularAttribute(final String p0, final Class<Y> p1);
    
     <Y> SingularAttribute<X, Y> getDeclaredSingularAttribute(final String p0, final Class<Y> p1);
    
    Set<SingularAttribute<? super X, ?>> getSingularAttributes();
    
    Set<SingularAttribute<X, ?>> getDeclaredSingularAttributes();
    
     <E> CollectionAttribute<? super X, E> getCollection(final String p0, final Class<E> p1);
    
     <E> CollectionAttribute<X, E> getDeclaredCollection(final String p0, final Class<E> p1);
    
     <E> SetAttribute<? super X, E> getSet(final String p0, final Class<E> p1);
    
     <E> SetAttribute<X, E> getDeclaredSet(final String p0, final Class<E> p1);
    
     <E> ListAttribute<? super X, E> getList(final String p0, final Class<E> p1);
    
     <E> ListAttribute<X, E> getDeclaredList(final String p0, final Class<E> p1);
    
     <K, V> MapAttribute<? super X, K, V> getMap(final String p0, final Class<K> p1, final Class<V> p2);
    
     <K, V> MapAttribute<X, K, V> getDeclaredMap(final String p0, final Class<K> p1, final Class<V> p2);
    
    Set<PluralAttribute<? super X, ?, ?>> getPluralAttributes();
    
    Set<PluralAttribute<X, ?, ?>> getDeclaredPluralAttributes();
    
    Attribute<? super X, ?> getAttribute(final String p0);
    
    Attribute<X, ?> getDeclaredAttribute(final String p0);
    
    SingularAttribute<? super X, ?> getSingularAttribute(final String p0);
    
    SingularAttribute<X, ?> getDeclaredSingularAttribute(final String p0);
    
    CollectionAttribute<? super X, ?> getCollection(final String p0);
    
    CollectionAttribute<X, ?> getDeclaredCollection(final String p0);
    
    SetAttribute<? super X, ?> getSet(final String p0);
    
    SetAttribute<X, ?> getDeclaredSet(final String p0);
    
    ListAttribute<? super X, ?> getList(final String p0);
    
    ListAttribute<X, ?> getDeclaredList(final String p0);
    
    MapAttribute<? super X, ?, ?> getMap(final String p0);
    
    MapAttribute<X, ?, ?> getDeclaredMap(final String p0);
}
