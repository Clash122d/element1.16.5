// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.types;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigType;

public class StringConfigType extends ConfigType<String>
{
    public StringConfigType(final String name) {
        super(name, "value is not a string");
    }
    
    @Override
    protected boolean isConvertibleRawValue(@Nullable final Object rawValue) {
        return rawValue instanceof String || rawValue instanceof Number || rawValue instanceof Boolean || rawValue instanceof Character;
    }
    
    @NotNull
    @Override
    protected String fromRawValue(@NotNull final Object rawValue) {
        return rawValue.toString();
    }
    
    @NotNull
    @Override
    protected Object toRawValue(@NotNull final String configValue) {
        return configValue;
    }
}
