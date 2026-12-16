// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

public interface Parameter<T>
{
    String getName();
    
    Integer getPosition();
    
    Class<T> getParameterType();
}
