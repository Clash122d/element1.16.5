// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class SuccessfulPayment implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String currency;
    private Integer total_amount;
    private String invoice_payload;
    private String shipping_option_id;
    private OrderInfo order_info;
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
    
    public String shippingOptionId() {
        return this.shipping_option_id;
    }
    
    public OrderInfo orderInfo() {
        return this.order_info;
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
        final SuccessfulPayment that = (SuccessfulPayment)o;
        Label_0062: {
            if (this.currency != null) {
                if (this.currency.equals(that.currency)) {
                    break Label_0062;
                }
            }
            else if (that.currency == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.total_amount != null) {
                if (this.total_amount.equals(that.total_amount)) {
                    break Label_0095;
                }
            }
            else if (that.total_amount == null) {
                break Label_0095;
            }
            return false;
        }
        Label_0128: {
            if (this.invoice_payload != null) {
                if (this.invoice_payload.equals(that.invoice_payload)) {
                    break Label_0128;
                }
            }
            else if (that.invoice_payload == null) {
                break Label_0128;
            }
            return false;
        }
        Label_0161: {
            if (this.shipping_option_id != null) {
                if (this.shipping_option_id.equals(that.shipping_option_id)) {
                    break Label_0161;
                }
            }
            else if (that.shipping_option_id == null) {
                break Label_0161;
            }
            return false;
        }
        Label_0194: {
            if (this.order_info != null) {
                if (this.order_info.equals(that.order_info)) {
                    break Label_0194;
                }
            }
            else if (that.order_info == null) {
                break Label_0194;
            }
            return false;
        }
        if (this.telegram_payment_charge_id != null) {
            if (this.telegram_payment_charge_id.equals(that.telegram_payment_charge_id)) {
                return (this.provider_payment_charge_id != null) ? this.provider_payment_charge_id.equals(that.provider_payment_charge_id) : (that.provider_payment_charge_id == null);
            }
        }
        else if (that.telegram_payment_charge_id == null) {
            return (this.provider_payment_charge_id != null) ? this.provider_payment_charge_id.equals(that.provider_payment_charge_id) : (that.provider_payment_charge_id == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.currency != null) ? this.currency.hashCode() : 0;
        result = 31 * result + ((this.total_amount != null) ? this.total_amount.hashCode() : 0);
        result = 31 * result + ((this.invoice_payload != null) ? this.invoice_payload.hashCode() : 0);
        result = 31 * result + ((this.shipping_option_id != null) ? this.shipping_option_id.hashCode() : 0);
        result = 31 * result + ((this.order_info != null) ? this.order_info.hashCode() : 0);
        result = 31 * result + ((this.telegram_payment_charge_id != null) ? this.telegram_payment_charge_id.hashCode() : 0);
        result = 31 * result + ((this.provider_payment_charge_id != null) ? this.provider_payment_charge_id.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "SuccessfulPayment{currency='" + this.currency + '\'' + ", total_amount=" + this.total_amount + ", invoice_payload='" + this.invoice_payload + '\'' + ", shipping_option_id='" + this.shipping_option_id + '\'' + ", order_info=" + this.order_info + ", telegram_payment_charge_id='" + this.telegram_payment_charge_id + '\'' + ", provider_payment_charge_id='" + this.provider_payment_charge_id + '\'' + '}';
    }
}
