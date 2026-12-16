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
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.DoubleRange;

@API(status = API.Status.STABLE)
public final class DoubleParser<C> extends NumberParser<C, Double, DoubleRange>
{
    @API(status = API.Status.STABLE)
    public static final double DEFAULT_MINIMUM = Double.NEGATIVE_INFINITY;
    @API(status = API.Status.STABLE)
    public static final double DEFAULT_MAXIMUM = Double.POSITIVE_INFINITY;
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Double> doubleParser() {
        return doubleParser(Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Double> doubleParser(final double minValue) {
        return ParserDescriptor.of((ArgumentParser<C, Double>)new DoubleParser(minValue, Double.POSITIVE_INFINITY), Double.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Double> doubleParser(final double minValue, final double maxValue) {
        return ParserDescriptor.of((ArgumentParser<C, Double>)new DoubleParser(minValue, maxValue), Double.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> CommandComponent.Builder<C, Double> doubleComponent() {
        return CommandComponent.builder().parser(doubleParser());
    }
    
    public DoubleParser(final double min, final double max) {
        super(Range.doubleRange(min, max));
    }
    
    @Override
    public ArgumentParseResult<Double> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        if (!commandInput.isValidDouble(this.range())) {
            return ArgumentParseResult.failure(new DoubleParseException(commandInput.peekString(), this, commandContext));
        }
        return ArgumentParseResult.success(commandInput.readDouble());
    }
    
    @Override
    public boolean hasMax() {
        return this.range().maxDouble() != Double.POSITIVE_INFINITY;
    }
    
    @Override
    public boolean hasMin() {
        return this.range().minDouble() != Double.NEGATIVE_INFINITY;
    }
    
    @API(status = API.Status.STABLE)
    public static final class DoubleParseException extends NumberParseException
    {
        @API(status = API.Status.STABLE)
        public DoubleParseException(final String input, final DoubleParser<?> parser, final CommandContext<?> commandContext) {
            super(input, parser, commandContext);
        }
        
        @Override
        public String numberType() {
            return "double";
        }
    }
}
