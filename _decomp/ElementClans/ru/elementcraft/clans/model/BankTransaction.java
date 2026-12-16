// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import java.time.Instant;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000>
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u000e
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\u0006\u0010
                                                   \u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ	\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0015\u001a\u00020\u0007H\u00c6\u0003J	\u0010\u0016\u001a\u00020	H\u00c6\u0003J	\u0010\u0017\u001a\u00020\u000bH\u00c6\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020	2\b\b\u0002\u0010
                                                   \u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u00d6\u0003J	\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J	\u0010\u001f\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0002\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0004\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0010R\u0011\u0010\b\u001a\u00020	¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010\u0011R\u0011\u0010
                                                   \u001a\u00020\u000b¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u0012¨\u0006 """ }, d2 = { "Lru/elementcraft/clans/model/BankTransaction;", "Ljava/lang/Record;", "role", "Lru/elementcraft/clans/model/MemberRole;", "issuerNickname", "", "issuerUUID", "Ljava/util/UUID;", "amountDelta", "", "date", "Ljava/time/Instant;", "<init>", "(Lru/elementcraft/clans/model/MemberRole;Ljava/lang/String;Ljava/util/UUID;JLjava/time/Instant;)V", "()Lru/elementcraft/clans/model/MemberRole;", "()Ljava/lang/String;", "()Ljava/util/UUID;", "()J", "()Ljava/time/Instant;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "element-clans" })
record BankTransaction(@NotNull MemberRole role, @NotNull String issuerNickname, @NotNull UUID issuerUUID, long amountDelta, @NotNull Instant date) {
    public BankTransaction {
        Intrinsics.checkNotNullParameter((Object)role, "role");
        Intrinsics.checkNotNullParameter((Object)issuerNickname, "issuerNickname");
        Intrinsics.checkNotNullParameter((Object)issuerUUID, "issuerUUID");
        Intrinsics.checkNotNullParameter((Object)date, "date");
    }
    
    @NotNull
    public final MemberRole role() {
        return this.role;
    }
    
    @NotNull
    public final String issuerNickname() {
        return this.issuerNickname;
    }
    
    @NotNull
    public final UUID issuerUUID() {
        return this.issuerUUID;
    }
    
    public final long amountDelta() {
        return this.amountDelta;
    }
    
    @NotNull
    public final Instant date() {
        return this.date;
    }
    
    @NotNull
    public final MemberRole component1() {
        return this.role;
    }
    
    @NotNull
    public final String component2() {
        return this.issuerNickname;
    }
    
    @NotNull
    public final UUID component3() {
        return this.issuerUUID;
    }
    
    public final long component4() {
        return this.amountDelta;
    }
    
    @NotNull
    public final Instant component5() {
        return this.date;
    }
    
    @NotNull
    public final BankTransaction copy(@NotNull final MemberRole role, @NotNull final String issuerNickname, @NotNull final UUID issuerUUID, final long amountDelta, @NotNull final Instant date) {
        Intrinsics.checkNotNullParameter((Object)role, "role");
        Intrinsics.checkNotNullParameter((Object)issuerNickname, "issuerNickname");
        Intrinsics.checkNotNullParameter((Object)issuerUUID, "issuerUUID");
        Intrinsics.checkNotNullParameter((Object)date, "date");
        return new BankTransaction(role, issuerNickname, issuerUUID, amountDelta, date);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "BankTransaction(role=" + this.role + ", issuerNickname=" + this.issuerNickname + ", issuerUUID=" + this.issuerUUID + ", amountDelta=" + this.amountDelta + ", date=" + this.date;
    }
    
    @Override
    public int hashCode() {
        int result = this.role.hashCode();
        result = result * 31 + this.issuerNickname.hashCode();
        result = result * 31 + this.issuerUUID.hashCode();
        result = result * 31 + Long.hashCode(this.amountDelta);
        result = result * 31 + this.date.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankTransaction)) {
            return false;
        }
        final BankTransaction bankTransaction = (BankTransaction)other;
        return this.role == bankTransaction.role && Intrinsics.areEqual((Object)this.issuerNickname, (Object)bankTransaction.issuerNickname) && Intrinsics.areEqual((Object)this.issuerUUID, (Object)bankTransaction.issuerUUID) && this.amountDelta == bankTransaction.amountDelta && Intrinsics.areEqual((Object)this.date, (Object)bankTransaction.date);
    }
}
