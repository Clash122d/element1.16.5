// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.StandardCaptionKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.ParserException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Locale;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import java.util.List;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.BlockingSuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

@API(status = API.Status.STABLE)
public final class BooleanParser<C> implements ArgumentParser<C, Boolean>, BlockingSuggestionProvider.Strings<C>
{
    private static final List<String> STRICT_LOWER;
    private static final List<String> LIBERAL_LOWER;
    private final boolean liberal;
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Boolean> booleanParser() {
        return booleanParser(false);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Boolean> booleanParser(final boolean liberal) {
        return ParserDescriptor.of((ArgumentParser<C, Boolean>)new BooleanParser<C>(liberal), Boolean.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> CommandComponent.Builder<C, Boolean> booleanComponent() {
        return CommandComponent.builder().parser(booleanParser());
    }
    
    public BooleanParser(final boolean liberal) {
        this.liberal = liberal;
    }
    
    @Override
    public ArgumentParseResult<Boolean> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        if (!commandInput.isValidBoolean(this.liberal)) {
            return ArgumentParseResult.failure(new BooleanParseException(commandInput.peekString(), this.liberal, commandContext));
        }
        return ArgumentParseResult.success(commandInput.readBoolean());
    }
    
    @Override
    public Iterable<String> stringSuggestions(final CommandContext<C> commandContext, final CommandInput input) {
        if (!this.liberal) {
            return BooleanParser.STRICT_LOWER;
        }
        return BooleanParser.LIBERAL_LOWER;
    }
    
    static {
        STRICT_LOWER = CommandInput.BOOLEAN_STRICT.stream().map(s -> s.toLowerCase(Locale.ROOT)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        LIBERAL_LOWER = CommandInput.BOOLEAN_LIBERAL.stream().map(s -> s.toLowerCase(Locale.ROOT)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    @API(status = API.Status.STABLE)
    public static final class BooleanParseException extends ParserException
    {
        private final String input;
        private final boolean liberal;
        
        public BooleanParseException(final String input, final boolean liberal, final CommandContext<?> context) {
            super(BooleanParser.class, context, StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_BOOLEAN, new CaptionVariable[] { CaptionVariable.of("input", input) });
            this.input = input;
            this.liberal = liberal;
        }
        
        public String input() {
            return this.input;
        }
        
        public boolean liberal() {
            return this.liberal;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final BooleanParseException that = (BooleanParseException)o;
            return this.liberal == that.liberal && this.input.equals(that.input);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.input, this.liberal);
        }
    }
}
