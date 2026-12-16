// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel;

public interface Type<X>
{
    PersistenceType getPersistenceType();
    
    Class<X> getJavaType();
    
    public enum PersistenceType
    {
        ENTITY, 
        EMBEDDABLE, 
        MAPPED_SUPERCLASS, 
        BASIC;
    }
}
