// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.common.cwcode.config;

import ru.cwcode.tkach.config.base.Config;
import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.minedi.data.BeanData;
import ru.cwcode.tkach.config.base.manager.ConfigManager;
import ru.cwcode.tkach.minedi.constructor.BeanConstructor;

public class ConfigConstructor implements BeanConstructor
{
    final ConfigManager configManager;
    
    public ConfigConstructor(final ConfigManager configManager) {
        this.configManager = configManager;
    }
    
    @Override
    public <T> T construct(final Class<T> clazz, final BeanData data, final DiApplication application) {
        if (!Config.class.isAssignableFrom(clazz)) {
            return null;
        }
        String configPath = clazz.getSimpleName();
        final ru.cwcode.tkach.minedi.common.cwcode.config.Config annotation = clazz.getAnnotation(ru.cwcode.tkach.minedi.common.cwcode.config.Config.class);
        if (annotation != null && !annotation.path().isEmpty()) {
            configPath = annotation.path();
        }
        return (T)this.configManager.load(configPath, (Class)clazz);
    }
}
