// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.types;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.function.Function;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigType;

public class NumberConfigType<T extends Number> extends ConfigType<T>
{
    private final Function<Number, T> toTypeFunction;
    
    public NumberConfigType(final String name, final Function<Number, T> toTypeFunction) {
        super(name, "value is not a number");
        this.toTypeFunction = toTypeFunction;
    }
    
    @Override
    protected boolean isConvertibleRawValue(@Nullable final Object rawValue) {
        return rawValue instanceof Number;
    }
    
    @NotNull
    @Override
    protected T fromRawValue(@NotNull final Object rawValue) {
        return this.toTypeFunction.apply((Number)rawValue);
    }
    
    @NotNull
    @Override
    protected Object toRawValue(@NotNull final T configValue) {
        return configValue;
    }
}
