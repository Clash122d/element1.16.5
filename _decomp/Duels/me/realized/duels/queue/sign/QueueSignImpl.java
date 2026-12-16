// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.queue.sign;

import me.realized.duels.api.queue.DQueue;
import lombok.Generated;
import java.util.Objects;
import org.bukkit.Material;
import me.realized.duels.util.StringUtil;
import org.bukkit.block.Block;
import org.bukkit.block.Sign;
import me.realized.duels.queue.Queue;
import org.bukkit.Location;
import me.realized.duels.api.queue.sign.QueueSign;

public class QueueSignImpl implements QueueSign
{
    private final Location location;
    private final String[] lines;
    private final Queue queue;
    private boolean removed;
    private int lastInQueue;
    private long lastInMatch;
    
    public QueueSignImpl(final Location location, final String format, final Queue queue) {
        this.location = location;
        this.queue = queue;
        final String[] data = { "", "", "", "" };
        if (format != null) {
            final String[] lines = format.split("\n");
            System.arraycopy(lines, 0, data, 0, lines.length);
        }
        this.lines = data;
        final Block block = location.getBlock();
        if (!(block.getState() instanceof Sign)) {
            return;
        }
        final Sign sign = (Sign)block.getState();
        sign.setLine(0, this.replace(this.lines[0], 0, 0L));
        sign.setLine(1, this.replace(this.lines[1], 0, 0L));
        sign.setLine(2, this.replace(this.lines[2], 0, 0L));
        sign.setLine(3, this.replace(this.lines[3], 0, 0L));
        sign.update();
    }
    
    private String replace(final String line, final int inQueue, final long inMatch) {
        return StringUtil.color(line.replace("%in_queue%", String.valueOf(inQueue)).replace("%in_match%", String.valueOf(inMatch)));
    }
    
    public void update() {
        final Block block = this.location.getBlock();
        if (!(block.getState() instanceof Sign)) {
            return;
        }
        final Sign sign = (Sign)block.getState();
        if (this.queue.isRemoved()) {
            sign.setType(Material.AIR);
            sign.update();
            return;
        }
        final int inQueue = this.queue.getPlayers().size();
        final long inMatch = this.queue.getPlayersInMatch();
        if (this.lastInQueue == inQueue && this.lastInMatch == inMatch) {
            return;
        }
        this.lastInQueue = inQueue;
        this.lastInMatch = inMatch;
        sign.setLine(0, this.replace(this.lines[0], inQueue, inMatch));
        sign.setLine(1, this.replace(this.lines[1], inQueue, inMatch));
        sign.setLine(2, this.replace(this.lines[2], inQueue, inMatch));
        sign.setLine(3, this.replace(this.lines[3], inQueue, inMatch));
        sign.update();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final QueueSignImpl queueSign = (QueueSignImpl)o;
        return Objects.equals(this.queue, queueSign.getQueue());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.queue);
    }
    
    @Override
    public String toString() {
        return StringUtil.parse(this.location);
    }
    
    @Generated
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    @Generated
    public String[] getLines() {
        return this.lines;
    }
    
    @Generated
    @Override
    public Queue getQueue() {
        return this.queue;
    }
    
    @Generated
    @Override
    public boolean isRemoved() {
        return this.removed;
    }
    
    @Generated
    void setRemoved(final boolean removed) {
        this.removed = removed;
    }
}
