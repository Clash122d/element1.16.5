// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi;

public interface ManagedBean<T>
{
    Class<T> getBeanClass();
    
    T getBeanInstance();
}
