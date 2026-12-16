// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.result;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000(
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0006
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u000f
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b	\u0010
                                                   J	\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0014\u001a\u00020\u0006H\u00c6\u0003J	\u0010\u0015\u001a\u00020\bH\u00c6\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001J	\u0010\u001b\u001a\u00020\bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c""" }, d2 = { "Lru/elementcraft/clans/model/result/BuyLevelResult;", "", "clanId", "", "newLevel", "newExperience", "", "clanName", "", "<init>", "(IIDLjava/lang/String;)V", "getClanId", "()I", "getNewLevel", "getNewExperience", "()D", "getClanName", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "element-clans" })
public final class BuyLevelResult
{
    private final int clanId;
    private final int newLevel;
    private final double newExperience;
    @NotNull
    private final String clanName;
    
    public BuyLevelResult(final int clanId, final int newLevel, final double newExperience, @NotNull final String clanName) {
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        this.clanId = clanId;
        this.newLevel = newLevel;
        this.newExperience = newExperience;
        this.clanName = clanName;
    }
    
    public final int getClanId() {
        return this.clanId;
    }
    
    public final int getNewLevel() {
        return this.newLevel;
    }
    
    public final double getNewExperience() {
        return this.newExperience;
    }
    
    @NotNull
    public final String getClanName() {
        return this.clanName;
    }
    
    public final int component1() {
        return this.clanId;
    }
    
    public final int component2() {
        return this.newLevel;
    }
    
    public final double component3() {
        return this.newExperience;
    }
    
    @NotNull
    public final String component4() {
        return this.clanName;
    }
    
    @NotNull
    public final BuyLevelResult copy(final int clanId, final int newLevel, final double newExperience, @NotNull final String clanName) {
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        return new BuyLevelResult(clanId, newLevel, newExperience, clanName);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "BuyLevelResult(clanId=" + this.clanId + ", newLevel=" + this.newLevel + ", newExperience=" + this.newExperience + ", clanName=" + this.clanName;
    }
    
    @Override
    public int hashCode() {
        int result = Integer.hashCode(this.clanId);
        result = result * 31 + Integer.hashCode(this.newLevel);
        result = result * 31 + Double.hashCode(this.newExperience);
        result = result * 31 + this.clanName.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuyLevelResult)) {
            return false;
        }
        final BuyLevelResult buyLevelResult = (BuyLevelResult)other;
        return this.clanId == buyLevelResult.clanId && this.newLevel == buyLevelResult.newLevel && Double.compare(this.newExperience, buyLevelResult.newExperience) == 0 && Intrinsics.areEqual((Object)this.clanName, (Object)buyLevelResult.clanName);
    }
}
