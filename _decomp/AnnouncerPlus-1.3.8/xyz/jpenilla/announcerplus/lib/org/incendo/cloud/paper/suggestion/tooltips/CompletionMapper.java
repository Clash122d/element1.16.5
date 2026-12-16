// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.suggestion.tooltips;

import com.destroystokyo.paper.event.server.AsyncTabCompleteEvent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion.TooltipSuggestion;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, since = "2.0.0")
public interface CompletionMapper
{
    AsyncTabCompleteEvent.Completion map(final TooltipSuggestion suggestion);
}
