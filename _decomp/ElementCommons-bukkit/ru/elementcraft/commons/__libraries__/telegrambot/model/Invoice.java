// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class Invoice implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String title;
    private String description;
    private String start_parameter;
    private String currency;
    private Integer total_amount;
    
    public String title() {
        return this.title;
    }
    
    public String description() {
        return this.description;
    }
    
    public String startParameter() {
        return this.start_parameter;
    }
    
    public String currency() {
        return this.currency;
    }
    
    public Integer totalAmount() {
        return this.total_amount;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Invoice invoice = (Invoice)o;
        Label_0062: {
            if (this.title != null) {
                if (this.title.equals(invoice.title)) {
                    break Label_0062;
                }
            }
            else if (invoice.title == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.description != null) {
                if (this.description.equals(invoice.description)) {
                    break Label_0095;
                }
            }
            else if (invoice.description == null) {
                break Label_0095;
            }
            return false;
        }
        Label_0128: {
            if (this.start_parameter != null) {
                if (this.start_parameter.equals(invoice.start_parameter)) {
                    break Label_0128;
                }
            }
            else if (invoice.start_parameter == null) {
                break Label_0128;
            }
            return false;
        }
        if (this.currency != null) {
            if (this.currency.equals(invoice.currency)) {
                return (this.total_amount != null) ? this.total_amount.equals(invoice.total_amount) : (invoice.total_amount == null);
            }
        }
        else if (invoice.currency == null) {
            return (this.total_amount != null) ? this.total_amount.equals(invoice.total_amount) : (invoice.total_amount == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.title != null) ? this.title.hashCode() : 0;
        result = 31 * result + ((this.description != null) ? this.description.hashCode() : 0);
        result = 31 * result + ((this.start_parameter != null) ? this.start_parameter.hashCode() : 0);
        result = 31 * result + ((this.currency != null) ? this.currency.hashCode() : 0);
        result = 31 * result + ((this.total_amount != null) ? this.total_amount.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "Invoice{title='" + this.title + '\'' + ", description='" + this.description + '\'' + ", start_parameter='" + this.start_parameter + '\'' + ", currency='" + this.currency + '\'' + ", total_amount=" + this.total_amount + '}';
    }
}
