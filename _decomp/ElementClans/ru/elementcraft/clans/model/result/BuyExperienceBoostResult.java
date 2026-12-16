// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.result;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000 
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\r
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001J	\u0010\u0016\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010
                                                   ¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/clans/model/result/BuyExperienceBoostResult;", "", "clanId", "", "clanName", "", "newBoostCount", "<init>", "(ILjava/lang/String;I)V", "getClanId", "()I", "getClanName", "()Ljava/lang/String;", "getNewBoostCount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "element-clans" })
public final class BuyExperienceBoostResult
{
    private final int clanId;
    @NotNull
    private final String clanName;
    private final int newBoostCount;
    
    public BuyExperienceBoostResult(final int clanId, @NotNull final String clanName, final int newBoostCount) {
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        this.clanId = clanId;
        this.clanName = clanName;
        this.newBoostCount = newBoostCount;
    }
    
    public final int getClanId() {
        return this.clanId;
    }
    
    @NotNull
    public final String getClanName() {
        return this.clanName;
    }
    
    public final int getNewBoostCount() {
        return this.newBoostCount;
    }
    
    public final int component1() {
        return this.clanId;
    }
    
    @NotNull
    public final String component2() {
        return this.clanName;
    }
    
    public final int component3() {
        return this.newBoostCount;
    }
    
    @NotNull
    public final BuyExperienceBoostResult copy(final int clanId, @NotNull final String clanName, final int newBoostCount) {
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        return new BuyExperienceBoostResult(clanId, clanName, newBoostCount);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "BuyExperienceBoostResult(clanId=" + this.clanId + ", clanName=" + this.clanName + ", newBoostCount=" + this.newBoostCount;
    }
    
    @Override
    public int hashCode() {
        int result = Integer.hashCode(this.clanId);
        result = result * 31 + this.clanName.hashCode();
        result = result * 31 + Integer.hashCode(this.newBoostCount);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuyExperienceBoostResult)) {
            return false;
        }
        final BuyExperienceBoostResult buyExperienceBoostResult = (BuyExperienceBoostResult)other;
        return this.clanId == buyExperienceBoostResult.clanId && Intrinsics.areEqual((Object)this.clanName, (Object)buyExperienceBoostResult.clanName) && this.newBoostCount == buyExperienceBoostResult.newBoostCount;
    }
}
