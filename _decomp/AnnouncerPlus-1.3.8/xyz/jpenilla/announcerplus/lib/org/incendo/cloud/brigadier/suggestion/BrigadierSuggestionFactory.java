// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion;

import java.util.stream.Stream;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import java.util.Set;
import java.util.Collection;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.CloudBrigadierCommand;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Pair;
import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestions;
import java.util.concurrent.CompletableFuture;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandNode;
import com.mojang.brigadier.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.CloudBrigadierManager;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, since = "2.0.0")
public final class BrigadierSuggestionFactory<C, S>
{
    private final CloudBrigadierManager<C, S> cloudBrigadierManager;
    private final CommandManager<C> commandManager;
    private final SuggestionFactory<C, ? extends TooltipSuggestion> suggestionFactory;
    
    public BrigadierSuggestionFactory(final CloudBrigadierManager<C, S> cloudBrigadierManager, final CommandManager<C> commandManager, final SuggestionFactory<C, ? extends TooltipSuggestion> suggestionFactory) {
        this.cloudBrigadierManager = cloudBrigadierManager;
        this.commandManager = commandManager;
        this.suggestionFactory = suggestionFactory;
    }
    
    public CompletableFuture<Suggestions> buildSuggestions(final CommandContext<S> senderContext, final CommandNode<C> parentNode, final SuggestionsBuilder builder) {
        final C cloudSender = this.cloudBrigadierManager.senderMapper().map((S)senderContext.getSource());
        final xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext<C> commandContext = new xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext<C>(true, cloudSender, this.commandManager);
        commandContext.store("_cloud_brigadier_native_sender", senderContext.getSource());
        String command = builder.getInput().substring(((StringRange)CloudBrigadierCommand.parsedNodes((com.mojang.brigadier.context.CommandContext<Object>)senderContext.getLastChild()).get(0).second()).getStart());
        final String leading = command.split(" ")[0];
        if (leading.contains(":")) {
            command = command.substring(leading.split(":")[0].length() + 1);
        }
        return this.suggestionFactory.suggest(commandContext.sender(), command).thenApply(suggestionsResult -> {
            final List<TooltipSuggestion> suggestions = new ArrayList<TooltipSuggestion>(suggestionsResult.list());
            if (parentNode != null) {
                final Set<String> siblingLiterals = (Set<String>)parentNode.children().stream().map(CommandNode::component).filter(Objects::nonNull).filter(c -> c.type() == CommandComponent.ComponentType.LITERAL).flatMap(commandComponent -> commandComponent.aliases().stream()).collect(Collectors.toSet());
                final TooltipSuggestion suggestion;
                suggestions.removeIf(suggestion -> siblingLiterals.contains(suggestion.suggestion()));
            }
            final int trimmed = builder.getInput().length() - suggestionsResult.commandInput().length();
            final int rawOffset = suggestionsResult.commandInput().cursor();
            final SuggestionsBuilder suggestionsBuilder = builder.createOffset(rawOffset + trimmed);
            suggestions.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final TooltipSuggestion suggestion = iterator.next();
                try {
                    suggestionsBuilder.suggest(Integer.parseInt(suggestion.suggestion()), suggestion.tooltip());
                }
                catch (final NumberFormatException e) {
                    suggestionsBuilder.suggest(suggestion.suggestion(), suggestion.tooltip());
                }
            }
            return suggestionsBuilder.build();
        });
    }
}
