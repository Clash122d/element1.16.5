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
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J	\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010	\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010
                                                   \u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\r\u001a\u00020\u000eH\u00d6\u0001J	\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011""" }, d2 = { "Lru/elementcraft/clans/model/result/InvitationRejectResult;", "", "rejectedClanDisplayName", "Lnet/kyori/adventure/text/Component;", "<init>", "(Lnet/kyori/adventure/text/Component;)V", "getRejectedClanDisplayName", "()Lnet/kyori/adventure/text/Component;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-clans" })
public final class InvitationRejectResult
{
    @NotNull
    private final Component rejectedClanDisplayName;
    
    public InvitationRejectResult(@NotNull final Component rejectedClanDisplayName) {
        Intrinsics.checkNotNullParameter((Object)rejectedClanDisplayName, "rejectedClanDisplayName");
        this.rejectedClanDisplayName = rejectedClanDisplayName;
    }
    
    @NotNull
    public final Component getRejectedClanDisplayName() {
        return this.rejectedClanDisplayName;
    }
    
    @NotNull
    public final Component component1() {
        return this.rejectedClanDisplayName;
    }
    
    @NotNull
    public final InvitationRejectResult copy(@NotNull final Component rejectedClanDisplayName) {
        Intrinsics.checkNotNullParameter((Object)rejectedClanDisplayName, "rejectedClanDisplayName");
        return new InvitationRejectResult(rejectedClanDisplayName);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "InvitationRejectResult(rejectedClanDisplayName=" + this.rejectedClanDisplayName;
    }
    
    @Override
    public int hashCode() {
        return this.rejectedClanDisplayName.hashCode();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof InvitationRejectResult && Intrinsics.areEqual((Object)this.rejectedClanDisplayName, (Object)((InvitationRejectResult)other).rejectedClanDisplayName));
    }
}
