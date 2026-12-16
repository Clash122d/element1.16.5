// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.war;

import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.paper.ExtensionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00008
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0011
                                                   \u0002\u0010\u0002
                                                   \u0002\b
                                                   
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\b\b\u0002\u0010
                                                   \u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u001c\u001a\u00020\u001dJ	\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001f\u001a\u00020\u0005H\u00c6\u0003J	\u0010 \u001a\u00020\u0007H\u00c6\u0003J	\u0010!\u001a\u00020	H\u00c6\u0003J	\u0010"\u001a\u00020\u000bH\u00c6\u0003J;\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020	2\b\b\u0002\u0010
                                                   \u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010&\u001a\u00020\u0007H\u00d6\u0001J	\u0010'\u001a\u00020(H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0010\u0010\u0011"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020	¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010
                                                   \u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0019"\u0004\b\u001a\u0010\u001b¨\u0006)""" }, d2 = { "Lru/elementcraft/clans/model/war/WarMember;", "", "uuid", "Ljava/util/UUID;", "player", "Lorg/bukkit/entity/Player;", "clanId", "", "sourceLocation", "Lorg/bukkit/Location;", "dead", "", "<init>", "(Ljava/util/UUID;Lorg/bukkit/entity/Player;ILorg/bukkit/Location;Z)V", "getUuid", "()Ljava/util/UUID;", "getPlayer", "()Lorg/bukkit/entity/Player;", "setPlayer", "(Lorg/bukkit/entity/Player;)V", "getClanId", "()I", "getSourceLocation", "()Lorg/bukkit/Location;", "getDead", "()Z", "setDead", "(Z)V", "returnToSourceLocation", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "element-clans" })
public final class WarMember
{
    @NotNull
    private final UUID uuid;
    @NotNull
    private Player player;
    private final int clanId;
    @NotNull
    private final Location sourceLocation;
    private boolean dead;
    
    public WarMember(@NotNull final UUID uuid, @NotNull final Player player, final int clanId, @NotNull final Location sourceLocation, final boolean dead) {
        Intrinsics.checkNotNullParameter((Object)uuid, "uuid");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)sourceLocation, "sourceLocation");
        this.uuid = uuid;
        this.player = player;
        this.clanId = clanId;
        this.sourceLocation = sourceLocation;
        this.dead = dead;
    }
    
    @NotNull
    public final UUID getUuid() {
        return this.uuid;
    }
    
    @NotNull
    public final Player getPlayer() {
        return this.player;
    }
    
    public final void setPlayer(@NotNull final Player <set-?>) {
        Intrinsics.checkNotNullParameter((Object)<set-?>, "<set-?>");
        this.player = <set-?>;
    }
    
    public final int getClanId() {
        return this.clanId;
    }
    
    @NotNull
    public final Location getSourceLocation() {
        return this.sourceLocation;
    }
    
    public final boolean getDead() {
        return this.dead;
    }
    
    public final void setDead(final boolean <set-?>) {
        this.dead = <set-?>;
    }
    
    public final void returnToSourceLocation() {
        ExtensionsKt.runSync(WarMember::returnToSourceLocation$lambda$0).join();
    }
    
    @NotNull
    public final UUID component1() {
        return this.uuid;
    }
    
    @NotNull
    public final Player component2() {
        return this.player;
    }
    
    public final int component3() {
        return this.clanId;
    }
    
    @NotNull
    public final Location component4() {
        return this.sourceLocation;
    }
    
    public final boolean component5() {
        return this.dead;
    }
    
    @NotNull
    public final WarMember copy(@NotNull final UUID uuid, @NotNull final Player player, final int clanId, @NotNull final Location sourceLocation, final boolean dead) {
        Intrinsics.checkNotNullParameter((Object)uuid, "uuid");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)sourceLocation, "sourceLocation");
        return new WarMember(uuid, player, clanId, sourceLocation, dead);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "WarMember(uuid=" + this.uuid + ", player=" + this.player + ", clanId=" + this.clanId + ", sourceLocation=" + this.sourceLocation + ", dead=" + this.dead;
    }
    
    @Override
    public int hashCode() {
        int result = this.uuid.hashCode();
        result = result * 31 + this.player.hashCode();
        result = result * 31 + Integer.hashCode(this.clanId);
        result = result * 31 + this.sourceLocation.hashCode();
        result = result * 31 + Boolean.hashCode(this.dead);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WarMember)) {
            return false;
        }
        final WarMember warMember = (WarMember)other;
        return Intrinsics.areEqual((Object)this.uuid, (Object)warMember.uuid) && Intrinsics.areEqual((Object)this.player, (Object)warMember.player) && this.clanId == warMember.clanId && Intrinsics.areEqual((Object)this.sourceLocation, (Object)warMember.sourceLocation) && this.dead == warMember.dead;
    }
    
    private static final boolean returnToSourceLocation$lambda$0(final WarMember this$0) {
        return this$0.player.teleport(this$0.sourceLocation);
    }
}
