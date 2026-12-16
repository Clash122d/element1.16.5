// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.com.typesafe.config;

import xyz.jpenilla.announcerplus.lib.com.typesafe.config.impl.ConfigBeanImpl;

public class ConfigBeanFactory
{
    public static <T> T create(final Config config, final Class<T> clazz) {
        return ConfigBeanImpl.createInternal(config, clazz);
    }
}
