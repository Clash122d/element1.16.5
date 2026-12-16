// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.task;

import java.util.Objects;
import java.util.List;
import org.bukkit.entity.Player;
import java.util.Collection;
import java.util.function.Supplier;

public final class SuppliedTask extends ParticleTask
{
    private final Supplier<Collection<Player>> supplier;
    
    public SuppliedTask(final List<Object> packets, final int tickDelay, final Supplier<Collection<Player>> supplier) {
        super(packets, tickDelay);
        this.supplier = Objects.requireNonNull(supplier);
    }
    
    @Override
    public Collection<Player> getTargetPlayers() {
        return this.supplier.get();
    }
}
