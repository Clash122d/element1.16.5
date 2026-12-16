// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.command.argument;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012" }, d2 = { "Lxyz/jpenilla/announcerplus/command/argument/WorldPlayers;", "", "players", "", "Lorg/bukkit/entity/Player;", "<init>", "(Ljava/util/Collection;)V", "getPlayers", "()Ljava/util/Collection;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AnnouncerPlus" })
public final class WorldPlayers
{
    @NotNull
    private final Collection<Player> players;
    
    public WorldPlayers(@NotNull final Collection<? extends Player> players) {
        Intrinsics.checkNotNullParameter(players, "players");
        this.players = (Collection<Player>)players;
    }
    
    @NotNull
    public final Collection<Player> getPlayers() {
        return this.players;
    }
    
    @NotNull
    public final Collection<Player> component1() {
        return this.players;
    }
    
    @NotNull
    public final WorldPlayers copy(@NotNull final Collection<? extends Player> players) {
        Intrinsics.checkNotNullParameter(players, "players");
        return new WorldPlayers(players);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "WorldPlayers(players=" + this.players + ')';
    }
    
    @Override
    public int hashCode() {
        return this.players.hashCode();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof WorldPlayers && Intrinsics.areEqual(this.players, ((WorldPlayers)other).players));
    }
}
