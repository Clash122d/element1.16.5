// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.stars.withdrawal;

public class RevenueWithdrawalStatePending extends RevenueWithdrawalState
{
    public static final String TYPE = "pending";
    
    public RevenueWithdrawalStatePending() {
        super("pending");
    }
    
    @Override
    public String toString() {
        return "RevenueWithdrawalStatePending{type='" + this.type() + '\'' + '}';
    }
}
