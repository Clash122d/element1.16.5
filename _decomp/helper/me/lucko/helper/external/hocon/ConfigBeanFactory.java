// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon;

import me.lucko.helper.external.hocon.impl.ConfigBeanImpl;

public class ConfigBeanFactory
{
    public static <T> T create(final Config config, final Class<T> clazz) {
        return ConfigBeanImpl.createInternal(config, clazz);
    }
}
