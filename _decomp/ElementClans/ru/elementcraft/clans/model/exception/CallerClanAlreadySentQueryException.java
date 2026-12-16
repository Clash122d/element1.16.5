// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.exception;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.text.Component;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0016
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0007\u0010\b¨\u0006	""" }, d2 = { "Lru/elementcraft/clans/model/exception/CallerClanAlreadySentQueryException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "targetClanDisplayName", "Lnet/kyori/adventure/text/Component;", "<init>", "(Lnet/kyori/adventure/text/Component;)V", "getTargetClanDisplayName", "()Lnet/kyori/adventure/text/Component;", "element-clans" })
public final class CallerClanAlreadySentQueryException extends Exception
{
    @NotNull
    private final Component targetClanDisplayName;
    
    public CallerClanAlreadySentQueryException(@NotNull final Component targetClanDisplayName) {
        Intrinsics.checkNotNullParameter((Object)targetClanDisplayName, "targetClanDisplayName");
        this.targetClanDisplayName = targetClanDisplayName;
    }
    
    @NotNull
    public final Component getTargetClanDisplayName() {
        return this.targetClanDisplayName;
    }
}
