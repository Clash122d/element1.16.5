// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;

public class FallbackContainedBean<B> implements ContainedBean<B>, ManagedBean<B>
{
    private final Class<B> beanType;
    private final B beanInstance;
    
    public FallbackContainedBean(final Class<B> beanType, final BeanInstanceProducer producer) {
        this.beanType = beanType;
        this.beanInstance = producer.produceBeanInstance(beanType);
    }
    
    public FallbackContainedBean(final String beanName, final Class<B> beanType, final BeanInstanceProducer producer) {
        this.beanType = beanType;
        this.beanInstance = producer.produceBeanInstance(beanName, beanType);
    }
    
    @Override
    public Class<B> getBeanClass() {
        return this.beanType;
    }
    
    @Override
    public B getBeanInstance() {
        return this.beanInstance;
    }
}
