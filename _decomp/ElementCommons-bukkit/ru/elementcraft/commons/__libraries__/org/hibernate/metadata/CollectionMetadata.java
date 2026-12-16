// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metadata;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;

@Deprecated(since = "6.0")
public interface CollectionMetadata
{
    Type getKeyType();
    
    Type getElementType();
    
    Type getIndexType();
    
    boolean hasIndex();
    
    String getRole();
    
    boolean isArray();
    
    boolean isPrimitiveArray();
    
    boolean isLazy();
}
