// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.task;

import java.util.function.BiConsumer;

public abstract class RunnableVal2<T, U> implements Runnable, BiConsumer<T, U>
{
    public T value1;
    public U value2;
    
    public RunnableVal2() {
    }
    
    public RunnableVal2(final T value1, final U value2) {
        this.value1 = value1;
        this.value2 = value2;
    }
    
    @Override
    public void run() {
        this.run(this.value1, this.value2);
    }
    
    public abstract void run(final T value1, final U value2);
    
    public RunnableVal2<T, U> runAndGet(final T value1, final U value2) {
        this.run(value1, value2);
        return this;
    }
    
    @Override
    public void accept(final T t, final U u) {
        this.run(t, u);
    }
}
