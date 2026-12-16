// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.types;

import java.util.Iterator;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigValue;
import java.util.List;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigType;

public class WrappedListConfigType extends ConfigType<List<ConfigValue>>
{
    public WrappedListConfigType(final String name) {
        super(name, "value is not a list");
    }
    
    @Override
    protected boolean isConvertibleRawValue(@Nullable final Object rawValue) {
        return rawValue instanceof List;
    }
    
    @NotNull
    @Override
    protected List<ConfigValue> fromRawValue(@NotNull final Object rawValue) {
        final List<ConfigValue> configValue = new ArrayList<ConfigValue>();
        for (final Object element : (List)rawValue) {
            configValue.add(ConfigType.wrapRawValue(element));
        }
        return configValue;
    }
    
    @NotNull
    @Override
    protected Object toRawValue(@NotNull final List<ConfigValue> configValue) {
        final List<Object> rawValue = new ArrayList<Object>();
        for (final ConfigValue element : configValue) {
            rawValue.add(ConfigType.getRawValue(element));
        }
        return rawValue;
    }
}
