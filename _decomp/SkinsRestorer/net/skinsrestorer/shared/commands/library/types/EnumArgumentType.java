// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library.types;

import net.skinsrestorer.shadow.brigadier.exceptions.CommandSyntaxException;
import net.skinsrestorer.shadow.brigadier.ImmutableStringReader;
import net.skinsrestorer.shadow.brigadier.Message;
import net.skinsrestorer.shadow.brigadier.exceptions.SimpleCommandExceptionType;
import net.skinsrestorer.shadow.brigadier.LiteralMessage;
import net.skinsrestorer.shadow.brigadier.StringReader;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import net.skinsrestorer.shadow.brigadier.suggestion.Suggestions;
import java.util.concurrent.CompletableFuture;
import net.skinsrestorer.shadow.brigadier.suggestion.SuggestionsBuilder;
import net.skinsrestorer.shadow.brigadier.context.CommandContext;
import net.skinsrestorer.shadow.brigadier.arguments.ArgumentType;

public class EnumArgumentType implements ArgumentType<Enum<?>>
{
    private final Class<?> enumType;
    
    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(final CommandContext<S> context, final SuggestionsBuilder builder) {
        for (final String example : this.getExamples()) {
            if (example.startsWith(builder.getRemaining().toUpperCase(Locale.ROOT))) {
                builder.suggest(example);
            }
        }
        return builder.buildFuture();
    }
    
    @Override
    public Collection<String> getExamples() {
        return Arrays.stream(this.enumType.getEnumConstants()).map(o -> o).map((Function<? super Object, ?>)Enum::name).collect((Collector<? super Object, ?, Collection<String>>)Collectors.toList());
    }
    
    @Override
    public Enum<?> parse(final StringReader reader) throws CommandSyntaxException {
        final int start = reader.getCursor();
        final String string = reader.readString();
        try {
            return Enum.valueOf(this.enumType, string.toUpperCase(Locale.ROOT));
        }
        catch (final IllegalArgumentException e) {
            reader.setCursor(start);
            throw new SimpleCommandExceptionType(new LiteralMessage("Invalid enum value")).createWithContext(reader);
        }
    }
    
    public EnumArgumentType(final Class<?> enumType) {
        this.enumType = enumType;
    }
}
