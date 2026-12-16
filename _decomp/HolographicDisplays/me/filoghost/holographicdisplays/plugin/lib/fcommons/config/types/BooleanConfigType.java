// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.types;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigType;

public class BooleanConfigType extends ConfigType<Boolean>
{
    public BooleanConfigType(final String name) {
        super(name, "value is not a boolean");
    }
    
    @Override
    protected boolean isConvertibleRawValue(@Nullable final Object rawValue) {
        return rawValue instanceof Boolean;
    }
    
    @NotNull
    @Override
    protected Boolean fromRawValue(@NotNull final Object rawValue) {
        return (Boolean)rawValue;
    }
    
    @NotNull
    @Override
    protected Object toRawValue(@NotNull final Boolean configValue) {
        return configValue;
    }
}
