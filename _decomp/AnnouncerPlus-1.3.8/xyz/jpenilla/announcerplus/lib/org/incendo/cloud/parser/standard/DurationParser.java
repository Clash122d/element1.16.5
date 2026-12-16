// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.StandardCaptionKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.ParserException;
import java.util.stream.Stream;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.IntStream;
import java.util.regex.Matcher;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import java.util.regex.Pattern;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.BlockingSuggestionProvider;
import java.time.Duration;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

@API(status = API.Status.STABLE)
public final class DurationParser<C> implements ArgumentParser<C, Duration>, BlockingSuggestionProvider.Strings<C>
{
    private static final Pattern DURATION_PATTERN;
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Duration> durationParser() {
        return ParserDescriptor.of((ArgumentParser<C, Duration>)new DurationParser<C>(), Duration.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> CommandComponent.Builder<C, Duration> durationComponent() {
        return CommandComponent.builder().parser(durationParser());
    }
    
    @Override
    public ArgumentParseResult<Duration> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final String input = commandInput.readString();
        final Matcher matcher = DurationParser.DURATION_PATTERN.matcher(input);
        Duration duration = Duration.ofNanos(0L);
        while (matcher.find()) {
            final String group = matcher.group();
            final String timeUnit = String.valueOf(group.charAt(group.length() - 1));
            final int timeValue = Integer.parseInt(group.substring(0, group.length() - 1));
            final String s = timeUnit;
            switch (s) {
                case "d": {
                    duration = duration.plusDays(timeValue);
                    continue;
                }
                case "h": {
                    duration = duration.plusHours(timeValue);
                    continue;
                }
                case "m": {
                    duration = duration.plusMinutes(timeValue);
                    continue;
                }
                case "s": {
                    duration = duration.plusSeconds(timeValue);
                    continue;
                }
                default: {
                    return ArgumentParseResult.failure(new DurationParseException(input, commandContext));
                }
            }
        }
        if (duration.isZero()) {
            return ArgumentParseResult.failure(new DurationParseException(input, commandContext));
        }
        return ArgumentParseResult.success(duration);
    }
    
    @Override
    public Iterable<String> stringSuggestions(final CommandContext<C> commandContext, final CommandInput input) {
        if (input.isEmpty(true)) {
            return IntStream.range(1, 10).boxed().sorted().map((Function<? super Integer, ?>)String::valueOf).collect((Collector<? super Object, ?, Iterable<String>>)Collectors.toList());
        }
        if (Character.isLetter(input.lastRemainingCharacter())) {
            return (Iterable<String>)Collections.emptyList();
        }
        final String string = input.readString();
        return Stream.of(new String[] { "d", "h", "m", "s" }).filter(unit -> !string.contains(unit)).map(unit -> string + unit).collect((Collector<? super Object, ?, Iterable<String>>)Collectors.toList());
    }
    
    static {
        DURATION_PATTERN = Pattern.compile("(([1-9][0-9]+|[1-9])[dhms])");
    }
    
    @API(status = API.Status.STABLE)
    public static final class DurationParseException extends ParserException
    {
        private final String input;
        
        public DurationParseException(final String input, final CommandContext<?> context) {
            super(DurationParser.class, context, StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_DURATION, new CaptionVariable[] { CaptionVariable.of("input", input) });
            this.input = input;
        }
        
        public String input() {
            return this.input;
        }
    }
}
