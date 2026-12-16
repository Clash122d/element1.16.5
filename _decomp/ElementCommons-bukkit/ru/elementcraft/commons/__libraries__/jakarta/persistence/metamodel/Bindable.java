// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel;

public interface Bindable<T>
{
    BindableType getBindableType();
    
    Class<T> getBindableJavaType();
    
    public enum BindableType
    {
        SINGULAR_ATTRIBUTE, 
        PLURAL_ATTRIBUTE, 
        ENTITY_TYPE;
    }
}
