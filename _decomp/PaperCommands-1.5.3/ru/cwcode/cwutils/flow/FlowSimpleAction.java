// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.flow;

import java.util.function.Consumer;

public class FlowSimpleAction<T> implements FlowAction<T>
{
    Consumer<T> action;
    
    public FlowSimpleAction(final Consumer<T> action) {
        this.action = action;
    }
    
    @Override
    public void run(final T object) {
        this.action.accept(object);
    }
}
