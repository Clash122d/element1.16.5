// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.exception;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.text.Component;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001c
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b	\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010	R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/clans/model/exception/ClanWarTargetClanHasTooFewOnlineWarriorsException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "targetClanDisplayName", "Lnet/kyori/adventure/text/Component;", "onlineWarriorsCount", "", "minTeamSize", "<init>", "(Lnet/kyori/adventure/text/Component;II)V", "getTargetClanDisplayName", "()Lnet/kyori/adventure/text/Component;", "getOnlineWarriorsCount", "()I", "getMinTeamSize", "element-clans" })
public final class ClanWarTargetClanHasTooFewOnlineWarriorsException extends Exception
{
    @NotNull
    private final Component targetClanDisplayName;
    private final int onlineWarriorsCount;
    private final int minTeamSize;
    
    public ClanWarTargetClanHasTooFewOnlineWarriorsException(@NotNull final Component targetClanDisplayName, final int onlineWarriorsCount, final int minTeamSize) {
        Intrinsics.checkNotNullParameter((Object)targetClanDisplayName, "targetClanDisplayName");
        this.targetClanDisplayName = targetClanDisplayName;
        this.onlineWarriorsCount = onlineWarriorsCount;
        this.minTeamSize = minTeamSize;
    }
    
    @NotNull
    public final Component getTargetClanDisplayName() {
        return this.targetClanDisplayName;
    }
    
    public final int getOnlineWarriorsCount() {
        return this.onlineWarriorsCount;
    }
    
    public final int getMinTeamSize() {
        return this.minTeamSize;
    }
}
