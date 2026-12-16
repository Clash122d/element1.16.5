// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import java.util.List;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.inject.InjectedValueAccess;

public class ForwardingArgumentConverter<T> implements ArgumentConverter<T>
{
    private final ArgumentConverter<T> delegate;
    
    protected ForwardingArgumentConverter(final ArgumentConverter<T> delegate) {
        this.delegate = delegate;
    }
    
    @Override
    public ConversionResult<T> convert(final String argument, final InjectedValueAccess context) {
        return this.delegate.convert(argument, context);
    }
    
    @Override
    public Component describeAcceptableArguments() {
        return this.delegate.describeAcceptableArguments();
    }
    
    @Override
    public List<String> getSuggestions(final String input, final InjectedValueAccess context) {
        return this.delegate.getSuggestions(input, context);
    }
}
