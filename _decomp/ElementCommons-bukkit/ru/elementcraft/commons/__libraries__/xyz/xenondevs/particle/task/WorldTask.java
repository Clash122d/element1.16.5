// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.task;

import org.bukkit.entity.Player;
import java.util.Collection;
import java.util.List;
import org.bukkit.World;

public final class WorldTask extends ParticleTask
{
    private final World world;
    
    public WorldTask(final List<Object> packets, final int tickDelay, final World world) {
        super(packets, tickDelay);
        this.world = world;
    }
    
    @Override
    public Collection<Player> getTargetPlayers() {
        return this.world.getPlayers();
    }
}
