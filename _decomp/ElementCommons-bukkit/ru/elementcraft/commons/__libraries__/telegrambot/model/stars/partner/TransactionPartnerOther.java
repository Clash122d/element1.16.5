// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.stars.partner;

import java.util.Objects;

public class TransactionPartnerOther extends TransactionPartner
{
    public static final String TYPE = "other";
    
    public TransactionPartnerOther() {
        super("other");
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TransactionPartnerOther that = (TransactionPartnerOther)o;
        return Objects.equals(this.type(), that.type());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type());
    }
    
    @Override
    public String toString() {
        return "TransactionPartnerOther{}";
    }
}
