// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.typesafe.config;

import ru.elementcraft.commons.__libraries__.com.typesafe.config.impl.ConfigBeanImpl;

public class ConfigBeanFactory
{
    public static <T> T create(final Config config, final Class<T> clazz) {
        return ConfigBeanImpl.createInternal(config, clazz);
    }
}
