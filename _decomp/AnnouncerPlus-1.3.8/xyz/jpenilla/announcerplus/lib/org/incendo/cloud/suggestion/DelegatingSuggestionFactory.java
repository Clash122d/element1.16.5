// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.setting.ManagerSetting;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.State;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.ExecutionCoordinator;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContextFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandTree;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import java.util.List;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class DelegatingSuggestionFactory<C, S extends Suggestion> implements SuggestionFactory<C, S>
{
    private final List<S> singleEmptySuggestion;
    private final CommandManager<C> commandManager;
    private final CommandTree<C> commandTree;
    private final CommandContextFactory<C> contextFactory;
    private final ExecutionCoordinator<C> executionCoordinator;
    private final SuggestionMapper<S> mapper;
    
    public DelegatingSuggestionFactory(final CommandManager<C> commandManager, final CommandTree<C> commandTree, final CommandContextFactory<C> contextFactory, final ExecutionCoordinator<C> executionCoordinator, final SuggestionMapper<S> mapper) {
        this.commandManager = commandManager;
        this.commandTree = commandTree;
        this.contextFactory = contextFactory;
        this.executionCoordinator = executionCoordinator;
        this.mapper = mapper;
        this.singleEmptySuggestion = Collections.singletonList(mapper.map(Suggestion.suggestion("")));
    }
    
    @Override
    public CompletableFuture<Suggestions<C, S>> suggest(final CommandContext<C> context, final String input) {
        return this.suggestFromTree(context, input);
    }
    
    @Override
    public CompletableFuture<Suggestions<C, S>> suggest(final C sender, final String input) {
        return this.suggest(this.contextFactory.create(true, sender), input);
    }
    
    @Override
    public <S2 extends Suggestion> SuggestionFactory<C, S2> mapped(final SuggestionMapper<S2> mapper) {
        return new DelegatingSuggestionFactory<C, S2>(this.commandManager, this.commandTree, this.contextFactory, this.executionCoordinator, this.mapper.then(mapper));
    }
    
    private CompletableFuture<Suggestions<C, S>> suggestFromTree(final CommandContext<C> context, final String input) {
        final CommandInput commandInput = CommandInput.of(input);
        context.store("__raw_input__", commandInput.copy());
        if (this.commandManager.preprocessContext(context, commandInput) == State.ACCEPTED) {
            return this.executionCoordinator.coordinateSuggestions(this.commandTree, context, commandInput, this.mapper).thenApply(suggestions -> {
                if (this.commandManager.settings().get(ManagerSetting.FORCE_SUGGESTION) && suggestions.list().isEmpty()) {
                    return Suggestions.create(suggestions.commandContext(), this.singleEmptySuggestion, commandInput);
                }
                else {
                    return suggestions;
                }
            });
        }
        if (this.commandManager.settings().get(ManagerSetting.FORCE_SUGGESTION)) {
            return CompletableFuture.completedFuture(Suggestions.create(context, this.singleEmptySuggestion, commandInput));
        }
        return CompletableFuture.completedFuture(Suggestions.create(context, Collections.emptyList(), commandInput));
    }
}
