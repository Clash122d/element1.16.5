// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.common.cwcode.config;

import ru.cwcode.tkach.minedi.data.BeanData;
import java.util.Optional;
import ru.cwcode.tkach.config.base.Config;
import ru.cwcode.tkach.minedi.constructor.BeanConstructorImpl;
import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class ConfigCreator extends ru.cwcode.tkach.config.base.manager.ConfigCreator<YmlConfig>
{
    final DiApplication application;
    final BeanConstructorImpl beanConstructor;
    
    public ConfigCreator(final DiApplication application) {
        this.application = application;
        this.beanConstructor = new BeanConstructorImpl();
    }
    
    protected <V extends Config<YmlConfig>> Optional<V> createInstance(final Class<V> configClass) {
        final Class<?> objectClass = configClass;
        final BeanData beanData = this.application.getContainer().getData(configClass);
        if (beanData == null) {
            return super.createInstance((Class)configClass);
        }
        return Optional.ofNullable((V)this.beanConstructor.construct(objectClass, beanData, this.application));
    }
}
