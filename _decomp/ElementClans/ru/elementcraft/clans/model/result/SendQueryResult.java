// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.result;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.text.Component;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000(
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\f
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001J	\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010
                                                   R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010¨\u0006\u0018""" }, d2 = { "Lru/elementcraft/clans/model/result/SendQueryResult;", "", "callerClanId", "", "targetClanId", "targetClanDisplayName", "Lnet/kyori/adventure/text/Component;", "<init>", "(IILnet/kyori/adventure/text/Component;)V", "getCallerClanId", "()I", "getTargetClanId", "getTargetClanDisplayName", "()Lnet/kyori/adventure/text/Component;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "element-clans" })
public final class SendQueryResult
{
    private final int callerClanId;
    private final int targetClanId;
    @NotNull
    private final Component targetClanDisplayName;
    
    public SendQueryResult(final int callerClanId, final int targetClanId, @NotNull final Component targetClanDisplayName) {
        Intrinsics.checkNotNullParameter((Object)targetClanDisplayName, "targetClanDisplayName");
        this.callerClanId = callerClanId;
        this.targetClanId = targetClanId;
        this.targetClanDisplayName = targetClanDisplayName;
    }
    
    public final int getCallerClanId() {
        return this.callerClanId;
    }
    
    public final int getTargetClanId() {
        return this.targetClanId;
    }
    
    @NotNull
    public final Component getTargetClanDisplayName() {
        return this.targetClanDisplayName;
    }
    
    public final int component1() {
        return this.callerClanId;
    }
    
    public final int component2() {
        return this.targetClanId;
    }
    
    @NotNull
    public final Component component3() {
        return this.targetClanDisplayName;
    }
    
    @NotNull
    public final SendQueryResult copy(final int callerClanId, final int targetClanId, @NotNull final Component targetClanDisplayName) {
        Intrinsics.checkNotNullParameter((Object)targetClanDisplayName, "targetClanDisplayName");
        return new SendQueryResult(callerClanId, targetClanId, targetClanDisplayName);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "SendQueryResult(callerClanId=" + this.callerClanId + ", targetClanId=" + this.targetClanId + ", targetClanDisplayName=" + this.targetClanDisplayName;
    }
    
    @Override
    public int hashCode() {
        int result = Integer.hashCode(this.callerClanId);
        result = result * 31 + Integer.hashCode(this.targetClanId);
        result = result * 31 + this.targetClanDisplayName.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendQueryResult)) {
            return false;
        }
        final SendQueryResult sendQueryResult = (SendQueryResult)other;
        return this.callerClanId == sendQueryResult.callerClanId && this.targetClanId == sendQueryResult.targetClanId && Intrinsics.areEqual((Object)this.targetClanDisplayName, (Object)sendQueryResult.targetClanDisplayName);
    }
}
