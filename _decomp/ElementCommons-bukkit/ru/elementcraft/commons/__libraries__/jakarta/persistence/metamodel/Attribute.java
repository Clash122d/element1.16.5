// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel;

import java.lang.reflect.Member;

public interface Attribute<X, Y>
{
    String getName();
    
    PersistentAttributeType getPersistentAttributeType();
    
    ManagedType<X> getDeclaringType();
    
    Class<Y> getJavaType();
    
    Member getJavaMember();
    
    boolean isAssociation();
    
    boolean isCollection();
    
    public enum PersistentAttributeType
    {
        MANY_TO_ONE, 
        ONE_TO_ONE, 
        BASIC, 
        EMBEDDED, 
        MANY_TO_MANY, 
        ONE_TO_MANY, 
        ELEMENT_COLLECTION;
    }
}
