// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel;

public interface SingularAttribute<X, T> extends Attribute<X, T>, Bindable<T>
{
    boolean isId();
    
    boolean isVersion();
    
    boolean isOptional();
    
    Type<T> getType();
}
