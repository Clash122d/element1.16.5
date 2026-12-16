// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.Collection;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Comparator;
import java.util.TreeSet;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.BlockingSuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

public final class LiteralParser<C> implements ArgumentParser<C, String>, BlockingSuggestionProvider.Strings<C>
{
    private final Set<String> allAcceptedAliases;
    private final Set<String> alternativeAliases;
    private final String name;
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, String> literal(final String name, final String... aliases) {
        return ParserDescriptor.of((ArgumentParser<C, String>)new LiteralParser<C>(name, aliases), String.class);
    }
    
    private LiteralParser(final String name, final String... aliases) {
        this.allAcceptedAliases = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
        this.alternativeAliases = new HashSet<String>();
        validateNames(name, aliases);
        this.name = name;
        this.allAcceptedAliases.add(this.name);
        this.allAcceptedAliases.addAll(Arrays.asList(aliases));
        this.alternativeAliases.addAll(Arrays.asList(aliases));
    }
    
    @Override
    public ArgumentParseResult<String> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final String string = commandInput.peekString();
        if (this.allAcceptedAliases.contains(string)) {
            commandInput.readString();
            return ArgumentParseResult.success(this.name);
        }
        return ArgumentParseResult.failure(new IllegalArgumentException(string));
    }
    
    @Override
    public Iterable<String> stringSuggestions(final CommandContext<C> commandContext, final CommandInput input) {
        return Collections.singletonList(this.name);
    }
    
    @API(status = API.Status.STABLE)
    public Collection<String> aliases() {
        return Collections.unmodifiableCollection((Collection<? extends String>)this.allAcceptedAliases);
    }
    
    @API(status = API.Status.STABLE)
    public Collection<String> alternativeAliases() {
        return Collections.unmodifiableCollection((Collection<? extends String>)this.alternativeAliases);
    }
    
    public void insertAlias(final String alias) {
        validateNames("valid", new String[] { alias });
        this.allAcceptedAliases.add(alias);
        this.alternativeAliases.add(alias);
    }
    
    private static void validateNames(final String name, final String[] aliases) {
        List<String> errors = null;
        errors = validateName(name, false, errors);
        for (final String alias : aliases) {
            errors = validateName(alias, true, errors);
        }
        if (errors != null && !errors.isEmpty()) {
            throw new IllegalArgumentException(String.join("\n", errors));
        }
    }
    
    private static List<String> validateName(final String name, final boolean alias, List<String> errors) {
        final int found = name.codePoints().filter(Character::isWhitespace).findFirst().orElse(Integer.MIN_VALUE);
        if (found != Integer.MIN_VALUE) {
            if (errors == null) {
                errors = new ArrayList<String>();
            }
            errors.add(String.format("%s '%s' is invalid: contains whitespace", alias ? "Alias" : "Name", name));
        }
        return errors;
    }
}
