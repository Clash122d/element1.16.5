// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.stars.partner;

import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.paidmedia.PaidMedia;
import ru.elementcraft.commons.__libraries__.telegrambot.model.User;

public class TransactionPartnerUser extends TransactionPartner
{
    public static final String TYPE = "user";
    private User user;
    private String invoice_payload;
    private PaidMedia[] paid_media;
    private String paid_media_payload;
    
    public TransactionPartnerUser() {
        super("user");
    }
    
    public User user() {
        return this.user;
    }
    
    public String invoicePayload() {
        return this.invoice_payload;
    }
    
    public PaidMedia[] paidMedia() {
        return this.paid_media;
    }
    
    public String paidMediaPayload() {
        return this.paid_media_payload;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final TransactionPartnerUser that = (TransactionPartnerUser)o;
        return Objects.equals(this.user, that.user) && Objects.equals(this.invoice_payload, that.invoice_payload) && Objects.deepEquals(this.paid_media, that.paid_media) && Objects.equals(this.paid_media_payload, that.paid_media_payload);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.user, this.invoice_payload, Arrays.hashCode(this.paid_media));
    }
    
    @Override
    public String toString() {
        return "TransactionPartnerUser{user=" + this.user + ", invoice_payload='" + this.invoice_payload + '\'' + ", paid_media=" + Arrays.toString(this.paid_media) + ", paid_media_payload='" + this.paid_media_payload + '\'' + '}';
    }
}
