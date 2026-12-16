// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.configuration;

import java.util.List;

public class ConfigType
{
    public static final ConfigType DEFAULT;
    public static final ConfigType PRESETS;
    public static final ConfigType LANGUAGE;
    private final String string;
    
    public ConfigType(final String string) {
        try {
            this.string = string;
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    @Override
    public String toString() {
        return this.string;
    }
    
    public static List<ConfigType> values() {
        try {
            return List.of(ConfigType.DEFAULT, ConfigType.PRESETS, ConfigType.LANGUAGE);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    static {
        DEFAULT = new ConfigType("Default");
        PRESETS = new ConfigType("Presets");
        LANGUAGE = new ConfigType("Language");
    }
}
