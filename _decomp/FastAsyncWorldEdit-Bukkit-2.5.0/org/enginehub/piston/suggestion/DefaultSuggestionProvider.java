// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.suggestion;

import org.enginehub.piston.ArgBinding;
import java.util.function.Predicate;
import org.enginehub.piston.converter.ArgumentConverterAccess;
import org.enginehub.piston.Command;
import org.enginehub.piston.part.SubCommandPart;
import org.enginehub.piston.inject.InjectedValueAccess;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.converter.ArgumentConverter;
import org.enginehub.piston.part.ArgAcceptingCommandPart;
import org.enginehub.piston.converter.SuggestionHelper;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.part.CommandPart;
import java.util.Collection;
import org.enginehub.piston.util.StreamHelper;
import org.enginehub.piston.part.ArgAcceptingCommandFlag;
import org.enginehub.piston.part.CommandFlag;
import java.util.Set;
import java.util.Optional;
import java.util.function.Function;
import com.google.common.collect.Iterables;
import java.util.stream.Stream;
import java.util.Iterator;
import com.google.common.collect.ImmutableSet;
import org.enginehub.piston.CommandParseResult;
import java.util.List;

public class DefaultSuggestionProvider implements SuggestionProvider
{
    private static final SuggestionProvider INSTANCE;
    
    public static SuggestionProvider getInstance() {
        return DefaultSuggestionProvider.INSTANCE;
    }
    
    private DefaultSuggestionProvider() {
    }
    
    @Override
    public ImmutableSet<Suggestion> provideSuggestions(final List<String> args, final CommandParseResult parseResult) {
        return (ImmutableSet<Suggestion>)ImmutableSet.copyOf((Iterator)this.getSuggestionStream(args, parseResult).iterator());
    }
    
    private Stream<Suggestion> getSuggestionStream(final List<String> args, final CommandParseResult parseResult) {
        if (args.size() - parseResult.getBoundArguments().size() > 1) {
            return Stream.of(new Suggestion[0]);
        }
        final String last = (String)Iterables.getLast((Iterable)args, (Object)"");
        if (last.startsWith("-")) {
            final Optional<Stream<String>> argSuggestions = this.maybeSuggestArgFlag(last, "", parseResult);
            if (argSuggestions.isPresent()) {
                return argSuggestions.get().map((Function)this.asSuggestion(args.size()));
            }
            final Set<CommandFlag> flags = this.unmatchedFlags(parseResult);
            if (!flags.isEmpty()) {
                return this.suggestFlags(last, flags).map((Function<? super String, ? extends Suggestion>)this.asSuggestion(args.size() - 1));
            }
        }
        if (args.size() == parseResult.getBoundArguments().size()) {
            return this.suggestUnmatchedArguments("", parseResult).map((Function<? super String, ? extends Suggestion>)this.asSuggestion(args.size()));
        }
        if (args.size() > 1) {
            final String secondToLast = args.get(args.size() - 2);
            if (secondToLast.startsWith("-")) {
                final Optional<Stream<String>> argSuggestions2 = this.maybeSuggestArgFlag(secondToLast, last, parseResult);
                if (argSuggestions2.isPresent()) {
                    return argSuggestions2.get().map((Function)this.asSuggestion(args.size() - 1));
                }
            }
        }
        return this.suggestUnmatchedArguments(last, parseResult).map((Function<? super String, ? extends Suggestion>)this.asSuggestion(args.size() - 1));
    }
    
    private Optional<Stream<String>> maybeSuggestArgFlag(final String flags, final String input, final CommandParseResult parseResult) {
        if (flags.length() > 1) {
            final char lastFlag = flags.charAt(flags.length() - 1);
            return StreamHelper.cast(parseResult.getPrimaryCommand().getParts().stream(), ArgAcceptingCommandFlag.class).filter(f -> f.getName() == lastFlag).findAny().map(matchingArgLast -> this.suggestFromParts(input, (Collection<CommandPart>)ImmutableSet.of((Object)matchingArgLast), parseResult));
        }
        return Optional.empty();
    }
    
    private Function<String, Suggestion> asSuggestion(final int replacing) {
        return (Function<String, Suggestion>)(suggestion -> Suggestion.builder().suggestion(suggestion).replacedArgument(replacing).build());
    }
    
    private Stream<String> suggestFlags(final String input, final Set<CommandFlag> flags) {
        return flags.stream().map(flag -> input + flag.getName());
    }
    
    private Stream<String> suggestUnmatchedArguments(final String input, final CommandParseResult parseResult) {
        ImmutableList.Builder<CommandPart> parts = (ImmutableList.Builder<CommandPart>)ImmutableList.builder();
        final ImmutableSet<CommandPart> usedParts = (ImmutableSet<CommandPart>)ImmutableSet.copyOf((Iterator)parseResult.getBoundArguments().stream().flatMap(a -> a.getParts().stream()).iterator());
        for (final CommandPart part : parseResult.getPrimaryCommand().getParts()) {
            if (part instanceof CommandFlag) {
                continue;
            }
            if (usedParts.contains((Object)part)) {
                parts = (ImmutableList.Builder<CommandPart>)ImmutableList.builder();
            }
            else {
                parts.add((Object)part);
                if (part.isRequired()) {
                    break;
                }
                continue;
            }
        }
        return this.suggestFromParts(input, (Collection<CommandPart>)parts.build(), parseResult);
    }
    
    private Set<CommandFlag> unmatchedFlags(final CommandParseResult result) {
        final Set<CommandPart> usedParts = result.getBoundArguments().stream().flatMap(a -> a.getParts().stream()).collect((Collector<? super Object, ?, Set<CommandPart>>)Collectors.toSet());
        return StreamHelper.cast(result.getPrimaryCommand().getParts().stream(), CommandFlag.class).filter(flag -> !usedParts.contains(flag)).collect((Collector<? super CommandFlag, ?, Set<CommandFlag>>)Collectors.toSet());
    }
    
    private Stream<String> suggestFromParts(final String input, final Collection<CommandPart> parts, final CommandParseResult parseResult) {
        final ArgumentConverterAccess converters = parseResult.getParameters().getConverters();
        final Predicate<String> nameFilter = SuggestionHelper.byPrefix(input);
        return Stream.concat(StreamHelper.cast(parts.stream(), ArgAcceptingCommandPart.class).filter(part -> part.getTypes().size() > 0).flatMap(part -> part.getTypes().stream()).map(key -> converters.getConverter((Key<Object>)key).orElseThrow(() -> {
            new IllegalStateException("No converter for type " + key);
            return;
        })).flatMap(converter -> converter.getSuggestions(input, parseResult.getParameters()).stream()), StreamHelper.cast(parts.stream(), SubCommandPart.class).flatMap(part -> part.getCommands().stream()).filter(c -> nameFilter.test(c.getName()) && c.getCondition().satisfied(parseResult.getParameters())).map((Function<? super Object, ? extends String>)Command::getName));
    }
    
    static {
        INSTANCE = new DefaultSuggestionProvider();
    }
}
