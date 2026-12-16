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
                                                   \u0002\b\f
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J	\u0010
                                                   \u001a\u00020\u0003H\u00c6\u0003J	\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J	\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010\b¨\u0006\u0013""" }, d2 = { "Lru/elementcraft/clans/model/result/KillSaveResult;", "", "killerHasClan", "", "victimHasClan", "<init>", "(ZZ)V", "getKillerHasClan", "()Z", "getVictimHasClan", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "element-clans" })
public final class KillSaveResult
{
    private final boolean killerHasClan;
    private final boolean victimHasClan;
    
    public KillSaveResult(final boolean killerHasClan, final boolean victimHasClan) {
        this.killerHasClan = killerHasClan;
        this.victimHasClan = victimHasClan;
    }
    
    public final boolean getKillerHasClan() {
        return this.killerHasClan;
    }
    
    public final boolean getVictimHasClan() {
        return this.victimHasClan;
    }
    
    public final boolean component1() {
        return this.killerHasClan;
    }
    
    public final boolean component2() {
        return this.victimHasClan;
    }
    
    @NotNull
    public final KillSaveResult copy(final boolean killerHasClan, final boolean victimHasClan) {
        return new KillSaveResult(killerHasClan, victimHasClan);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "KillSaveResult(killerHasClan=" + this.killerHasClan + ", victimHasClan=" + this.victimHasClan;
    }
    
    @Override
    public int hashCode() {
        int result = Boolean.hashCode(this.killerHasClan);
        result = result * 31 + Boolean.hashCode(this.victimHasClan);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KillSaveResult)) {
            return false;
        }
        final KillSaveResult killSaveResult = (KillSaveResult)other;
        return this.killerHasClan == killSaveResult.killerHasClan && this.victimHasClan == killSaveResult.victimHasClan;
    }
}
