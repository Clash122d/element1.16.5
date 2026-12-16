// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.exception;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0016
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0007\u0010\b¨\u0006	""" }, d2 = { "Lru/elementcraft/clans/model/exception/NoSuchInviteException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "clanName", "", "<init>", "(Ljava/lang/String;)V", "getClanName", "()Ljava/lang/String;", "element-clans" })
public final class NoSuchInviteException extends RuntimeException
{
    @NotNull
    private final String clanName;
    
    public NoSuchInviteException(@NotNull final String clanName) {
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        this.clanName = clanName;
    }
    
    @NotNull
    public final String getClanName() {
        return this.clanName;
    }
}
