// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import java.util.function.Predicate;
import java.util.Iterator;
import java.util.Collections;
import net.kyori.adventure.audience.Audience;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.entity.Player;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.ess3.provider.AbstractChatEvent;

public class PaperChatEvent implements AbstractChatEvent
{
    private final AsyncChatEvent event;
    private final LegacyComponentSerializer serializer;
    private String fakeFormat;
    
    public PaperChatEvent(final AsyncChatEvent event, final LegacyComponentSerializer serializer) {
        this.event = event;
        this.serializer = serializer;
    }
    
    @Override
    public boolean isAsynchronous() {
        return this.event.isAsynchronous();
    }
    
    @Override
    public boolean isCancelled() {
        return this.event.isCancelled();
    }
    
    @Override
    public void setCancelled(final boolean toCancel) {
        this.event.setCancelled(toCancel);
    }
    
    @Override
    public String getFormat() {
        return this.fakeFormat;
    }
    
    @Override
    public void setFormat(final String format) {
        this.fakeFormat = format;
    }
    
    @Override
    public String getMessage() {
        return this.serializer.serialize(this.event.message());
    }
    
    @Override
    public void setMessage(final String message) {
        this.event.message((Component)this.serializer.deserialize(message));
    }
    
    @Override
    public Player getPlayer() {
        return this.event.getPlayer();
    }
    
    @Override
    public Set<Player> recipients() {
        final Set<Player> recipients = new HashSet<Player>();
        for (final Audience recipient : this.event.viewers()) {
            if (recipient instanceof Player) {
                recipients.add((Player)recipient);
            }
        }
        return Collections.unmodifiableSet((Set<? extends Player>)recipients);
    }
    
    @Override
    public void removeRecipients(final Predicate<Player> predicate) {
        this.event.viewers().removeIf(recipient -> recipient instanceof Player && predicate.test(recipient));
    }
    
    @Override
    public void addRecipient(final Player player) {
        this.event.viewers().add(player);
    }
}
