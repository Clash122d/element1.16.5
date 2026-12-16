// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.result;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.text.Component;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0012
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010\b¨\u0006
                                                   """ }, d2 = { "Lru/elementcraft/clans/model/result/RejectQueryResult;", "", "callerClanDisplayName", "Lnet/kyori/adventure/text/Component;", "targetClanDisplayName", "<init>", "(Lnet/kyori/adventure/text/Component;Lnet/kyori/adventure/text/Component;)V", "getCallerClanDisplayName", "()Lnet/kyori/adventure/text/Component;", "getTargetClanDisplayName", "element-clans" })
public final class RejectQueryResult
{
    @NotNull
    private final Component callerClanDisplayName;
    @NotNull
    private final Component targetClanDisplayName;
    
    public RejectQueryResult(@NotNull final Component callerClanDisplayName, @NotNull final Component targetClanDisplayName) {
        Intrinsics.checkNotNullParameter((Object)callerClanDisplayName, "callerClanDisplayName");
        Intrinsics.checkNotNullParameter((Object)targetClanDisplayName, "targetClanDisplayName");
        this.callerClanDisplayName = callerClanDisplayName;
        this.targetClanDisplayName = targetClanDisplayName;
    }
    
    @NotNull
    public final Component getCallerClanDisplayName() {
        return this.callerClanDisplayName;
    }
    
    @NotNull
    public final Component getTargetClanDisplayName() {
        return this.targetClanDisplayName;
    }
}
