// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.StandardCaptionKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.ParserException;
import java.util.StringJoiner;
import java.util.regex.Matcher;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.StringUtils;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import java.util.regex.Pattern;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

@API(status = API.Status.STABLE)
public final class StringParser<C> implements ArgumentParser<C, String>
{
    private static final Pattern QUOTED_DOUBLE;
    private static final Pattern QUOTED_SINGLE;
    private static final Pattern FLAG_PATTERN;
    private final StringMode stringMode;
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, String> stringParser(final StringMode mode) {
        return ParserDescriptor.of((ArgumentParser<C, String>)new StringParser<C>(mode), String.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, String> stringParser() {
        return stringParser(StringMode.SINGLE);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, String> greedyStringParser() {
        return stringParser(StringMode.GREEDY);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, String> greedyFlagYieldingStringParser() {
        return stringParser(StringMode.GREEDY_FLAG_YIELDING);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, String> quotedStringParser() {
        return stringParser(StringMode.QUOTED);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> CommandComponent.Builder<C, String> stringComponent(final StringMode mode) {
        return CommandComponent.builder().parser(stringParser(mode));
    }
    
    @API(status = API.Status.STABLE)
    public static <C> CommandComponent.Builder<C, String> stringComponent() {
        return CommandComponent.builder().parser(stringParser(StringMode.SINGLE));
    }
    
    public StringParser(final StringMode stringMode) {
        this.stringMode = stringMode;
    }
    
    @Override
    public ArgumentParseResult<String> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        if (this.stringMode == StringMode.SINGLE) {
            return ArgumentParseResult.success(commandInput.readString());
        }
        if (this.stringMode == StringMode.QUOTED) {
            return this.parseQuoted(commandContext, commandInput);
        }
        return this.parseGreedy(commandInput);
    }
    
    private ArgumentParseResult<String> parseQuoted(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final char peek = commandInput.peek();
        if (peek != '\'' && peek != '\"') {
            return ArgumentParseResult.success(commandInput.readString());
        }
        final String string = commandInput.remainingInput();
        final Matcher doubleMatcher = StringParser.QUOTED_DOUBLE.matcher(string);
        String doubleMatch = null;
        if (doubleMatcher.find()) {
            doubleMatch = doubleMatcher.group("inner");
        }
        final Matcher singleMatcher = StringParser.QUOTED_SINGLE.matcher(string);
        String singleMatch = null;
        if (singleMatcher.find()) {
            singleMatch = singleMatcher.group("inner");
        }
        String inner = null;
        if (singleMatch != null && doubleMatch != null) {
            final int singleIndex = string.indexOf(singleMatch);
            final int doubleIndex = string.indexOf(doubleMatch);
            inner = ((doubleIndex < singleIndex) ? doubleMatch : singleMatch);
        }
        else if (singleMatch == null && doubleMatch != null) {
            inner = doubleMatch;
        }
        else if (singleMatch != null) {
            inner = singleMatch;
        }
        if (inner != null) {
            for (int numSpaces = StringUtils.countCharOccurrences(inner, ' '), i = 0; i <= numSpaces; ++i) {
                commandInput.readString();
            }
        }
        else {
            inner = commandInput.peekString();
            if (inner.startsWith("\"") || inner.startsWith("'")) {
                return ArgumentParseResult.failure(new StringParseException(commandInput.remainingInput(), StringMode.QUOTED, commandContext));
            }
            commandInput.readString();
        }
        inner = inner.replace("\\\"", "\"").replace("\\'", "'");
        return ArgumentParseResult.success(inner);
    }
    
    private ArgumentParseResult<String> parseGreedy(final CommandInput commandInput) {
        final int size = commandInput.remainingTokens();
        final StringJoiner stringJoiner = new StringJoiner(" ");
        for (int i = 0; i < size; ++i) {
            final String string = commandInput.peekString();
            if (string.isEmpty()) {
                break;
            }
            if (this.stringMode == StringMode.GREEDY_FLAG_YIELDING && StringParser.FLAG_PATTERN.matcher(string).matches()) {
                break;
            }
            stringJoiner.add(commandInput.readStringSkipWhitespace(false));
        }
        return ArgumentParseResult.success(stringJoiner.toString());
    }
    
    public StringMode stringMode() {
        return this.stringMode;
    }
    
    static {
        QUOTED_DOUBLE = Pattern.compile("\"(?<inner>(?:[^\"\\\\]|\\\\.)*)\"");
        QUOTED_SINGLE = Pattern.compile("'(?<inner>(?:[^'\\\\]|\\\\.)*)'");
        FLAG_PATTERN = Pattern.compile("(-[A-Za-z_\\-0-9])|(--[A-Za-z_\\-0-9]*)");
    }
    
    @API(status = API.Status.STABLE)
    public enum StringMode
    {
        SINGLE, 
        QUOTED, 
        GREEDY, 
        @API(status = API.Status.STABLE)
        GREEDY_FLAG_YIELDING;
    }
    
    @API(status = API.Status.STABLE)
    public static final class StringParseException extends ParserException
    {
        private final String input;
        private final StringMode stringMode;
        
        public StringParseException(final String input, final StringMode stringMode, final CommandContext<?> context) {
            super(StringParser.class, context, StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_STRING, new CaptionVariable[] { CaptionVariable.of("input", input), CaptionVariable.of("stringMode", stringMode.name()) });
            this.input = input;
            this.stringMode = stringMode;
        }
        
        public String input() {
            return this.input;
        }
        
        public StringMode stringMode() {
            return this.stringMode;
        }
    }
}
