// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

public class MutableLong
{
    private long value;
    
    public MutableLong() {
    }
    
    public MutableLong(final long value) {
        this.value = value;
    }
    
    public MutableLong deepCopy() {
        return new MutableLong(this.value);
    }
    
    public long getAndIncrement() {
        return this.value++;
    }
    
    public long incrementAndGet() {
        return ++this.value;
    }
    
    public long get() {
        return this.value;
    }
    
    public void set(final long value) {
        this.value = value;
    }
    
    public void increase() {
        ++this.value;
    }
}
