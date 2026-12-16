// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.stars.partner;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.stars.withdrawal.RevenueWithdrawalState;

public class TransactionPartnerFragment extends TransactionPartner
{
    public static final String TYPE = "fragment";
    private RevenueWithdrawalState withdrawal_state;
    
    public TransactionPartnerFragment() {
        super("fragment");
    }
    
    public RevenueWithdrawalState withdrawalState() {
        return this.withdrawal_state;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TransactionPartnerFragment that = (TransactionPartnerFragment)o;
        return Objects.equals(this.type(), that.type()) && Objects.equals(this.withdrawal_state, that.withdrawal_state);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type(), this.withdrawal_state);
    }
    
    @Override
    public String toString() {
        return "TransactionPartnerFragment{withdrawal_state=" + this.withdrawal_state + '}';
    }
}
