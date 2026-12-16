// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.exception;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import java.util.stream.Stream;
import org.enginehub.piston.converter.FailedConversionMapper;
import org.enginehub.piston.CommandParseResult;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.converter.FailedConversion;
import org.enginehub.piston.converter.ArgumentConverter;

public class ConversionFailedException extends UsageException
{
    private final ArgumentConverter<?> converter;
    private final FailedConversion<?> conversion;
    
    private static Component getMessage(final Component conversionTarget, final ArgumentConverter<?> converter, final FailedConversion<?> conversion) {
        final TextComponent.Builder builder = ((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder("")).append(TextComponent.of("Invalid value for "))).append(conversionTarget);
        if (conversion.getError().getMessage() != null) {
            builder.append(TextComponent.of(" (" + conversion.getError().getMessage() + ")"));
        }
        return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)builder).append(TextComponent.of(", acceptable values are "))).append(converter.describeAcceptableArguments())).build();
    }
    
    public ConversionFailedException(final CommandParseResult parseResult, final Component conversionTarget, final ArgumentConverter<?> converter, final FailedConversion<?> conversion) {
        super(getMessage(conversionTarget, converter, conversion), parseResult);
        this.converter = converter;
        this.conversion = conversion;
        FailedConversionMapper.mapOnto(() -> this, conversion);
    }
    
    public FailedConversion<?> getConversion() {
        return this.conversion;
    }
    
    public Stream<Throwable> getAllErrors() {
        return Stream.concat((Stream<? extends Throwable>)Stream.of(this.getCause()), (Stream<? extends Throwable>)Stream.of((T[])this.getSuppressed()));
    }
    
    public ArgumentConverter<?> getConverter() {
        return this.converter;
    }
}
