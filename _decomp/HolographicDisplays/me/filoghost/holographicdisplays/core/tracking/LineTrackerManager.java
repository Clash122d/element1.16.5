// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tracking;

import org.bukkit.entity.Player;
import java.util.Iterator;
import me.filoghost.holographicdisplays.core.tick.CachedPlayer;
import java.util.List;
import me.filoghost.holographicdisplays.core.base.BaseItemHologramLine;
import me.filoghost.holographicdisplays.core.base.BaseTextHologramLine;
import me.filoghost.holographicdisplays.core.base.EditableHologramLine;
import java.util.LinkedList;
import java.util.Collection;
import me.filoghost.holographicdisplays.core.listener.LineClickListener;
import me.filoghost.holographicdisplays.core.placeholder.tracking.ActivePlaceholderTracker;
import me.filoghost.holographicdisplays.nms.common.NMSManager;

public class LineTrackerManager
{
    private final NMSManager nmsManager;
    private final ActivePlaceholderTracker placeholderTracker;
    private final LineClickListener lineClickListener;
    private final Collection<LineTracker<?>> lineTrackers;
    
    public LineTrackerManager(final NMSManager nmsManager, final ActivePlaceholderTracker placeholderTracker, final LineClickListener lineClickListener) {
        this.nmsManager = nmsManager;
        this.placeholderTracker = placeholderTracker;
        this.lineClickListener = lineClickListener;
        this.lineTrackers = new LinkedList<LineTracker<?>>();
    }
    
    public <T extends EditableHologramLine> void startTracking(final T line) {
        if (line instanceof BaseTextHologramLine) {
            this.lineTrackers.add(new TextLineTracker((BaseTextHologramLine)line, this.nmsManager, this.lineClickListener, this.placeholderTracker));
        }
        else {
            if (!(line instanceof BaseItemHologramLine)) {
                throw new UnsupportedOperationException("unsupported line class: " + line.getClass().getName());
            }
            this.lineTrackers.add(new ItemLineTracker((BaseItemHologramLine)line, this.nmsManager, this.lineClickListener));
        }
    }
    
    public void update(final List<CachedPlayer> onlinePlayers, final List<CachedPlayer> movedPlayers, final int maxViewRange) {
        final Iterator<LineTracker<?>> iterator = this.lineTrackers.iterator();
        while (iterator.hasNext()) {
            final LineTracker<?> lineTracker = iterator.next();
            if (lineTracker.shouldBeRemoved()) {
                iterator.remove();
                lineTracker.onRemoval();
            }
            else {
                lineTracker.update(onlinePlayers, movedPlayers, maxViewRange);
            }
        }
    }
    
    public void resetViewersAndSendDestroyPackets() {
        for (final LineTracker<?> tracker : this.lineTrackers) {
            tracker.resetViewersAndSendDestroyPackets();
        }
    }
    
    public void removeViewer(final Player player) {
        for (final LineTracker<?> tracker : this.lineTrackers) {
            tracker.removeViewer(player);
        }
    }
}
