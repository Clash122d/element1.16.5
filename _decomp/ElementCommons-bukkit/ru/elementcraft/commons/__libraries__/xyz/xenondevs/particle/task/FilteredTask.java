// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.task;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import java.util.Collection;
import java.util.Objects;
import java.util.List;
import org.bukkit.entity.Player;
import java.util.function.Predicate;

public final class FilteredTask extends ParticleTask
{
    private final Predicate<Player> filter;
    
    public FilteredTask(final List<Object> packets, final int tickDelay, final Predicate<Player> filter) {
        super(packets, tickDelay);
        this.filter = Objects.requireNonNull(filter);
    }
    
    @Override
    public Collection<Player> getTargetPlayers() {
        return Bukkit.getOnlinePlayers().stream().filter((Predicate<? super Object>)this.filter).collect((Collector<? super Object, ?, Collection<Player>>)Collectors.toList());
    }
}
