// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.result;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import java.util.UUID;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000*
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\b\r
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b	\u0010
                                                   J	\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001J	\u0010\u0019\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a""" }, d2 = { "Lru/elementcraft/clans/model/result/ClanDisbandResult;", "", "clanId", "", "clanName", "", "oldMembers", "", "Ljava/util/UUID;", "<init>", "(ILjava/lang/String;Ljava/util/Collection;)V", "getClanId", "()I", "getClanName", "()Ljava/lang/String;", "getOldMembers", "()Ljava/util/Collection;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "element-clans" })
public final class ClanDisbandResult
{
    private final int clanId;
    @NotNull
    private final String clanName;
    @NotNull
    private final Collection<UUID> oldMembers;
    
    public ClanDisbandResult(final int clanId, @NotNull final String clanName, @NotNull final Collection<UUID> oldMembers) {
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        Intrinsics.checkNotNullParameter((Object)oldMembers, "oldMembers");
        this.clanId = clanId;
        this.clanName = clanName;
        this.oldMembers = oldMembers;
    }
    
    public final int getClanId() {
        return this.clanId;
    }
    
    @NotNull
    public final String getClanName() {
        return this.clanName;
    }
    
    @NotNull
    public final Collection<UUID> getOldMembers() {
        return this.oldMembers;
    }
    
    public final int component1() {
        return this.clanId;
    }
    
    @NotNull
    public final String component2() {
        return this.clanName;
    }
    
    @NotNull
    public final Collection<UUID> component3() {
        return this.oldMembers;
    }
    
    @NotNull
    public final ClanDisbandResult copy(final int clanId, @NotNull final String clanName, @NotNull final Collection<UUID> oldMembers) {
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        Intrinsics.checkNotNullParameter((Object)oldMembers, "oldMembers");
        return new ClanDisbandResult(clanId, clanName, oldMembers);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ClanDisbandResult(clanId=" + this.clanId + ", clanName=" + this.clanName + ", oldMembers=" + this.oldMembers;
    }
    
    @Override
    public int hashCode() {
        int result = Integer.hashCode(this.clanId);
        result = result * 31 + this.clanName.hashCode();
        result = result * 31 + this.oldMembers.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClanDisbandResult)) {
            return false;
        }
        final ClanDisbandResult clanDisbandResult = (ClanDisbandResult)other;
        return this.clanId == clanDisbandResult.clanId && Intrinsics.areEqual((Object)this.clanName, (Object)clanDisbandResult.clanName) && Intrinsics.areEqual((Object)this.oldMembers, (Object)clanDisbandResult.oldMembers);
    }
}
