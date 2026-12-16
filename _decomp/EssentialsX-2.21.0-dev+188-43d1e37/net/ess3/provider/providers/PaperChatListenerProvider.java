// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.kyori.adventure.text.ComponentLike;
import java.util.regex.MatchResult;
import net.kyori.adventure.text.TextReplacementConfig;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import net.kyori.adventure.text.TextComponent;
import io.papermc.paper.chat.ChatRenderer;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import net.ess3.provider.AbstractChatEvent;
import net.kyori.adventure.text.flattener.ComponentFlattener;
import java.util.IdentityHashMap;
import io.papermc.paper.event.player.AsyncChatEvent;
import java.util.Map;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.event.Listener;

public abstract class PaperChatListenerProvider implements Listener
{
    private final boolean formatParsing;
    private final LegacyComponentSerializer serializer;
    private final Map<AsyncChatEvent, PaperChatEvent> eventMap;
    
    public PaperChatListenerProvider() {
        this(true);
    }
    
    public PaperChatListenerProvider(final boolean formatParsing) {
        this.eventMap = new IdentityHashMap<AsyncChatEvent, PaperChatEvent>();
        this.formatParsing = formatParsing;
        this.serializer = LegacyComponentSerializer.builder().flattener(ComponentFlattener.basic()).extractUrls(AbstractChatEvent.URL_PATTERN).useUnusualXRepeatedCharacterHexFormat().build();
    }
    
    public void onChatLowest(final AbstractChatEvent event) {
    }
    
    public void onChatNormal(final AbstractChatEvent event) {
    }
    
    public void onChatHighest(final AbstractChatEvent event) {
    }
    
    public void onChatMonitor(final AbstractChatEvent event) {
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public final void onLowest(final AsyncChatEvent event) {
        this.onChatLowest(this.wrap(event));
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public final void onNormal(final AsyncChatEvent event) {
        this.onChatNormal(this.wrap(event));
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public final void onHighest(final AsyncChatEvent event) {
        final PaperChatEvent paperChatEvent = this.wrap(event);
        this.onChatHighest(paperChatEvent);
        if (event.isCancelled()) {
            return;
        }
        if (!this.formatParsing) {
            return;
        }
        final TextComponent format = this.serializer.deserialize(paperChatEvent.getFormat());
        final TextComponent eventMessage = this.serializer.deserialize(paperChatEvent.getMessage());
        event.renderer(ChatRenderer.viewerUnaware((player, displayName, message) -> format.replaceText(builder -> builder.match("%(\\d)\\$s").replacement((index, match) -> {
            if (index.group(1).equals("1")) {
                return displayName;
            }
            else {
                return eventMessage;
            }
        }))));
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public final void onMonitor(final AsyncChatEvent event) {
        this.onChatMonitor(this.wrap(event));
        this.eventMap.remove(event);
    }
    
    private PaperChatEvent wrap(final AsyncChatEvent event) {
        PaperChatEvent paperChatEvent = this.eventMap.get(event);
        if (paperChatEvent != null) {
            return paperChatEvent;
        }
        paperChatEvent = new PaperChatEvent(event, this.serializer);
        this.eventMap.put(event, paperChatEvent);
        return paperChatEvent;
    }
}
