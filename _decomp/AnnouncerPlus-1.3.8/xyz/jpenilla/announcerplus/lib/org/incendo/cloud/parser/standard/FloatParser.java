// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.NumberParseException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.Range;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.FloatRange;

@API(status = API.Status.STABLE)
public final class FloatParser<C> extends NumberParser<C, Float, FloatRange>
{
    @API(status = API.Status.STABLE)
    public static final float DEFAULT_MINIMUM = Float.NEGATIVE_INFINITY;
    @API(status = API.Status.STABLE)
    public static final float DEFAULT_MAXIMUM = Float.POSITIVE_INFINITY;
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Float> floatParser() {
        return floatParser(Float.NEGATIVE_INFINITY, Float.POSITIVE_INFINITY);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Float> floatParser(final float minValue) {
        return ParserDescriptor.of((ArgumentParser<C, Float>)new FloatParser(minValue, Float.POSITIVE_INFINITY), Float.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Float> floatParser(final float minValue, final float maxValue) {
        return ParserDescriptor.of((ArgumentParser<C, Float>)new FloatParser(minValue, maxValue), Float.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> CommandComponent.Builder<C, Float> floatComponent() {
        return CommandComponent.builder().parser(floatParser());
    }
    
    public FloatParser(final float min, final float max) {
        super(Range.floatRange(min, max));
    }
    
    @Override
    public ArgumentParseResult<Float> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        if (!commandInput.isValidFloat(this.range())) {
            return ArgumentParseResult.failure(new FloatParseException(commandInput.peekString(), this, commandContext));
        }
        return ArgumentParseResult.success(commandInput.readFloat());
    }
    
    @Override
    public boolean hasMax() {
        return this.range().maxFloat() != Float.POSITIVE_INFINITY;
    }
    
    @Override
    public boolean hasMin() {
        return this.range().minFloat() != Float.NEGATIVE_INFINITY;
    }
    
    @API(status = API.Status.STABLE)
    public static final class FloatParseException extends NumberParseException
    {
        @API(status = API.Status.STABLE)
        public FloatParseException(final String input, final FloatParser<?> parser, final CommandContext<?> commandContext) {
            super(input, parser, commandContext);
        }
        
        @Override
        public String numberType() {
            return "float";
        }
    }
}
