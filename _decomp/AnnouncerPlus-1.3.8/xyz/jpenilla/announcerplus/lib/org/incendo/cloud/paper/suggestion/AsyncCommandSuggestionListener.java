// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.suggestion;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.StringUtils;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestions;
import org.bukkit.event.EventHandler;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.PluginHolder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.BukkitHelper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitPluginRegistrationHandler;
import com.destroystokyo.paper.event.server.AsyncTabCompleteEvent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.LegacyPaperCommandManager;

class AsyncCommandSuggestionListener<C> implements SuggestionListener<C>
{
    private final LegacyPaperCommandManager<C> paperCommandManager;
    
    AsyncCommandSuggestionListener(final LegacyPaperCommandManager<C> paperCommandManager) {
        this.paperCommandManager = paperCommandManager;
    }
    
    @EventHandler
    void onTabCompletion(final AsyncTabCompleteEvent event) {
        final String strippedBuffer = event.getBuffer().startsWith("/") ? event.getBuffer().substring(1) : event.getBuffer();
        if (strippedBuffer.trim().isEmpty()) {
            return;
        }
        final BukkitPluginRegistrationHandler<C> bukkitPluginRegistrationHandler = (BukkitPluginRegistrationHandler)this.paperCommandManager.commandRegistrationHandler();
        final String commandLabel = strippedBuffer.split(" ")[0];
        if (!bukkitPluginRegistrationHandler.isRecognized(commandLabel)) {
            return;
        }
        String input = event.getBuffer();
        if (input.charAt(0) == '/') {
            input = input.substring(1);
        }
        this.setSuggestions(event, this.paperCommandManager.senderMapper().map(event.getSender()), BukkitHelper.stripNamespace(this.paperCommandManager, input));
        event.setHandled(true);
    }
    
    protected Suggestions<C, ?> querySuggestions(final C commandSender, final String input) {
        return this.paperCommandManager.suggestionFactory().suggestImmediately(commandSender, input);
    }
    
    protected void setSuggestions(final AsyncTabCompleteEvent event, final C commandSender, final String input) {
        final Suggestions<C, ?> suggestions = this.querySuggestions(commandSender, input);
        event.setCompletions((List)suggestions.list().stream().map((Function<? super Object, ?>)Suggestion::suggestion).map(suggestion -> StringUtils.trimBeforeLastSpace(suggestion, suggestions.commandInput())).filter(Objects::nonNull).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
}
