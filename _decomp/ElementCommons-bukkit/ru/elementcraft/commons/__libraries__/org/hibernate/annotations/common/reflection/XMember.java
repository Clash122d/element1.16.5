// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection;

import java.util.Collection;

public interface XMember extends XAnnotatedElement
{
    XClass getDeclaringClass();
    
    String getName();
    
    boolean isCollection();
    
    boolean isArray();
    
    Class<? extends Collection> getCollectionClass();
    
    XClass getType();
    
    XClass getElementClass();
    
    XClass getClassOrElementClass();
    
    XClass getMapKey();
    
    int getModifiers();
    
    void setAccessible(final boolean p0);
    
    Object invoke(final Object p0, final Object... p1);
    
    Object invoke(final Object p0);
    
    boolean isTypeResolved();
}
