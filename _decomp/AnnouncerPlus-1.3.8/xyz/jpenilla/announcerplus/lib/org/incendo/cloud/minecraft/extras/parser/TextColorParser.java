// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.parser;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserRegistry;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserContributor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.StandardCaptionKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.ParserException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.LinkedList;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.NamedTextColor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Pair;
import java.util.Collection;
import java.util.regex.Pattern;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.BlockingSuggestionProvider;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

public final class TextColorParser<C> implements ArgumentParser<C, TextColor>, BlockingSuggestionProvider.Strings<C>
{
    private static final Pattern LEGACY_PREDICATE;
    private static final Pattern HEX_PREDICATE;
    private static final Collection<Pair<Character, NamedTextColor>> COLORS;
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, TextColor> textColorParser() {
        return ParserDescriptor.of((ArgumentParser<C, TextColor>)new TextColorParser<C>(), TextColor.class);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> CommandComponent.Builder<C, TextColor> textColorComponent() {
        return CommandComponent.builder().parser(textColorParser());
    }
    
    @Override
    public ArgumentParseResult<TextColor> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final String input = commandInput.peekString();
        if (TextColorParser.LEGACY_PREDICATE.matcher(input).matches()) {
            commandInput.moveCursor(1);
            final char code = Character.toLowerCase(commandInput.read());
            for (final Pair<Character, NamedTextColor> pair : TextColorParser.COLORS) {
                if (pair.first() == code) {
                    return ArgumentParseResult.success((TextColor)pair.second());
                }
            }
            commandInput.moveCursor(-2);
        }
        for (final Pair<Character, NamedTextColor> pair2 : TextColorParser.COLORS) {
            if (pair2.second().toString().equalsIgnoreCase(commandInput.peekString())) {
                commandInput.readString();
                return ArgumentParseResult.success((TextColor)pair2.second());
            }
        }
        if (TextColorParser.HEX_PREDICATE.matcher(commandInput.peekString()).matches()) {
            if (commandInput.peek() == '#') {
                commandInput.moveCursor(1);
            }
            return ArgumentParseResult.success(TextColor.color(commandInput.readInteger(16)));
        }
        return ArgumentParseResult.failure(new TextColorParseException((CommandContext)commandContext, input));
    }
    
    @Override
    public Iterable<String> stringSuggestions(final CommandContext<C> commandContext, final CommandInput input) {
        final List<String> suggestions = new LinkedList<String>();
        final String token = input.readString();
        final String tokenLower = token.toLowerCase(Locale.ROOT);
        boolean matchedName = false;
        for (final String name : NamedTextColor.NAMES.keys()) {
            if (name.contains(tokenLower)) {
                matchedName = true;
            }
            suggestions.add(name);
        }
        if (!matchedName && !token.isEmpty() && (token.equals("#") || (TextColorParser.HEX_PREDICATE.matcher(token).matches() && token.length() < (token.startsWith("#") ? 7 : 6)))) {
            for (char c = 'a'; c <= 'f'; ++c) {
                suggestions.add(String.format("%s%c", token, c));
            }
            for (char c = '0'; c <= '9'; ++c) {
                suggestions.add(String.format("%s%c", token, c));
            }
        }
        return suggestions;
    }
    
    static {
        LEGACY_PREDICATE = Pattern.compile("&[0-9a-fA-F]");
        HEX_PREDICATE = Pattern.compile("#?([a-fA-F0-9]{1,6})");
        COLORS = Arrays.asList(Pair.of('0', NamedTextColor.BLACK), Pair.of('1', NamedTextColor.DARK_BLUE), Pair.of('2', NamedTextColor.DARK_GREEN), Pair.of('3', NamedTextColor.DARK_AQUA), Pair.of('4', NamedTextColor.DARK_RED), Pair.of('5', NamedTextColor.DARK_PURPLE), Pair.of('6', NamedTextColor.GOLD), Pair.of('7', NamedTextColor.GRAY), Pair.of('8', NamedTextColor.DARK_GRAY), Pair.of('9', NamedTextColor.BLUE), Pair.of('a', NamedTextColor.GREEN), Pair.of('b', NamedTextColor.AQUA), Pair.of('c', NamedTextColor.RED), Pair.of('d', NamedTextColor.LIGHT_PURPLE), Pair.of('e', NamedTextColor.YELLOW), Pair.of('f', NamedTextColor.WHITE));
    }
    
    private static final class TextColorParseException extends ParserException
    {
        private TextColorParseException(final CommandContext<?> commandContext, final String input) {
            super(TextColorParser.class, commandContext, StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_COLOR, new CaptionVariable[] { CaptionVariable.of("input", input) });
        }
    }
    
    @API(status = API.Status.INTERNAL)
    public static final class Contributor implements ParserContributor
    {
        @Override
        public <C> void contribute(final ParserRegistry<C> registry) {
            try {
                registry.registerParser(TextColorParser.textColorParser());
            }
            catch (final Exception | LinkageError exception | LinkageError) {}
        }
    }
}
