// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import java.util.List;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;

public class SimpleArgumentConverter<T> implements ArgumentConverter<T>
{
    private final Converter<T> converter;
    private final Component description;
    
    public static <T> SimpleArgumentConverter<T> from(final Converter<T> converter, final String description) {
        return from(converter, TextComponent.of(description));
    }
    
    public static <T> SimpleArgumentConverter<T> from(final Converter<T> converter, final Component description) {
        return new SimpleArgumentConverter<T>(converter, description);
    }
    
    private SimpleArgumentConverter(final Converter<T> converter, final Component description) {
        this.converter = converter;
        this.description = description;
    }
    
    @Override
    public ConversionResult<T> convert(final String argument, final InjectedValueAccess context) {
        return this.converter.convert(argument, context);
    }
    
    @Override
    public Component describeAcceptableArguments() {
        return this.description;
    }
    
    public ArgumentConverter<T> withSuggestions(final SuggestionProvider suggestions) {
        return new ForwardingArgumentConverter<T>(this) {
            @Override
            public List<String> getSuggestions(final String input, final InjectedValueAccess context) {
                return suggestions.getSuggestions(input, context);
            }
        };
    }
}
