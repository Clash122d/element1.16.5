// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class RefundedPayment implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String currency;
    private Integer total_amount;
    private String invoice_payload;
    private String telegram_payment_charge_id;
    private String provider_payment_charge_id;
    
    public String currency() {
        return this.currency;
    }
    
    public Integer totalAmount() {
        return this.total_amount;
    }
    
    public String invoicePayload() {
        return this.invoice_payload;
    }
    
    public String telegramPaymentChargeId() {
        return this.telegram_payment_charge_id;
    }
    
    public String providerPaymentChargeId() {
        return this.provider_payment_charge_id;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RefundedPayment that = (RefundedPayment)o;
        return Objects.equals(this.currency, that.currency) && Objects.equals(this.total_amount, that.total_amount) && Objects.equals(this.invoice_payload, that.invoice_payload) && Objects.equals(this.telegram_payment_charge_id, that.telegram_payment_charge_id) && Objects.equals(this.provider_payment_charge_id, that.provider_payment_charge_id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.currency, this.total_amount, this.invoice_payload, this.telegram_payment_charge_id, this.provider_payment_charge_id);
    }
    
    @Override
    public String toString() {
        return "RefundedPayment{currency='" + this.currency + "',total_amount='" + this.total_amount + "',invoice_payload='" + this.invoice_payload + "',telegram_payment_charge_id='" + this.telegram_payment_charge_id + "',provider_payment_charge_id='" + this.provider_payment_charge_id + "'" + '}';
    }
}
