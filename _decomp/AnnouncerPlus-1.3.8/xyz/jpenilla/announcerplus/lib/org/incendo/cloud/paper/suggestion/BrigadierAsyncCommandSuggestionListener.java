// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.suggestion;

import java.util.stream.Stream;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.suggestion.tooltips.CompletionMapper;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import java.util.function.Predicate;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.StringUtils;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestions;
import org.bukkit.event.EventHandler;
import com.destroystokyo.paper.event.server.AsyncTabCompleteEvent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.LegacyPaperCommandManager;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion.TooltipSuggestion;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.suggestion.tooltips.CompletionMapperFactory;

class BrigadierAsyncCommandSuggestionListener<C> extends AsyncCommandSuggestionListener<C>
{
    private final CompletionMapperFactory completionMapperFactory;
    private final SuggestionFactory<C, ? extends TooltipSuggestion> suggestionFactory;
    
    BrigadierAsyncCommandSuggestionListener(final LegacyPaperCommandManager<C> paperCommandManager) {
        super(paperCommandManager);
        this.completionMapperFactory = CompletionMapperFactory.detectingRelocation();
        this.suggestionFactory = paperCommandManager.suggestionFactory().mapped((SuggestionMapper<? extends TooltipSuggestion>)TooltipSuggestion::tooltipSuggestion);
    }
    
    @EventHandler
    @Override
    void onTabCompletion(final AsyncTabCompleteEvent event) {
        super.onTabCompletion(event);
    }
    
    @Override
    protected Suggestions<C, ? extends TooltipSuggestion> querySuggestions(final C commandSender, final String input) {
        return this.suggestionFactory.suggestImmediately(commandSender, input);
    }
    
    @Override
    protected void setSuggestions(final AsyncTabCompleteEvent event, final C commandSender, final String input) {
        final CompletionMapper completionMapper = this.completionMapperFactory.createMapper();
        final Suggestions<C, ? extends TooltipSuggestion> suggestions = this.querySuggestions(commandSender, input);
        final Stream<Object> filter = suggestions.list().stream().map(suggestion -> {
            final String trim = StringUtils.trimBeforeLastSpace(suggestion.suggestion(), suggestions.commandInput());
            if (trim == null) {
                return null;
            }
            else {
                return suggestion.withSuggestion(trim);
            }
        }).filter(Objects::nonNull);
        final CompletionMapper obj = completionMapper;
        Objects.requireNonNull(obj);
        event.completions((List)filter.map((Function<? super Object, ?>)obj::map).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList()));
    }
}
