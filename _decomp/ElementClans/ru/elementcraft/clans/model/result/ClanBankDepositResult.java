// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.result;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000(
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b
                                                   
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J	\u0010\f\u001a\u00020\u0003H\u00c6\u0003J	\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J	\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010	R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000b¨\u0006\u0015""" }, d2 = { "Lru/elementcraft/clans/model/result/ClanBankDepositResult;", "", "newBalance", "", "clanName", "", "<init>", "(JLjava/lang/String;)V", "getNewBalance", "()J", "getClanName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "element-clans" })
public final class ClanBankDepositResult
{
    private final long newBalance;
    @NotNull
    private final String clanName;
    
    public ClanBankDepositResult(final long newBalance, @NotNull final String clanName) {
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        this.newBalance = newBalance;
        this.clanName = clanName;
    }
    
    public final long getNewBalance() {
        return this.newBalance;
    }
    
    @NotNull
    public final String getClanName() {
        return this.clanName;
    }
    
    public final long component1() {
        return this.newBalance;
    }
    
    @NotNull
    public final String component2() {
        return this.clanName;
    }
    
    @NotNull
    public final ClanBankDepositResult copy(final long newBalance, @NotNull final String clanName) {
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        return new ClanBankDepositResult(newBalance, clanName);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ClanBankDepositResult(newBalance=" + this.newBalance + ", clanName=" + this.clanName;
    }
    
    @Override
    public int hashCode() {
        int result = Long.hashCode(this.newBalance);
        result = result * 31 + this.clanName.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClanBankDepositResult)) {
            return false;
        }
        final ClanBankDepositResult clanBankDepositResult = (ClanBankDepositResult)other;
        return this.newBalance == clanBankDepositResult.newBalance && Intrinsics.areEqual((Object)this.clanName, (Object)clanBankDepositResult.clanName);
    }
}
