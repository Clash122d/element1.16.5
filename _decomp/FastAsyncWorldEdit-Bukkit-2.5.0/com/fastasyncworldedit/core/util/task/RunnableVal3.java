// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.task;

public abstract class RunnableVal3<T, U, V> implements Runnable
{
    public T value1;
    public U value2;
    public V value3;
    
    public RunnableVal3() {
    }
    
    public RunnableVal3(final T value1, final U value2, final V value3) {
        this.value1 = value1;
        this.value2 = value2;
        this.value3 = value3;
    }
    
    @Override
    public void run() {
        this.run(this.value1, this.value2, this.value3);
    }
    
    public abstract void run(final T value1, final U value2, final V value3);
}
