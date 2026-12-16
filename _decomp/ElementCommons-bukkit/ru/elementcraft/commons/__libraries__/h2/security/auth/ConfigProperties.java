// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security.auth;

import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;
import java.util.HashMap;

public class ConfigProperties
{
    private HashMap<String, String> properties;
    
    public ConfigProperties() {
        this.properties = new HashMap<String, String>();
    }
    
    public ConfigProperties(final PropertyConfig... a) {
        this((a == null) ? null : Arrays.asList(a));
    }
    
    public ConfigProperties(final Collection<PropertyConfig> collection) {
        this.properties = new HashMap<String, String>();
        if (collection != null) {
            for (final PropertyConfig propertyConfig : collection) {
                if (this.properties.putIfAbsent(propertyConfig.getName(), propertyConfig.getValue()) != null) {
                    throw new AuthConfigException("duplicate property " + propertyConfig.getName());
                }
            }
        }
    }
    
    public String getStringValue(final String key, final String s) {
        final String s2 = this.properties.get(key);
        if (s2 == null) {
            return s;
        }
        return s2;
    }
    
    public String getStringValue(final String s) {
        final String s2 = this.properties.get(s);
        if (s2 == null) {
            throw new AuthConfigException("missing config property " + s);
        }
        return s2;
    }
    
    public int getIntValue(final String key, final int n) {
        final String s = this.properties.get(key);
        if (s == null) {
            return n;
        }
        return Integer.parseInt(s);
    }
    
    public int getIntValue(final String s) {
        final String s2 = this.properties.get(s);
        if (s2 == null) {
            throw new AuthConfigException("missing config property " + s);
        }
        return Integer.parseInt(s2);
    }
    
    public boolean getBooleanValue(final String key, final boolean b) {
        final String s = this.properties.get(key);
        if (s == null) {
            return b;
        }
        return Utils.parseBoolean(s, b, true);
    }
}
