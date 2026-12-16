// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.result;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000 
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0007
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J	\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010	\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010
                                                   \u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\r\u001a\u00020\u0003H\u00d6\u0001J	\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010""" }, d2 = { "Lru/elementcraft/clans/model/result/ClanLeaveResult;", "", "clanId", "", "<init>", "(I)V", "getClanId", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "element-clans" })
public final class ClanLeaveResult
{
    private final int clanId;
    
    public ClanLeaveResult(final int clanId) {
        this.clanId = clanId;
    }
    
    public final int getClanId() {
        return this.clanId;
    }
    
    public final int component1() {
        return this.clanId;
    }
    
    @NotNull
    public final ClanLeaveResult copy(final int clanId) {
        return new ClanLeaveResult(clanId);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ClanLeaveResult(clanId=" + this.clanId;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(this.clanId);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof ClanLeaveResult && this.clanId == ((ClanLeaveResult)other).clanId);
    }
}
