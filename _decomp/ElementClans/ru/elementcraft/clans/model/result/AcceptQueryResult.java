// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.result;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.text.Component;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0018
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u000b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010	R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010¨\u0006\u0010""" }, d2 = { "Lru/elementcraft/clans/model/result/AcceptQueryResult;", "", "callerClanId", "", "callerClanDisplayName", "Lnet/kyori/adventure/text/Component;", "targetClanId", "targetClanDisplayName", "<init>", "(ILnet/kyori/adventure/text/Component;ILnet/kyori/adventure/text/Component;)V", "getCallerClanId", "()I", "getCallerClanDisplayName", "()Lnet/kyori/adventure/text/Component;", "getTargetClanId", "getTargetClanDisplayName", "element-clans" })
public final class AcceptQueryResult
{
    private final int callerClanId;
    @NotNull
    private final Component callerClanDisplayName;
    private final int targetClanId;
    @NotNull
    private final Component targetClanDisplayName;
    
    public AcceptQueryResult(final int callerClanId, @NotNull final Component callerClanDisplayName, final int targetClanId, @NotNull final Component targetClanDisplayName) {
        Intrinsics.checkNotNullParameter((Object)callerClanDisplayName, "callerClanDisplayName");
        Intrinsics.checkNotNullParameter((Object)targetClanDisplayName, "targetClanDisplayName");
        this.callerClanId = callerClanId;
        this.callerClanDisplayName = callerClanDisplayName;
        this.targetClanId = targetClanId;
        this.targetClanDisplayName = targetClanDisplayName;
    }
    
    public final int getCallerClanId() {
        return this.callerClanId;
    }
    
    @NotNull
    public final Component getCallerClanDisplayName() {
        return this.callerClanDisplayName;
    }
    
    public final int getTargetClanId() {
        return this.targetClanId;
    }
    
    @NotNull
    public final Component getTargetClanDisplayName() {
        return this.targetClanDisplayName;
    }
}
