// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.listener;

import me.filoghost.holographicdisplays.nms.common.EntityID;
import java.util.Iterator;
import org.bukkit.entity.Player;
import java.util.Map;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import me.filoghost.holographicdisplays.core.tracking.ClickableLineTracker;
import java.util.concurrent.ConcurrentMap;
import me.filoghost.holographicdisplays.nms.common.PacketListener;

public class LineClickListener implements PacketListener
{
    private final ConcurrentMap<Integer, ClickableLineTracker<?>> lineTrackerByEntityID;
    private final Set<QueuedClickEvent> queuedClickEvents;
    
    public LineClickListener() {
        this.lineTrackerByEntityID = new ConcurrentHashMap<Integer, ClickableLineTracker<?>>();
        this.queuedClickEvents = Collections.newSetFromMap(new ConcurrentHashMap<QueuedClickEvent, Boolean>());
    }
    
    @Override
    public boolean onAsyncEntityInteract(final Player player, final int entityID) {
        final ClickableLineTracker<?> lineTracker = this.lineTrackerByEntityID.get(entityID);
        if (lineTracker != null) {
            this.queuedClickEvents.add(new QueuedClickEvent(player, lineTracker));
            return true;
        }
        return false;
    }
    
    public void processQueuedClickEvents() {
        for (final QueuedClickEvent event : this.queuedClickEvents) {
            event.lineTracker.onClientClick(event.player);
        }
        this.queuedClickEvents.clear();
    }
    
    public void addLineTracker(final EntityID clickableEntityID, final ClickableLineTracker<?> lineTracker) {
        this.lineTrackerByEntityID.put(clickableEntityID.getNumericID(), lineTracker);
    }
    
    public void removeLineTracker(final EntityID clickableEntityID) {
        if (clickableEntityID.hasInitializedNumericID()) {
            this.lineTrackerByEntityID.remove(clickableEntityID.getNumericID());
        }
    }
    
    private static class QueuedClickEvent
    {
        private final Player player;
        private final ClickableLineTracker<?> lineTracker;
        
        QueuedClickEvent(final Player player, final ClickableLineTracker<?> lineTracker) {
            this.player = player;
            this.lineTracker = lineTracker;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || this.getClass() != obj.getClass()) {
                return false;
            }
            final QueuedClickEvent other = (QueuedClickEvent)obj;
            return this.player.equals(other.player) && this.lineTracker.equals(other.lineTracker);
        }
        
        @Override
        public int hashCode() {
            int result = this.player.hashCode();
            result = 31 * result + this.lineTracker.hashCode();
            return result;
        }
    }
}
