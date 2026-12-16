// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.paidmedia;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.telegrambot.model.User;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u00020\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\t¨\u0006\u0013" }, d2 = { "Lru/elementcraft/commons/__libraries__/telegrambot/model/paidmedia/PaidMediaPurchased;", "", "from", "Lru/elementcraft/commons/__libraries__/telegrambot/model/User;", "paidMediaPayload", "", "(Lcom/pengrad/telegrambot/model/User;Ljava/lang/String;)V", "user", "()Lcom/pengrad/telegrambot/model/User;", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "library" })
public final class PaidMediaPurchased
{
    @NotNull
    private final User from;
    @NotNull
    private final String paidMediaPayload;
    
    public PaidMediaPurchased(@NotNull final User from, @NotNull final String paidMediaPayload) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(paidMediaPayload, "paidMediaPayload");
        this.from = from;
        this.paidMediaPayload = paidMediaPayload;
    }
    
    @JvmName(name = "user")
    @NotNull
    public final User user() {
        return this.from;
    }
    
    @JvmName(name = "paidMediaPayload")
    @NotNull
    public final String paidMediaPayload() {
        return this.paidMediaPayload;
    }
    
    @NotNull
    public final User component1() {
        return this.from;
    }
    
    @NotNull
    public final String component2() {
        return this.paidMediaPayload;
    }
    
    @NotNull
    public final PaidMediaPurchased copy(@NotNull final User from, @NotNull final String paidMediaPayload) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(paidMediaPayload, "paidMediaPayload");
        return new PaidMediaPurchased(from, paidMediaPayload);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "PaidMediaPurchased(from=" + this.from + ", paidMediaPayload=" + this.paidMediaPayload + ')';
    }
    
    @Override
    public int hashCode() {
        int result = this.from.hashCode();
        result = result * 31 + this.paidMediaPayload.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaidMediaPurchased)) {
            return false;
        }
        final PaidMediaPurchased paidMediaPurchased = (PaidMediaPurchased)other;
        return Intrinsics.areEqual(this.from, paidMediaPurchased.from) && Intrinsics.areEqual(this.paidMediaPayload, paidMediaPurchased.paidMediaPayload);
    }
}
