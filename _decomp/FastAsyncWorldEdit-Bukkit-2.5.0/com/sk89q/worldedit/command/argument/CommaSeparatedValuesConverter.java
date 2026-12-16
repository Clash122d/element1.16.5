// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import java.util.Iterator;
import java.util.Collection;
import org.enginehub.piston.converter.SuccessfulConversion;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.converter.ConversionResult;
import com.google.common.collect.Iterables;
import java.util.List;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import org.enginehub.piston.converter.ArgumentConverter;

public class CommaSeparatedValuesConverter<T> implements ArgumentConverter<T>
{
    private static final Splitter COMMA;
    private final ArgumentConverter<T> delegate;
    private final int maximum;
    
    public static <T> CommaSeparatedValuesConverter<T> wrap(final ArgumentConverter<T> delegate) {
        return wrapAndLimit(delegate, -1);
    }
    
    public static <T> CommaSeparatedValuesConverter<T> wrapAndLimit(final ArgumentConverter<T> delegate, final int maximum) {
        return new CommaSeparatedValuesConverter<T>(delegate, maximum);
    }
    
    private CommaSeparatedValuesConverter(final ArgumentConverter<T> delegate, final int maximum) {
        Preconditions.checkArgument(maximum == -1 || maximum > 1, (Object)"Maximum must be bigger than 1, or exactly -1");
        this.delegate = delegate;
        this.maximum = maximum;
    }
    
    @Override
    public Component describeAcceptableArguments() {
        final TextComponent.Builder result = TextComponent.builder("");
        if (this.maximum > -1) {
            ((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)result).append(TextComponent.of("up to "))).append(TextComponent.of(this.maximum)).append(TextComponent.space());
        }
        ((ComponentBuilder<C, TextComponent.Builder>)result).append(TextComponent.of("comma separated values of: ")).append(this.delegate.describeAcceptableArguments());
        return ((ComponentBuilder<Component, B>)result).build();
    }
    
    @Override
    public List<String> getSuggestions(final String input, final InjectedValueAccess context) {
        final String lastInput = (String)Iterables.getLast(CommaSeparatedValuesConverter.COMMA.split((CharSequence)input), (Object)"");
        assert lastInput != null;
        return this.delegate.getSuggestions(lastInput, context);
    }
    
    @Override
    public ConversionResult<T> convert(final String argument, final InjectedValueAccess context) {
        final ImmutableList.Builder<T> result = (ImmutableList.Builder<T>)ImmutableList.builder();
        for (final String input : CommaSeparatedValuesConverter.COMMA.split((CharSequence)argument)) {
            final ConversionResult<T> temp = this.delegate.convert(input, context);
            if (!temp.isSuccessful()) {
                return temp;
            }
            result.addAll((Iterable)temp.get());
        }
        return (ConversionResult<T>)SuccessfulConversion.from((Collection<Object>)result.build());
    }
    
    static {
        COMMA = Splitter.on(',');
    }
}
