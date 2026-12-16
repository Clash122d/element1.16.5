// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import java.util.stream.Stream;
import java.util.List;
import java.util.stream.Collector;
import org.enginehub.piston.util.ComponentHelper;
import java.util.function.Function;
import org.enginehub.piston.config.ColorConfig;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.inject.InjectedValueAccess;
import java.util.Map;
import java.util.Set;
import com.google.common.collect.ImmutableMap;

public final class MapArgumentConverter<T> implements ArgumentConverter<T>
{
    private final ImmutableMap<String, T> map;
    
    public static MapArgumentConverter<String> forChoices(final Set<String> choices) {
        final ImmutableMap.Builder<String, String> map = (ImmutableMap.Builder<String, String>)ImmutableMap.builder();
        choices.forEach(c -> map.put((Object)c, (Object)c));
        return from((Map<String, String>)map.build());
    }
    
    public static <T> MapArgumentConverter<T> from(final Map<String, T> map) {
        return new MapArgumentConverter<T>(map);
    }
    
    private MapArgumentConverter(final Map<String, T> map) {
        this.map = (ImmutableMap<String, T>)ImmutableMap.copyOf((Map)map);
    }
    
    @Override
    public ConversionResult<T> convert(final String argument, final InjectedValueAccess context) {
        final T result = (T)this.map.get((Object)argument);
        if (result == null) {
            return (ConversionResult<T>)FailedConversion.from(new IllegalArgumentException("Invalid value: " + argument));
        }
        return SuccessfulConversion.fromSingle(result);
    }
    
    @Override
    public Component describeAcceptableArguments() {
        return this.map.keySet().stream().map(ColorConfig.mainText()::wrap).collect((Collector<? super Object, ?, Component>)ComponentHelper.joiningWithBar());
    }
    
    @Override
    public List<String> getSuggestions(final String input, final InjectedValueAccess context) {
        return SuggestionHelper.limitByPrefix(this.map.keySet().stream(), input);
    }
}
