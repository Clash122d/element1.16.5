// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.stars;

import java.util.Arrays;
import java.io.Serializable;

public class StarTransactions implements Serializable
{
    private static final long serialVersionUID = 0L;
    private StarTransaction[] transactions;
    
    public StarTransaction[] transactions() {
        return this.transactions;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StarTransactions that = (StarTransactions)o;
        return Arrays.equals(this.transactions, that.transactions);
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.transactions);
    }
    
    @Override
    public String toString() {
        return "StarTransactions{transactions='" + Arrays.toString(this.transactions) + "'" + '}';
    }
}
