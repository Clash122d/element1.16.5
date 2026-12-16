// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi;

import java.util.function.BiFunction;
import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventType;

public interface EventListenerGroup<T>
{
    EventType<T> getEventType();
    
    boolean isEmpty();
    
    int count();
    
    @Deprecated
    Iterable<T> listeners();
    
    void addDuplicationStrategy(final DuplicationStrategy p0);
    
    void appendListener(final T p0);
    
    void appendListeners(final T... p0);
    
    void prependListener(final T p0);
    
    void prependListeners(final T... p0);
    
    @Deprecated
    void clear();
    
    void clearListeners();
    
    @Incubating
     <U> void fireLazyEventOnEachListener(final Supplier<U> p0, final BiConsumer<T, U> p1);
    
    @Incubating
     <U> void fireEventOnEachListener(final U p0, final BiConsumer<T, U> p1);
    
    @Incubating
     <U, X> void fireEventOnEachListener(final U p0, final X p1, final EventActionWithParameter<T, U, X> p2);
    
    @Incubating
     <R, U, RL> CompletionStage<R> fireEventOnEachListener(final U p0, final Function<RL, Function<U, CompletionStage<R>>> p1);
    
    @Incubating
     <R, U, RL, X> CompletionStage<R> fireEventOnEachListener(final U p0, final X p1, final Function<RL, BiFunction<U, X, CompletionStage<R>>> p2);
    
    @Incubating
     <R, U, RL> CompletionStage<R> fireLazyEventOnEachListener(final Supplier<U> p0, final Function<RL, Function<U, CompletionStage<R>>> p1);
}
