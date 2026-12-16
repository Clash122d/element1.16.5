// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import java.util.Map;

public interface AttributeNode<T>
{
    String getAttributeName();
    
    Map<Class, Subgraph> getSubgraphs();
    
    Map<Class, Subgraph> getKeySubgraphs();
}
