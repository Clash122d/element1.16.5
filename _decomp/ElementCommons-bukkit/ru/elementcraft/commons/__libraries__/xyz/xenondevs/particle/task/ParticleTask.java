// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.task;

import org.bukkit.entity.Player;
import java.util.Collection;
import java.util.Objects;
import java.util.List;

public abstract class ParticleTask
{
    private final List<Object> packets;
    private final int tickDelay;
    
    public ParticleTask(final List<Object> packets, final int tickDelay) {
        this.packets = Objects.requireNonNull(packets);
        this.tickDelay = tickDelay;
    }
    
    public List<Object> getPackets() {
        return this.packets;
    }
    
    public int getTickDelay() {
        return this.tickDelay;
    }
    
    public abstract Collection<Player> getTargetPlayers();
}
