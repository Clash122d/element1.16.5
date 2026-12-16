// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel;

public interface PluralAttribute<X, C, E> extends Attribute<X, C>, Bindable<E>
{
    CollectionType getCollectionType();
    
    Type<E> getElementType();
    
    public enum CollectionType
    {
        COLLECTION, 
        SET, 
        LIST, 
        MAP;
    }
}
