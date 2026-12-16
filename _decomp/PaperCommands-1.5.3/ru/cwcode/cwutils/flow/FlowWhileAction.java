// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.flow;

import java.util.function.Predicate;
import java.util.function.Consumer;

public class FlowWhileAction<T> implements FlowAction<T>
{
    Consumer<T> action;
    Predicate<T> predicate;
    
    public FlowWhileAction(final Consumer<T> action, final Predicate<T> predicate) {
        this.action = action;
        this.predicate = predicate;
    }
    
    @Override
    public void run(final T object) {
        if (this.predicate != null) {
            while (this.predicate.test(object)) {
                try {
                    Thread.sleep(1L);
                }
                catch (final InterruptedException e) {
                    throw new RuntimeException(e);
                }
                this.action.accept(object);
            }
        }
    }
}
