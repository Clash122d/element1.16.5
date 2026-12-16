// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.exception;

import kotlin.jvm.internal.Intrinsics;
import java.time.Instant;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001c
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\f¨\u0006""" }, d2 = { "Lru/elementcraft/clans/model/exception/InviteCooldownException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "target", "Lorg/bukkit/entity/Player;", "unlockDate", "Ljava/time/Instant;", "<init>", "(Lorg/bukkit/entity/Player;Ljava/time/Instant;)V", "getTarget", "()Lorg/bukkit/entity/Player;", "getUnlockDate", "()Ljava/time/Instant;", "element-clans" })
public final class InviteCooldownException extends RuntimeException
{
    @NotNull
    private final Player target;
    @NotNull
    private final Instant unlockDate;
    
    public InviteCooldownException(@NotNull final Player target, @NotNull final Instant unlockDate) {
        Intrinsics.checkNotNullParameter((Object)target, "target");
        Intrinsics.checkNotNullParameter((Object)unlockDate, "unlockDate");
        this.target = target;
        this.unlockDate = unlockDate;
    }
    
    @NotNull
    public final Player getTarget() {
        return this.target;
    }
    
    @NotNull
    public final Instant getUnlockDate() {
        return this.unlockDate;
    }
}
