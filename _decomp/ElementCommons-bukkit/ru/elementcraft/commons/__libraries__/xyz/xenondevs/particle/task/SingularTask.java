// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.task;

import java.util.Collection;
import java.util.Collections;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import java.util.Objects;
import java.util.List;
import java.util.UUID;

public final class SingularTask extends ParticleTask
{
    private final UUID target;
    
    public SingularTask(final List<Object> packets, final int tickDelay, final UUID target) {
        super(packets, tickDelay);
        this.target = Objects.requireNonNull(target);
    }
    
    public SingularTask(final List<Object> packets, final int tickDelay, final Player target) {
        super(packets, tickDelay);
        this.target = Objects.requireNonNull(target).getUniqueId();
    }
    
    @Override
    public List<Player> getTargetPlayers() {
        final Player player = Bukkit.getPlayer(this.target);
        return (player == null) ? Collections.EMPTY_LIST : Collections.singletonList(player);
    }
}
