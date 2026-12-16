// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.result;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\r
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J	\u0010\f\u001a\u00020\u0003H\u00c6\u0003J	\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0011\u001a\u00020\u0005H\u00d6\u0001J	\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010	R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000b¨\u0006\u0014""" }, d2 = { "Lru/elementcraft/clans/model/result/ToggleFriendlyFireResult;", "", "newState", "", "clanId", "", "<init>", "(ZI)V", "getNewState", "()Z", "getClanId", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "element-clans" })
public final class ToggleFriendlyFireResult
{
    private final boolean newState;
    private final int clanId;
    
    public ToggleFriendlyFireResult(final boolean newState, final int clanId) {
        this.newState = newState;
        this.clanId = clanId;
    }
    
    public final boolean getNewState() {
        return this.newState;
    }
    
    public final int getClanId() {
        return this.clanId;
    }
    
    public final boolean component1() {
        return this.newState;
    }
    
    public final int component2() {
        return this.clanId;
    }
    
    @NotNull
    public final ToggleFriendlyFireResult copy(final boolean newState, final int clanId) {
        return new ToggleFriendlyFireResult(newState, clanId);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ToggleFriendlyFireResult(newState=" + this.newState + ", clanId=" + this.clanId;
    }
    
    @Override
    public int hashCode() {
        int result = Boolean.hashCode(this.newState);
        result = result * 31 + Integer.hashCode(this.clanId);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToggleFriendlyFireResult)) {
            return false;
        }
        final ToggleFriendlyFireResult toggleFriendlyFireResult = (ToggleFriendlyFireResult)other;
        return this.newState == toggleFriendlyFireResult.newState && this.clanId == toggleFriendlyFireResult.clanId;
    }
}
