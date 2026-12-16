// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.stars.partner;

import java.util.Objects;

public class TransactionPartnerTelegramApi extends TransactionPartner
{
    public static final String TYPE = "telegram_api";
    private Integer request_count;
    
    public TransactionPartnerTelegramApi() {
        super("telegram_api");
    }
    
    public Integer requestCount() {
        return this.request_count;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TransactionPartnerTelegramApi)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final TransactionPartnerTelegramApi that = (TransactionPartnerTelegramApi)o;
        return Objects.equals(this.request_count, that.request_count);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.request_count);
    }
    
    @Override
    public String toString() {
        return "TransactionPartnerTelegramApi{request_count=" + this.request_count + '}';
    }
}
