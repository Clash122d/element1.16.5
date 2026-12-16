// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.mappings;

import java.util.Objects;
import org.bukkit.entity.Player;

public final class ViaPacketData
{
    private final Player player;
    private final long seed;
    private final int gamemodeId;
    private final boolean isFlat;
    
    public ViaPacketData(final Player player, final long seed, final int gamemodeId, final boolean isFlat) {
        this.player = player;
        this.seed = seed;
        this.gamemodeId = gamemodeId;
        this.isFlat = isFlat;
    }
    
    public Player player() {
        return this.player;
    }
    
    public long seed() {
        return this.seed;
    }
    
    public int gamemodeId() {
        return this.gamemodeId;
    }
    
    public boolean isFlat() {
        return this.isFlat;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ViaPacketData)) {
            return false;
        }
        final ViaPacketData viaPacketData = (ViaPacketData)o;
        return Objects.equals(this.player, viaPacketData.player) && this.seed == viaPacketData.seed && this.gamemodeId == viaPacketData.gamemodeId && this.isFlat == viaPacketData.isFlat;
    }
    
    @Override
    public int hashCode() {
        return (((0 * 31 + Objects.hashCode(this.player)) * 31 + Long.hashCode(this.seed)) * 31 + Integer.hashCode(this.gamemodeId)) * 31 + Boolean.hashCode(this.isFlat);
    }
    
    @Override
    public String toString() {
        return String.format("%s[player=%s, seed=%s, gamemodeId=%s, isFlat=%s]", this.getClass().getSimpleName(), Objects.toString(this.player), Long.toString(this.seed), Integer.toString(this.gamemodeId), Boolean.toString(this.isFlat));
    }
}
