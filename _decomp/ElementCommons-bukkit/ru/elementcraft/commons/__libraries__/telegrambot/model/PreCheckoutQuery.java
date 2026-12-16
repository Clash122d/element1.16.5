// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class PreCheckoutQuery implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String id;
    private User from;
    private String currency;
    private Integer total_amount;
    private String invoice_payload;
    private String shipping_option_id;
    private OrderInfo order_info;
    
    public String id() {
        return this.id;
    }
    
    public User from() {
        return this.from;
    }
    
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
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PreCheckoutQuery that = (PreCheckoutQuery)o;
        Label_0062: {
            if (this.id != null) {
                if (this.id.equals(that.id)) {
                    break Label_0062;
                }
            }
            else if (that.id == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.from != null) {
                if (this.from.equals(that.from)) {
                    break Label_0095;
                }
            }
            else if (that.from == null) {
                break Label_0095;
            }
            return false;
        }
        Label_0128: {
            if (this.currency != null) {
                if (this.currency.equals(that.currency)) {
                    break Label_0128;
                }
            }
            else if (that.currency == null) {
                break Label_0128;
            }
            return false;
        }
        Label_0161: {
            if (this.total_amount != null) {
                if (this.total_amount.equals(that.total_amount)) {
                    break Label_0161;
                }
            }
            else if (that.total_amount == null) {
                break Label_0161;
            }
            return false;
        }
        Label_0194: {
            if (this.invoice_payload != null) {
                if (this.invoice_payload.equals(that.invoice_payload)) {
                    break Label_0194;
                }
            }
            else if (that.invoice_payload == null) {
                break Label_0194;
            }
            return false;
        }
        if (this.shipping_option_id != null) {
            if (this.shipping_option_id.equals(that.shipping_option_id)) {
                return (this.order_info != null) ? this.order_info.equals(that.order_info) : (that.order_info == null);
            }
        }
        else if (that.shipping_option_id == null) {
            return (this.order_info != null) ? this.order_info.equals(that.order_info) : (that.order_info == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return (this.id != null) ? this.id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "PreCheckoutQuery{id='" + this.id + '\'' + ", from=" + this.from + ", currency='" + this.currency + '\'' + ", total_amount=" + this.total_amount + ", invoice_payload='" + this.invoice_payload + '\'' + ", shipping_option_id='" + this.shipping_option_id + '\'' + ", order_info=" + this.order_info + '}';
    }
}
