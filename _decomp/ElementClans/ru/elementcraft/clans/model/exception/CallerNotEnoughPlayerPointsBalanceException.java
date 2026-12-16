// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.exception;

import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0016
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010	R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010	¨\u0006\u000b""" }, d2 = { "Lru/elementcraft/clans/model/exception/CallerNotEnoughPlayerPointsBalanceException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "requiredAmount", "", "currentBalance", "<init>", "(II)V", "getRequiredAmount", "()I", "getCurrentBalance", "element-clans" })
public final class CallerNotEnoughPlayerPointsBalanceException extends RuntimeException
{
    private final int requiredAmount;
    private final int currentBalance;
    
    public CallerNotEnoughPlayerPointsBalanceException(final int requiredAmount, final int currentBalance) {
        this.requiredAmount = requiredAmount;
        this.currentBalance = currentBalance;
    }
    
    public final int getRequiredAmount() {
        return this.requiredAmount;
    }
    
    public final int getCurrentBalance() {
        return this.currentBalance;
    }
}
