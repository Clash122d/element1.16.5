// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import com.sk89q.worldedit.internal.registry.AbstractFactory;
import java.util.Collections;
import org.enginehub.piston.inject.MemoizingValueAccess;
import java.util.Iterator;
import com.fastasyncworldedit.core.math.random.SimpleRandom;
import com.sk89q.worldedit.function.pattern.RandomPattern;
import com.fastasyncworldedit.core.math.random.TrueRandom;
import org.enginehub.piston.suggestion.Suggestion;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.event.Event;
import java.util.function.Function;
import com.sk89q.worldedit.internal.util.Substring;
import com.sk89q.worldedit.internal.command.CommandArgParser;
import com.sk89q.worldedit.internal.expression.Expression;
import com.sk89q.worldedit.extension.input.InputParseException;
import java.util.Locale;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.NoMatchException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.fastasyncworldedit.core.util.StringMan;
import java.util.Collection;
import java.util.Map;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.minecraft.util.commands.CommandLocals;
import java.util.ArrayList;
import com.fastasyncworldedit.core.command.SuggestInputParseException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.sk89q.worldedit.world.block.BlockTypes;
import java.util.stream.Stream;
import java.util.List;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.extension.factory.parser.FaweParser;

public class RichPatternParser extends FaweParser<Pattern>
{
    private static final java.util.regex.Pattern percentPatternRegex;
    
