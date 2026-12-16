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
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.ByteRange;

@API(status = API.Status.STABLE)
public final class ByteParser<C> extends NumberParser<C, Byte, ByteRange> implements BlockingSuggestionProvider.Strings<C>
{
    @API(status = API.Status.STABLE)
    public static final byte DEFAULT_MINIMUM = Byte.MIN_VALUE;
    @API(status = API.Status.STABLE)
    public static final byte DEFAULT_MAXIMUM = Byte.MAX_VALUE;
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Byte> byteParser() {
        return byteParser((byte)(-128), (byte)127);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Byte> byteParser(final byte minValue) {
        return ParserDescriptor.of((ArgumentParser<C, Byte>)new ByteParser(minValue, (byte)127), Byte.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Byte> byteParser(final byte minValue, final byte maxValue) {
        return ParserDescriptor.of((ArgumentParser<C, Byte>)new ByteParser(minValue, maxValue), Byte.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> CommandComponent.Builder<C, Byte> byteComponent() {
        return CommandComponent.builder().parser(byteParser());
    }
    
    public ByteParser(final byte min, final byte max) {
        super(Range.byteRange(min, max));
    }
    
    @Override
    public ArgumentParseResult<Byte> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        if (!commandInput.isValidByte(this.range())) {
            return ArgumentParseResult.failure(new ByteParseException(commandInput.peekString(), this, commandContext));
        }
        return ArgumentParseResult.success(commandInput.readByte());
    }
    
    @Override
    public boolean hasMax() {
        return this.range().maxByte() != 127;
    }
    
    @Override
    public boolean hasMin() {
        return this.range().minByte() != -128;
    }
    
    @Override
    public Iterable<String> stringSuggestions(final CommandContext<C> commandContext, final CommandInput input) {
        return IntegerParser.getSuggestions(this.range(), input);
    }
    
    @API(status = API.Status.STABLE)
    public static final class ByteParseException extends NumberParseException
    {
        @API(status = API.Status.STABLE)
        public ByteParseException(final String input, final ByteParser<?> parser, final CommandContext<?> commandContext) {
            super(input, parser, commandContext);
        }
        
        @Override
        public String numberType() {
            return "byte";
        }
    }
}
