// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class OrderInfo implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String name;
    private String phone_number;
    private String email;
    private ShippingAddress shipping_address;
    
    public String name() {
        return this.name;
    }
    
    public String phoneNumber() {
        return this.phone_number;
    }
    
    public String email() {
        return this.email;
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
        final OrderInfo orderInfo = (OrderInfo)o;
        Label_0062: {
            if (this.name != null) {
                if (this.name.equals(orderInfo.name)) {
                    break Label_0062;
                }
            }
            else if (orderInfo.name == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.phone_number != null) {
                if (this.phone_number.equals(orderInfo.phone_number)) {
                    break Label_0095;
                }
            }
            else if (orderInfo.phone_number == null) {
                break Label_0095;
            }
            return false;
        }
        if (this.email != null) {
            if (this.email.equals(orderInfo.email)) {
                return (this.shipping_address != null) ? this.shipping_address.equals(orderInfo.shipping_address) : (orderInfo.shipping_address == null);
            }
        }
        else if (orderInfo.email == null) {
            return (this.shipping_address != null) ? this.shipping_address.equals(orderInfo.shipping_address) : (orderInfo.shipping_address == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.name != null) ? this.name.hashCode() : 0;
        result = 31 * result + ((this.phone_number != null) ? this.phone_number.hashCode() : 0);
        result = 31 * result + ((this.email != null) ? this.email.hashCode() : 0);
        result = 31 * result + ((this.shipping_address != null) ? this.shipping_address.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "OrderInfo{name='" + this.name + '\'' + ", phone_number='" + this.phone_number + '\'' + ", email='" + this.email + '\'' + ", shipping_address=" + this.shipping_address + '}';
    }
}
