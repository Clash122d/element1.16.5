// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.types;

import java.util.Iterator;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigType;

public class ListConfigType<E> extends ConfigType<List<E>>
{
    private final ConfigType<E> elementType;
    
    public ListConfigType(final String name, final ConfigType<E> elementType) {
        super(name, "value is not a list");
        this.elementType = elementType;
    }
    
    @Override
    protected boolean isConvertibleRawValue(@Nullable final Object rawValue) {
        return rawValue instanceof List;
    }
    
    @NotNull
    @Override
    protected List<E> fromRawValue(@NotNull final Object rawValue) {
        final List<E> configValue = new ArrayList<E>();
        for (final Object rawElement : (List)rawValue) {
            final E configElement = ConfigType.fromRawValueOrNull(this.elementType, rawElement);
            if (configElement != null) {
                configValue.add(configElement);
            }
        }
        return configValue;
    }
    
    @NotNull
    @Override
    protected Object toRawValue(@NotNull final List<E> configValue) {
        final List<Object> rawValue = new ArrayList<Object>();
        for (final E configElement : configValue) {
            if (configElement != null) {
                rawValue.add(ConfigType.toRawValue(this.elementType, configElement));
            }
            else {
                rawValue.add(null);
            }
        }
        return rawValue;
    }
}
