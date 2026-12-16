// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi;

public class ProvidedInstanceManagedBeanImpl<T> implements ManagedBean<T>
{
    private final T instance;
    
    public ProvidedInstanceManagedBeanImpl(final T instance) {
        if (instance == null) {
            throw new IllegalArgumentException("Bean instance cannot be null");
        }
        this.instance = instance;
    }
    
    @Override
    public Class<T> getBeanClass() {
        return (Class<T>)this.instance.getClass();
    }
    
    @Override
    public T getBeanInstance() {
        return this.instance;
    }
}
