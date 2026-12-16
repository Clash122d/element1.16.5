// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library;

import net.skinsrestorer.shadow.brigadier.suggestion.Suggestions;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import net.skinsrestorer.shadow.brigadier.suggestion.Suggestion;
import net.skinsrestorer.shared.subjects.SRPlayer;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shadow.brigadier.CommandDispatcher;

public class CommandExecutor<T>
{
    private final CommandDispatcher<T> dispatcher;
    private final CommandManager<T> manager;
    private final SRCommandMeta meta;
    private final SRLogger logger;
    
    public void execute(final SRCommandSender executor, final String input) {
        this.manager.executeCommand(executor, input);
    }
    
    public CompletableFuture<List<String>> tabComplete(final SRCommandSender executor, final String input) {
        if (executor instanceof SRPlayer) {
            final SRPlayer player = (SRPlayer)executor;
            this.logger.debug(String.format("Tab completing: '%s' for '%s'", input, player.getName()));
        }
        else {
            this.logger.debug(String.format("Tab completing: '%s' for console", input));
        }
        return this.dispatcher.getCompletionSuggestions(this.dispatcher.parse(input, this.manager.convertUnsafeCommandSender(executor))).thenApply(suggestions -> suggestions.getList().stream().map((Function<? super Object, ?>)Suggestion::getText).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
    
    public boolean hasPermission(final SRCommandSender executor) {
        return this.meta.permission().test(executor);
    }
    
    public CommandExecutor(final CommandDispatcher<T> dispatcher, final CommandManager<T> manager, final SRCommandMeta meta, final SRLogger logger) {
        this.dispatcher = dispatcher;
        this.manager = manager;
        this.meta = meta;
        this.logger = logger;
    }
    
    public CommandManager<T> getManager() {
        return this.manager;
    }
}
