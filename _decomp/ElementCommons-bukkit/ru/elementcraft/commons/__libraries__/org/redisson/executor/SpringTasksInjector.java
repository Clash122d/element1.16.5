// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor;

import org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor;
import org.springframework.beans.factory.BeanFactory;

public class SpringTasksInjector implements TasksInjector
{
    private BeanFactory beanFactory;
    
    public SpringTasksInjector(final BeanFactory beanFactory) {
        this.beanFactory = beanFactory;
    }
    
    @Override
    public void inject(final Object task) {
        final AutowiredAnnotationBeanPostProcessor bpp = new AutowiredAnnotationBeanPostProcessor();
        bpp.setBeanFactory(this.beanFactory);
        bpp.processInjection(task);
    }
}
