// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.stars.withdrawal;

public class RevenueWithdrawalStateFailed extends RevenueWithdrawalState
{
    public static final String TYPE = "failed";
    
    public RevenueWithdrawalStateFailed() {
        super("failed");
    }
    
    @Override
    public String toString() {
        return "RevenueWithdrawalStateFailed{type='" + this.type() + '\'' + '}';
    }
}
