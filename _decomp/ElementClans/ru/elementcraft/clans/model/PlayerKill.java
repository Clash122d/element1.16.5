// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import java.time.Instant;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00006
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u000f
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b	\u0010
                                                   J	\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0014\u001a\u00020\u0006H\u00c6\u0003J	\u0010\u0015\u001a\u00020\bH\u00c6\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J	\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f""" }, d2 = { "Lru/elementcraft/clans/model/PlayerKill;", "", "killerUuid", "Ljava/util/UUID;", "victimUuid", "date", "Ljava/time/Instant;", "type", "Lru/elementcraft/clans/model/PlayerKill$Type;", "<init>", "(Ljava/util/UUID;Ljava/util/UUID;Ljava/time/Instant;Lru/elementcraft/clans/model/PlayerKill$Type;)V", "getKillerUuid", "()Ljava/util/UUID;", "getVictimUuid", "getDate", "()Ljava/time/Instant;", "getType", "()Lru/elementcraft/clans/model/PlayerKill$Type;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Type", "element-clans" })
public final class PlayerKill
{
    @NotNull
    private final UUID killerUuid;
    @NotNull
    private final UUID victimUuid;
    @NotNull
    private final Instant date;
    @NotNull
    private final Type type;
    
    public PlayerKill(@NotNull final UUID killerUuid, @NotNull final UUID victimUuid, @NotNull final Instant date, @NotNull final Type type) {
        Intrinsics.checkNotNullParameter((Object)killerUuid, "killerUuid");
        Intrinsics.checkNotNullParameter((Object)victimUuid, "victimUuid");
        Intrinsics.checkNotNullParameter((Object)date, "date");
        Intrinsics.checkNotNullParameter((Object)type, "type");
        this.killerUuid = killerUuid;
        this.victimUuid = victimUuid;
        this.date = date;
        this.type = type;
    }
    
    @NotNull
    public final UUID getKillerUuid() {
        return this.killerUuid;
    }
    
    @NotNull
    public final UUID getVictimUuid() {
        return this.victimUuid;
    }
    
    @NotNull
    public final Instant getDate() {
        return this.date;
    }
    
    @NotNull
    public final Type getType() {
        return this.type;
    }
    
    @NotNull
    public final UUID component1() {
        return this.killerUuid;
    }
    
    @NotNull
    public final UUID component2() {
        return this.victimUuid;
    }
    
    @NotNull
    public final Instant component3() {
        return this.date;
    }
    
    @NotNull
    public final Type component4() {
        return this.type;
    }
    
    @NotNull
    public final PlayerKill copy(@NotNull final UUID killerUuid, @NotNull final UUID victimUuid, @NotNull final Instant date, @NotNull final Type type) {
        Intrinsics.checkNotNullParameter((Object)killerUuid, "killerUuid");
        Intrinsics.checkNotNullParameter((Object)victimUuid, "victimUuid");
        Intrinsics.checkNotNullParameter((Object)date, "date");
        Intrinsics.checkNotNullParameter((Object)type, "type");
        return new PlayerKill(killerUuid, victimUuid, date, type);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "PlayerKill(killerUuid=" + this.killerUuid + ", victimUuid=" + this.victimUuid + ", date=" + this.date + ", type=" + this.type;
    }
    
    @Override
    public int hashCode() {
        int result = this.killerUuid.hashCode();
        result = result * 31 + this.victimUuid.hashCode();
        result = result * 31 + this.date.hashCode();
        result = result * 31 + this.type.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerKill)) {
            return false;
        }
        final PlayerKill playerKill = (PlayerKill)other;
        return Intrinsics.areEqual((Object)this.killerUuid, (Object)playerKill.killerUuid) && Intrinsics.areEqual((Object)this.victimUuid, (Object)playerKill.victimUuid) && Intrinsics.areEqual((Object)this.date, (Object)playerKill.date) && this.type == playerKill.type;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0012
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0010
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b	j\u0002\b
                                                       ¨\u0006\u000b""" }, d2 = { "Lru/elementcraft/clans/model/PlayerKill$Type;", "", "ratingValue", "", "<init>", "(Ljava/lang/String;II)V", "getRatingValue", "()I", "GENERAL", "DUEL", "WAR", "element-clans" })
    public enum Type
    {
        private final int ratingValue;
        
        GENERAL(1), 
        DUEL(2), 
        WAR(3);
        
        private static final /* synthetic */ Type[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;
        
        private Type(final int ratingValue) {
            this.ratingValue = ratingValue;
        }
        
        public final int getRatingValue() {
            return this.ratingValue;
        }
        
        @NotNull
        public static EnumEntries<Type> getEntries() {
            return (EnumEntries<Type>)Type.$ENTRIES;
        }
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])Type.$VALUES);
        }
    }
}
