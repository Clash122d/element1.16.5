// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon;

import java.util.Map;
import me.lucko.helper.external.hocon.impl.ConfigImpl;

public final class ConfigValueFactory
{
    private ConfigValueFactory() {
    }
    
    public static ConfigValue fromAnyRef(final Object object, final String originDescription) {
        return ConfigImpl.fromAnyRef(object, originDescription);
    }
    
    public static ConfigObject fromMap(final Map<String, ?> values, final String originDescription) {
        return (ConfigObject)fromAnyRef(values, originDescription);
    }
    
    public static ConfigList fromIterable(final Iterable<?> values, final String originDescription) {
        return (ConfigList)fromAnyRef(values, originDescription);
    }
    
    public static ConfigValue fromAnyRef(final Object object) {
        return fromAnyRef(object, null);
    }
    
    public static ConfigObject fromMap(final Map<String, ?> values) {
        return fromMap(values, null);
    }
    
    public static ConfigList fromIterable(final Iterable<?> values) {
        return fromIterable(values, null);
    }
}
