// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class ShippingQuery implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String id;
    private User from;
    private String invoice_payload;
    private ShippingAddress shipping_address;
    
    public String id() {
        return this.id;
    }
    
    public User from() {
        return this.from;
    }
    
    public String invoicePayload() {
        return this.invoice_payload;
    }
    
    public ShippingAddress shippingAddress() {
        return this.shipping_address;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ShippingQuery that = (ShippingQuery)o;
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
        if (this.invoice_payload != null) {
            if (this.invoice_payload.equals(that.invoice_payload)) {
                return (this.shipping_address != null) ? this.shipping_address.equals(that.shipping_address) : (that.shipping_address == null);
            }
        }
        else if (that.invoice_payload == null) {
            return (this.shipping_address != null) ? this.shipping_address.equals(that.shipping_address) : (that.shipping_address == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return (this.id != null) ? this.id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "ShippingQuery{id='" + this.id + '\'' + ", from=" + this.from + ", invoice_payload='" + this.invoice_payload + '\'' + ", shipping_address=" + this.shipping_address + '}';
    }
}
