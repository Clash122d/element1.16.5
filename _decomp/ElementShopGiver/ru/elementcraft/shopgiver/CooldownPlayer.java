// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00004
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010%
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010	
                                                   \u0002\b\f
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010	J	\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u00c6\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J	\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\f\u0010"\u0004\b\u000e\u0010\u000f¨\u0006\u001a""" }, d2 = { "Lru/elementcraft/shopgiver/CooldownPlayer;", "", "uuid", "Ljava/util/UUID;", "data", "", "Lru/elementcraft/shopgiver/ScrollItemType;", "", "<init>", "(Ljava/util/UUID;Ljava/util/Map;)V", "getUuid", "()Ljava/util/UUID;", "getData", "()Ljava/util/Map;", "setData", "(Ljava/util/Map;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-shop-giver" })
public final class CooldownPlayer
{
    @NotNull
    private final UUID uuid;
    @NotNull
    private Map<ScrollItemType, Long> data;
    
    public CooldownPlayer(@NotNull final UUID uuid, @NotNull final Map<ScrollItemType, Long> data) {
        Intrinsics.checkNotNullParameter((Object)uuid, "uuid");
        Intrinsics.checkNotNullParameter((Object)data, "data");
        this.uuid = uuid;
        this.data = data;
    }
    
    @NotNull
    public final UUID getUuid() {
        return this.uuid;
    }
    
    @NotNull
    public final Map<ScrollItemType, Long> getData() {
        return this.data;
    }
    
    public final void setData(@NotNull final Map<ScrollItemType, Long> <set-?>) {
        Intrinsics.checkNotNullParameter((Object)<set-?>, "<set-?>");
        this.data = <set-?>;
    }
    
    @NotNull
    public final UUID component1() {
        return this.uuid;
    }
    
    @NotNull
    public final Map<ScrollItemType, Long> component2() {
        return this.data;
    }
    
    @NotNull
    public final CooldownPlayer copy(@NotNull final UUID uuid, @NotNull final Map<ScrollItemType, Long> data) {
        Intrinsics.checkNotNullParameter((Object)uuid, "uuid");
        Intrinsics.checkNotNullParameter((Object)data, "data");
        return new CooldownPlayer(uuid, data);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "CooldownPlayer(uuid=" + this.uuid + ", data=" + this.data;
    }
    
    @Override
    public int hashCode() {
        int result = this.uuid.hashCode();
        result = result * 31 + this.data.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CooldownPlayer)) {
            return false;
        }
        final CooldownPlayer cooldownPlayer = (CooldownPlayer)other;
        return Intrinsics.areEqual((Object)this.uuid, (Object)cooldownPlayer.uuid) && Intrinsics.areEqual((Object)this.data, (Object)cooldownPlayer.data);
    }
}
