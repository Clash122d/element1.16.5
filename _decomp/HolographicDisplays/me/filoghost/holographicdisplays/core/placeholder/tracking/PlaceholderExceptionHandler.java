// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.tracking;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.Log;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderOccurrence;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderException;
import java.util.WeakHashMap;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.collection.CaseInsensitiveString;
import java.util.Map;
import me.filoghost.holographicdisplays.core.tick.TickClock;

class PlaceholderExceptionHandler
{
    private final TickClock tickClock;
    private final Map<CaseInsensitiveString, Long> lastErrorLogByPlaceholderContent;
    
    PlaceholderExceptionHandler(final TickClock tickClock) {
        this.tickClock = tickClock;
        this.lastErrorLogByPlaceholderContent = new WeakHashMap<CaseInsensitiveString, Long>();
    }
    
    void handle(final PlaceholderException exception, final PlaceholderOccurrence placeholderOccurrence) {
        final CaseInsensitiveString unparsedContent = placeholderOccurrence.getUnparsedContent();
        final Long lastErrorLog = this.lastErrorLogByPlaceholderContent.get(unparsedContent);
        final long currentTick = this.tickClock.getCurrentTick();
        if (lastErrorLog != null && currentTick - lastErrorLog < 20L) {
            return;
        }
        this.lastErrorLogByPlaceholderContent.put(unparsedContent, currentTick);
        Log.warning("The placeholder {" + unparsedContent + "} registered by the plugin " + exception.getPlaceholderExpansion().getPluginName() + " generated an exception.", exception.getCause());
    }
}
