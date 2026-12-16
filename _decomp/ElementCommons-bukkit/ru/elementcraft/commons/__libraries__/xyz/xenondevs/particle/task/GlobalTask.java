// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.task;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import java.util.Collection;
import java.util.List;

public final class GlobalTask extends ParticleTask
{
    public GlobalTask(final List<Object> packets, final int tickDelay) {
        super(packets, tickDelay);
    }
    
    @Override
    public Collection<Player> getTargetPlayers() {
        return Bukkit.getOnlinePlayers();
    }
}
