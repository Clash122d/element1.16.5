// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.stars.partner;

import java.util.Objects;

public class TransactionPartnerTelegramAds extends TransactionPartner
{
    public static final String TYPE = "telegram_ads";
    
    public TransactionPartnerTelegramAds() {
        super("telegram_ads");
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TransactionPartnerTelegramAds that = (TransactionPartnerTelegramAds)o;
        return Objects.equals(this.type(), that.type());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type());
    }
    
    @Override
    public String toString() {
        return "TransactionPartnerTelegramAds{}";
    }
}
