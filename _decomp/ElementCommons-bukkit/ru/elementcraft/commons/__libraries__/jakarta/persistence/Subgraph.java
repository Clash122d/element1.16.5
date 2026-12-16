// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;

public interface Subgraph<T>
{
    void addAttributeNodes(final String... p0);
    
    void addAttributeNodes(final Attribute<T, ?>... p0);
    
     <X> Subgraph<X> addSubgraph(final Attribute<T, X> p0);
    
     <X> Subgraph<? extends X> addSubgraph(final Attribute<T, X> p0, final Class<? extends X> p1);
    
     <X> Subgraph<X> addSubgraph(final String p0);
    
     <X> Subgraph<X> addSubgraph(final String p0, final Class<X> p1);
    
     <X> Subgraph<X> addKeySubgraph(final Attribute<T, X> p0);
    
     <X> Subgraph<? extends X> addKeySubgraph(final Attribute<T, X> p0, final Class<? extends X> p1);
    
     <X> Subgraph<X> addKeySubgraph(final String p0);
    
     <X> Subgraph<X> addKeySubgraph(final String p0, final Class<X> p1);
    
    List<AttributeNode<?>> getAttributeNodes();
    
    Class<T> getClassType();
}
