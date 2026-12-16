// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

public interface TupleElement<X>
{
    Class<? extends X> getJavaType();
    
    String getAlias();
}