    public RichPatternParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Override
    public Pattern parseFromInput(final String input, final ParserContext context) throws InputParseException {
        if (input.isEmpty()) {
            throw new SuggestInputParseException("No input provided", "", () -> Stream.concat((Stream<?>)Stream.of((T[])new String[] { "#", ",", "&" }), BlockTypes.getNameSpaces().stream().map(n -> n)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        }
        final List<Double> chances = new ArrayList<Double>();
        final List<Pattern> patterns = new ArrayList<Pattern>();
        final CommandLocals locals = new CommandLocals();
        final Actor actor = (context != null) ? context.getActor() : null;
        if (actor != null) {
            locals.put(Actor.class, actor);
        }
        try {
            for (Map.Entry<ParseEntry, List<String>> entry : FaweParser.parse(input)) {
                final ParseEntry pe = entry.getKey();
                final String command = pe.getInput();
                final String full = pe.getFull();
                Pattern pattern = null;
                double chance = 1.0;
                if (command.isEmpty()) {
                    pattern = this.parseFromInput(StringMan.join(entry.getValue(), ','), context);
                }
                else if (!this.worldEdit.getPatternFactory().containsAlias(command)) {
                    final char char0 = command.charAt(0);
                    final boolean charPattern = input.length() > 1 && input.charAt(1) != '[';
                    if (charPattern && input.charAt(0) == '=') {
                        pattern = this.parseFromInput(char0 + "[" + input.substring(1), context);
                    }
                    if (char0 == '#' && command.length() > 1 && command.charAt(1) != '#') {
                        throw new SuggestInputParseException((InputParseException)new NoMatchException(Caption.of("fawe.error.parse.unknown-pattern", full, TextComponent.of("https://intellectualsites.github.io/fastasyncworldedit-documentation/patterns/patterns").clickEvent(ClickEvent.openUrl("https://intellectualsites.github.io/fastasyncworldedit-documentation/patterns/patterns")))), full, () -> {
                            if (full.length() == 1) {
                                return new ArrayList(this.worldEdit.getPatternFactory().getSuggestions(""));
                            }
                            else {
                                return new ArrayList(this.worldEdit.getPatternFactory().getSuggestions(command.toLowerCase(Locale.ROOT)));
                            }
                        });
                    }
                    if (charPattern && (char0 == '$' || char0 == '^' || char0 == '*' || (char0 == '#' && input.charAt(1) == '#'))) {
                        pattern = this.worldEdit.getPatternFactory().parseWithoutRich(full, context);
                    }
                    if (pattern == null) {
                        if (command.startsWith("[")) {
                            final int end = command.lastIndexOf(93);
                            pattern = this.parseFromInput(command.substring(1, (end == -1) ? command.length() : end), context);
                        }
                        else {
                            final int percentIndex = command.indexOf(37);
                            if (percentIndex != -1 && RichPatternParser.percentPatternRegex.matcher(command).matches()) {
                                chance = Expression.compile(command.substring(0, percentIndex), new String[0]).evaluate(new double[0]);
                                String value = command.substring(percentIndex + 1);
                                if (!entry.getValue().isEmpty()) {
                                    final boolean addBrackets = !value.isEmpty();
                                    if (addBrackets) {
                                        value = value;
                                    }
                                    value += StringMan.join(entry.getValue(), " ");
                                    if (addBrackets) {
                                        value = value;
                                    }
                                }
                                pattern = this.parseFromInput(value, context);
                            }
                            else {
                                try {
                                    pattern = ((AbstractFactory<Pattern>)this.worldEdit.getBlockFactory()).parseFromInput(pe.getFull(), context);
                                }
                                catch (final NoMatchException e) {
                                    throw new NoMatchException(Caption.of("fawe.error.parse.unknown-pattern", full, TextComponent.of("https://intellectualsites.github.io/fastasyncworldedit-documentation/patterns/patterns").clickEvent(ClickEvent.openUrl("https://intellectualsites.github.io/fastasyncworldedit-documentation/patterns/patterns"))));
                                }
                            }
                        }
                    }
                }
                else {
                    final List<String> args = entry.getValue();
                    try {
                        pattern = this.worldEdit.getPatternFactory().parseWithoutRich(full, context);
                    }
                    catch (final InputParseException rethrow) {
                        throw rethrow;
                    }
                    catch (final Throwable e2) {
                        throw SuggestInputParseException.of(e2, full, () -> {
                            try {
                                final String cmdArgs = args.isEmpty() ? "" : (" " + StringMan.join(args, " "));
                                final List<Substring> split = CommandArgParser.forArgString(cmdArgs).parseArgs().toList();
                                final List<String> argStrings = split.stream().map((Function<? super Object, ?>)Substring::getSubstring).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
                                final MemoizingValueAccess access = this.getPlatform().initializeInjectedValues(() -> cmdArgs, actor, null, true);
                                final List<String> suggestions = this.getPlatform().getCommandManager().getSuggestions(access, argStrings).stream().map(Suggestion::getSuggestion).collect((Collector<? super Object, ?, List<String>>)Collectors.toUnmodifiableList());
                                final List<String> result = new ArrayList<String>();
                                if (suggestions.size() <= 2) {
                                    for (int j = 0; j < suggestions.size(); ++j) {
                                        final String suggestion = suggestions.get(j);
                                        if (suggestion.indexOf(32) != 0) {
                                            final String[] splitSuggestion = suggestion.split(" ");
                                            final String suggestion2 = "[" + StringMan.join(splitSuggestion, "][");
                                            result.set(j, suggestion2);
                                        }
                                    }
                                }
                                return result;
                            }
                            catch (final Throwable e4) {
                                e4.printStackTrace();
                                throw new InputParseException(TextComponent.of(e4.getMessage()));
                            }
                        });
                    }
                }
                if (pattern != null) {
                    patterns.add(pattern);
                    chances.add(chance);
                }
            }
        }
        catch (final InputParseException rethrow2) {
            throw rethrow2;
        }
        catch (final Throwable e3) {
            e3.printStackTrace();
            throw new InputParseException(TextComponent.of(e3.getMessage()), e3);
        }
        if (patterns.isEmpty()) {
            return null;
        }
        if (patterns.size() == 1) {
            return patterns.get(0);
        }
        final RandomPattern random = new RandomPattern(new TrueRandom());
        for (int i = 0; i < patterns.size(); ++i) {
            random.add(patterns.get(i), chances.get(i));
        }
        return random;
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return Collections.emptyList();
    }
    
    static {
        percentPatternRegex = java.util.regex.Pattern.compile("[0-9]+(\\.[0-9]*)?%.*");
    }
}
