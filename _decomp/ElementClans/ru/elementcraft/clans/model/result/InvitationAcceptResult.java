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
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J	\u0010\f\u001a\u00020\u0003H\u00c6\u0003J	\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001J	\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010	R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000b¨\u0006\u0015""" }, d2 = { "Lru/elementcraft/clans/model/result/InvitationAcceptResult;", "", "joinedClanId", "", "joinedClanDisplayName", "Lnet/kyori/adventure/text/Component;", "<init>", "(ILnet/kyori/adventure/text/Component;)V", "getJoinedClanId", "()I", "getJoinedClanDisplayName", "()Lnet/kyori/adventure/text/Component;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "element-clans" })
public final class InvitationAcceptResult
{
    private final int joinedClanId;
    @NotNull
    private final Component joinedClanDisplayName;
    
    public InvitationAcceptResult(final int joinedClanId, @NotNull final Component joinedClanDisplayName) {
        Intrinsics.checkNotNullParameter((Object)joinedClanDisplayName, "joinedClanDisplayName");
        this.joinedClanId = joinedClanId;
        this.joinedClanDisplayName = joinedClanDisplayName;
    }
    
    public final int getJoinedClanId() {
        return this.joinedClanId;
    }
    
    @NotNull
    public final Component getJoinedClanDisplayName() {
        return this.joinedClanDisplayName;
    }
    
    public final int component1() {
        return this.joinedClanId;
    }
    
    @NotNull
    public final Component component2() {
        return this.joinedClanDisplayName;
    }
    
    @NotNull
    public final InvitationAcceptResult copy(final int joinedClanId, @NotNull final Component joinedClanDisplayName) {
        Intrinsics.checkNotNullParameter((Object)joinedClanDisplayName, "joinedClanDisplayName");
        return new InvitationAcceptResult(joinedClanId, joinedClanDisplayName);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "InvitationAcceptResult(joinedClanId=" + this.joinedClanId + ", joinedClanDisplayName=" + this.joinedClanDisplayName;
    }
    
    @Override
    public int hashCode() {
        int result = Integer.hashCode(this.joinedClanId);
        result = result * 31 + this.joinedClanDisplayName.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvitationAcceptResult)) {
            return false;
        }
        final InvitationAcceptResult invitationAcceptResult = (InvitationAcceptResult)other;
        return this.joinedClanId == invitationAcceptResult.joinedClanId && Intrinsics.areEqual((Object)this.joinedClanDisplayName, (Object)invitationAcceptResult.joinedClanDisplayName);
    }
}
