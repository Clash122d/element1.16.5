// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util;

public class Countable<T> implements Comparable<Countable<T>>
{
    private T id;
    private int amount;
    
    public Countable(final T id, final int amount) {
        this.id = id;
        this.amount = amount;
    }
    
    public T getID() {
        return this.id;
    }
    
    public void setID(final T id) {
        this.id = id;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public void setAmount(final int amount) {
        this.amount = amount;
    }
    
    public void decrement() {
        --this.amount;
    }
    
    public void increment() {
        ++this.amount;
    }
    
    @Override
    public int compareTo(final Countable<T> other) {
        return Integer.compare(this.amount, other.amount);
    }
}
