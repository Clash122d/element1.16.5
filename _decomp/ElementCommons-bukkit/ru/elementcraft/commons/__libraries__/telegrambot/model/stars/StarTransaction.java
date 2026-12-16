// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.stars;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.stars.partner.TransactionPartner;
import java.io.Serializable;

public class StarTransaction implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String id;
    private Integer amount;
    private Integer date;
    private TransactionPartner source;
    private TransactionPartner receiver;
    
    public String id() {
        return this.id;
    }
    
    public Integer amount() {
        return this.amount;
    }
    
    public Integer date() {
        return this.date;
    }
    
    public TransactionPartner source() {
        return this.source;
    }
    
    public TransactionPartner receiver() {
        return this.receiver;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StarTransaction that = (StarTransaction)o;
        return Objects.equals(this.id, that.id) && Objects.equals(this.amount, that.amount) && Objects.equals(this.date, that.date) && Objects.equals(this.source, that.source) && Objects.equals(this.receiver, that.receiver);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.amount, this.date, this.source, this.receiver);
    }
    
    @Override
    public String toString() {
        return "StarTransaction{id='" + this.id + "',amount='" + this.amount + "',date='" + this.date + "',source='" + this.source + "',receiver='" + this.receiver + "'" + '}';
    }
}
