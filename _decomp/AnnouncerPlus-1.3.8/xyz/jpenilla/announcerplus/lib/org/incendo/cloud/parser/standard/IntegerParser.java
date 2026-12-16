// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.NumberParseException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.Iterator;
import java.util.Set;
import java.util.Collections;
import java.util.LinkedList;
import java.util.TreeSet;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.Range;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.BlockingSuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.IntRange;

@API(status = API.Status.STABLE)
public final class IntegerParser<C> extends NumberParser<C, Integer, IntRange> implements BlockingSuggestionProvider.Strings<C>
{
    @API(status = API.Status.STABLE)
    public static final int DEFAULT_MINIMUM = Integer.MIN_VALUE;
    @API(status = API.Status.STABLE)
    public static final int DEFAULT_MAXIMUM = Integer.MAX_VALUE;
    private static final int MAX_SUGGESTIONS_INCREMENT = 10;
    private static final int NUMBER_SHIFT_MULTIPLIER = 10;
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Integer> integerParser() {
        return integerParser(Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Integer> integerParser(final int minValue) {
        return ParserDescriptor.of((ArgumentParser<C, Integer>)new IntegerParser(minValue, Integer.MAX_VALUE), Integer.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Integer> integerParser(final int minValue, final int maxValue) {
        return ParserDescriptor.of((ArgumentParser<C, Integer>)new IntegerParser(minValue, maxValue), Integer.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> CommandComponent.Builder<C, Integer> integerComponent() {
        return CommandComponent.builder().parser(integerParser());
    }
    
    public IntegerParser(final int min, final int max) {
        super(Range.intRange(min, max));
    }
    
    public static List<String> getSuggestions(final Range<? extends Number> range, final CommandInput input) {
        final Set<Long> numbers = new TreeSet<Long>();
        final String token = input.peekString();
        try {
            final long inputNum = Long.parseLong(token.equals("-") ? "-0" : (token.isEmpty() ? "0" : token));
            final long inputNumAbsolute = Math.abs(inputNum);
            final long min = ((Number)range.min()).longValue();
            final long max = ((Number)range.max()).longValue();
            numbers.add(inputNumAbsolute);
            for (int i = 0; i < 10 && inputNum * 10L + i <= max; ++i) {
                numbers.add(inputNumAbsolute * 10L + i);
            }
            final List<String> suggestions = new LinkedList<String>();
            for (long number : numbers) {
                if (token.startsWith("-")) {
                    number = -number;
                }
                if (number >= min) {
                    if (number > max) {
                        continue;
                    }
                    suggestions.add(String.valueOf(number));
                }
            }
            return suggestions;
        }
        catch (final Exception ignored) {
            return Collections.emptyList();
        }
    }
    
    @Override
    public ArgumentParseResult<Integer> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        if (!commandInput.isValidInteger(this.range())) {
            return ArgumentParseResult.failure(new IntegerParseException(commandInput.peekString(), this, commandContext));
        }
        return ArgumentParseResult.success(commandInput.readInteger());
    }
    
    @Override
    public boolean hasMax() {
        return this.range().maxInt() != Integer.MAX_VALUE;
    }
    
    @Override
    public boolean hasMin() {
        return this.range().minInt() != Integer.MIN_VALUE;
    }
    
    @Override
    public Iterable<String> stringSuggestions(final CommandContext<C> commandContext, final CommandInput input) {
        return getSuggestions(this.range(), input);
    }
    
    @API(status = API.Status.STABLE)
    public static final class IntegerParseException extends NumberParseException
    {
        @API(status = API.Status.STABLE)
        public IntegerParseException(final String input, final IntegerParser<?> parser, final CommandContext<?> commandContext) {
            super(input, parser, commandContext);
        }
        
        @Override
        public String numberType() {
            return "integer";
        }
    }
}
