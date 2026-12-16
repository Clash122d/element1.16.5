// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.spectate;

import me.realized.duels.api.arena.Arena;
import lombok.Generated;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import me.realized.duels.arena.ArenaImpl;
import java.util.UUID;
import ru.elementcraft.commons.paper.spectate.SpectateService;
import me.realized.duels.api.spectate.Spectator;

public class SpectatorImpl implements Spectator, SpectateService.SpectateOwner
{
    private final UUID uuid;
    private final UUID targetUuid;
    private final String targetName;
    private final ArenaImpl arena;
    
    SpectatorImpl(final Player owner, final Player target, final ArenaImpl arena) {
        this.uuid = owner.getUniqueId();
        this.targetUuid = target.getUniqueId();
        this.targetName = target.getName();
        this.arena = arena;
    }
    
    @Nullable
    @Override
    public Player getPlayer() {
        return Bukkit.getPlayer(this.uuid);
    }
    
    @Nullable
    @Override
    public Player getTarget() {
        return Bukkit.getPlayer(this.targetUuid);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final SpectatorImpl spectator = (SpectatorImpl)other;
        return Objects.equals(this.uuid, spectator.uuid);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.uuid);
    }
    
    @Generated
    @Override
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    @Override
    public UUID getTargetUuid() {
        return this.targetUuid;
    }
    
    @Generated
    public String getTargetName() {
        return this.targetName;
    }
    
    @Generated
    @Override
    public ArenaImpl getArena() {
        return this.arena;
    }
}
