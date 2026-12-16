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
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.ShortRange;

@API(status = API.Status.STABLE)
public final class ShortParser<C> extends NumberParser<C, Short, ShortRange> implements BlockingSuggestionProvider.Strings<C>
{
    @API(status = API.Status.STABLE)
    public static final short DEFAULT_MINIMUM = Short.MIN_VALUE;
    @API(status = API.Status.STABLE)
    public static final short DEFAULT_MAXIMUM = Short.MAX_VALUE;
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Short> shortParser() {
        return shortParser((short)(-32768), (short)32767);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Short> shortParser(final short minValue) {
        return ParserDescriptor.of((ArgumentParser<C, Short>)new ShortParser(minValue, (short)32767), Short.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Short> shortParser(final short minValue, final short maxValue) {
        return ParserDescriptor.of((ArgumentParser<C, Short>)new ShortParser(minValue, maxValue), Short.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> CommandComponent.Builder<C, Short> shortComponent() {
        return CommandComponent.builder().parser(shortParser());
    }
    
    public ShortParser(final short min, final short max) {
        super(Range.shortRange(min, max));
    }
    
    @Override
    public ArgumentParseResult<Short> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        if (!commandInput.isValidShort(this.range())) {
            return ArgumentParseResult.failure(new ShortParseException(commandInput.peekString(), this, commandContext));
        }
        return ArgumentParseResult.success(commandInput.readShort());
    }
    
    @Override
    public boolean hasMax() {
        return this.range().maxShort() != 32767;
    }
    
    @Override
    public boolean hasMin() {
        return this.range().minShort() != -32768;
    }
    
    @Override
    public Iterable<String> stringSuggestions(final CommandContext<C> commandContext, final CommandInput input) {
        return IntegerParser.getSuggestions(this.range(), input);
    }
    
    @API(status = API.Status.STABLE)
    public static final class ShortParseException extends NumberParseException
    {
        @API(status = API.Status.STABLE)
        public ShortParseException(final String input, final ShortParser<?> parser, final CommandContext<?> commandContext) {
            super(input, parser, commandContext);
        }
        
        @Override
        public String numberType() {
            return "short";
        }
    }
}
