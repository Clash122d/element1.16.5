// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.flow;

import java.util.function.Predicate;
import java.util.function.Consumer;

public class FlowIfAction<T> implements FlowAction<T>
{
    Consumer<T> action;
    Predicate<T> predicate;
    
    public FlowIfAction(final Consumer<T> action, final Predicate<T> predicate) {
        this.action = action;
        this.predicate = predicate;
    }
    
    @Override
    public void run(final T object) {
        if (this.predicate != null && this.predicate.test(object)) {
            this.action.accept(object);
        }
    }
}
