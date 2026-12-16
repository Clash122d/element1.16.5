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
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.BlockingSuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.LongRange;

@API(status = API.Status.STABLE)
public final class LongParser<C> extends NumberParser<C, Long, LongRange> implements BlockingSuggestionProvider.Strings<C>
{
    @API(status = API.Status.STABLE)
    public static final long DEFAULT_MINIMUM = Long.MIN_VALUE;
    @API(status = API.Status.STABLE)
    public static final long DEFAULT_MAXIMUM = Long.MAX_VALUE;
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Long> longParser() {
        return longParser(Long.MIN_VALUE, Long.MAX_VALUE);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Long> longParser(final long minValue) {
        return ParserDescriptor.of((ArgumentParser<C, Long>)new LongParser(minValue, Long.MAX_VALUE), Long.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Long> longParser(final long minValue, final long maxValue) {
        return ParserDescriptor.of((ArgumentParser<C, Long>)new LongParser(minValue, maxValue), Long.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> CommandComponent.Builder<C, Long> longComponent() {
        return CommandComponent.builder().parser(longParser());
    }
    
    public LongParser(final long min, final long max) {
        super(Range.longRange(min, max));
    }
    
    @Override
    public ArgumentParseResult<Long> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        if (!commandInput.isValidLong(this.range())) {
            return ArgumentParseResult.failure(new LongParseException(commandInput.peekString(), this, commandContext));
        }
        return ArgumentParseResult.success(commandInput.readLong());
    }
    
    @Override
    public boolean hasMax() {
        return this.range().maxLong() != Long.MAX_VALUE;
    }
    
    @Override
    public boolean hasMin() {
        return this.range().minLong() != Long.MIN_VALUE;
    }
    
    @Override
    public Iterable<String> stringSuggestions(final CommandContext<C> commandContext, final CommandInput input) {
        return IntegerParser.getSuggestions(this.range(), input);
    }
    
    @API(status = API.Status.STABLE)
    public static final class LongParseException extends NumberParseException
    {
        @API(status = API.Status.STABLE)
        public LongParseException(final String input, final LongParser<?> parser, final CommandContext<?> commandContext) {
            super(input, parser, commandContext);
        }
        
        @Override
        public String numberType() {
            return "long";
        }
    }
}
