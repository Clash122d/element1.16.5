// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.config;

import org.springframework.beans.factory.BeanFactory;

public class RedissonNodeConfig extends RedissonNodeFileConfig
{
    private BeanFactory beanFactory;
    
    public RedissonNodeConfig() {
    }
    
    public RedissonNodeConfig(final Config oldConf) {
        super(oldConf);
    }
    
    public RedissonNodeConfig(final RedissonNodeConfig oldConf) {
        super(oldConf);
        this.beanFactory = oldConf.beanFactory;
    }
    
    public BeanFactory getBeanFactory() {
        return this.beanFactory;
    }
    
    public void setBeanFactory(final BeanFactory beanFactory) {
        this.beanFactory = beanFactory;
    }
}
