// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.giveaway;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0006\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\f\u001a\u00020\rH\u00d6\u0001R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005¨\u0006\u000e" }, d2 = { "Lru/elementcraft/commons/__libraries__/telegrambot/model/giveaway/GiveawayCreated;", "", "prizeStarCount", "", "(I)V", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "library" })
public final class GiveawayCreated
{
    private final int prizeStarCount;
    
    public GiveawayCreated(final int prizeStarCount) {
        this.prizeStarCount = prizeStarCount;
    }
    
    @JvmName(name = "prizeStarCount")
    public final int prizeStarCount() {
        return this.prizeStarCount;
    }
    
    public final int component1() {
        return this.prizeStarCount;
    }
    
    @NotNull
    public final GiveawayCreated copy(final int prizeStarCount) {
        return new GiveawayCreated(prizeStarCount);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "GiveawayCreated(prizeStarCount=" + this.prizeStarCount + ')';
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(this.prizeStarCount);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof GiveawayCreated && this.prizeStarCount == ((GiveawayCreated)other).prizeStarCount);
    }
}
