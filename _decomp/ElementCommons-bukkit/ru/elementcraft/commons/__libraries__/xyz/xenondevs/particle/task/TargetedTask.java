// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.task;

import java.util.Objects;
import java.util.List;
import org.bukkit.entity.Player;
import java.util.Collection;

public final class TargetedTask extends ParticleTask
{
    private final Collection<Player> targets;
    
    public TargetedTask(final List<Object> packets, final int tickDelay, final Collection<Player> targets) {
        super(packets, tickDelay);
        this.targets = Objects.requireNonNull(targets);
    }
    
    @Override
    public Collection<Player> getTargetPlayers() {
        return this.targets;
    }
}
