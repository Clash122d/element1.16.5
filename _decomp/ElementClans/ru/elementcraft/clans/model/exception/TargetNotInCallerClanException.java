// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.exception;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.LocalOfflinePlayer;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0016
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0007\u0010\b¨\u0006	""" }, d2 = { "Lru/elementcraft/clans/model/exception/TargetNotInCallerClanException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "target", "Lru/elementcraft/commons/paper/LocalOfflinePlayer;", "<init>", "(Lru/elementcraft/commons/paper/LocalOfflinePlayer;)V", "getTarget", "()Lru/elementcraft/commons/paper/LocalOfflinePlayer;", "element-clans" })
public final class TargetNotInCallerClanException extends RuntimeException
{
    @NotNull
    private final LocalOfflinePlayer target;
    
    public TargetNotInCallerClanException(@NotNull final LocalOfflinePlayer target) {
        Intrinsics.checkNotNullParameter((Object)target, "target");
        this.target = target;
    }
    
    @NotNull
    public final LocalOfflinePlayer getTarget() {
        return this.target;
    }
}
