// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library.types;

import net.skinsrestorer.shadow.brigadier.exceptions.CommandSyntaxException;
import java.util.Optional;
import net.skinsrestorer.shadow.brigadier.ImmutableStringReader;
import net.skinsrestorer.shadow.brigadier.Message;
import net.skinsrestorer.shadow.brigadier.exceptions.SimpleCommandExceptionType;
import net.skinsrestorer.shadow.brigadier.LiteralMessage;
import net.skinsrestorer.shadow.brigadier.StringReader;
import net.skinsrestorer.shared.utils.FluentList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import net.skinsrestorer.shadow.brigadier.suggestion.Suggestions;
import java.util.concurrent.CompletableFuture;
import net.skinsrestorer.shadow.brigadier.suggestion.SuggestionsBuilder;
import net.skinsrestorer.shadow.brigadier.context.CommandContext;
import net.skinsrestorer.shared.commands.library.CommandPlatform;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shadow.brigadier.arguments.ArgumentType;

public class SRPlayerArgumentType implements ArgumentType<SRPlayer>
{
    private final CommandPlatform<?> platform;
    
    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(final CommandContext<S> context, final SuggestionsBuilder builder) {
        for (final SRPlayer player : this.platform.getOnlinePlayers()) {
            if (!player.getName().toLowerCase(Locale.ROOT).startsWith(builder.getRemaining().toLowerCase(Locale.ROOT))) {
                continue;
            }
            final S source = context.getSource();
            if (source instanceof SRPlayer) {
                final SRPlayer sourcePlayer = (SRPlayer)source;
                if (!sourcePlayer.canSee(player)) {
                    continue;
                }
            }
            builder.suggest(player.getName());
        }
        return builder.buildFuture();
    }
    
    @Override
    public Collection<String> getExamples() {
        return FluentList.of("Pistonmaster", "xknat");
    }
    
    @Override
    public SRPlayer parse(final StringReader reader) throws CommandSyntaxException {
        final int start = reader.getCursor();
        final String string = reader.readString();
        final Optional<SRPlayer> exactPlayer = this.platform.getOnlinePlayers().stream().filter(p -> p.getName().equals(string)).findFirst();
        if (exactPlayer.isPresent()) {
            return exactPlayer.get();
        }
        final Optional<SRPlayer> player = this.platform.getOnlinePlayers().stream().filter(p -> p.getName().equalsIgnoreCase(string)).findFirst();
        if (player.isPresent()) {
            return player.get();
        }
        reader.setCursor(start);
        throw new SimpleCommandExceptionType(new LiteralMessage("Unknown player")).createWithContext(reader);
    }
    
    public SRPlayerArgumentType(final CommandPlatform<?> platform) {
        this.platform = platform;
    }
}
