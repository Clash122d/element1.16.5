// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

public class MutableInteger
{
    private int value;
    
    public MutableInteger() {
        this(0);
    }
    
    public MutableInteger(final int value) {
        this.value = value;
    }
    
    public MutableInteger deepCopy() {
        return new MutableInteger(this.value);
    }
    
    public int getAndIncrement() {
        return this.value++;
    }
    
    public int getAndIncrementBy(final int i) {
        final int local = this.value;
        this.value += i;
        return local;
    }
    
    public int incrementAndGet() {
        return ++this.value;
    }
    
    public int get() {
        return this.value;
    }
    
    public void set(final int value) {
        this.value = value;
    }
    
    public void increase() {
        ++this.value;
    }
    
    public void increment() {
        ++this.value;
    }
    
    public void incrementBy(final int i) {
        this.value += i;
    }
    
    public void increase(final int i) {
        this.value += i;
    }
    
    public void plus(final int i) {
        this.value += i;
    }
    
    public void minus(final int i) {
        this.value -= i;
    }
}
