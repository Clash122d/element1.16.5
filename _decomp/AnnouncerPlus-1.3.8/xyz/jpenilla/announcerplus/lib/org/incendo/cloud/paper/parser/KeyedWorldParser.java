// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.parser;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.WorldParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CraftBukkitReflection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import org.bukkit.World;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

public final class KeyedWorldParser<C> implements ArgumentParser<C, World>, SuggestionProvider<C>
{
    private final ArgumentParser<C, World> parser;
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, World> keyedWorldParser() {
        return ParserDescriptor.of((ArgumentParser<C, World>)new KeyedWorldParser<C>(), World.class);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> CommandComponent.Builder<C, World> keyedWorldComponent() {
        return CommandComponent.builder().parser(keyedWorldParser());
    }
    
    public KeyedWorldParser() {
        final Class<?> keyed = CraftBukkitReflection.findClass("org.bukkit.Keyed");
        if (keyed != null && keyed.isAssignableFrom(World.class)) {
            this.parser = null;
        }
        else {
            this.parser = new WorldParser<C>();
        }
    }
    
    @Override
    public ArgumentParseResult<World> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        if (this.parser != null) {
            return this.parser.parse(commandContext, commandInput);
        }
        final String input = commandInput.readString();
        final NamespacedKey key = NamespacedKey.fromString(input);
        if (key == null) {
            return ArgumentParseResult.failure(new WorldParser.WorldParseException(input, commandContext));
        }
        final World world = Bukkit.getWorld(key);
        if (world == null) {
            return ArgumentParseResult.failure(new WorldParser.WorldParseException(input, commandContext));
        }
        return ArgumentParseResult.success(world);
    }
    
    @Override
    public CompletableFuture<? extends Iterable<? extends Suggestion>> suggestionsFuture(final CommandContext<C> commandContext, final CommandInput input) {
        if (this.parser != null) {
            return this.parser.suggestionProvider().suggestionsFuture(commandContext, input);
        }
        final List<World> worlds = Bukkit.getWorlds();
        final List<Suggestion> completions = new ArrayList<Suggestion>(worlds.size() * 2);
        for (final World world : worlds) {
            final NamespacedKey key = world.getKey();
            if (input.hasRemainingInput() && key.getNamespace().equals("minecraft")) {
                completions.add(Suggestion.suggestion(key.getKey()));
            }
            completions.add(Suggestion.suggestion(key.getNamespace() + ':' + key.getKey()));
        }
        return CompletableFuture.completedFuture(completions);
    }
}
