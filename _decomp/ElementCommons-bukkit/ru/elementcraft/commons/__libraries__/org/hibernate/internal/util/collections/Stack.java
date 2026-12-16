// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Consumer;

public interface Stack<T>
{
    void push(final T p0);
    
    T pop();
    
    T getCurrent();
    
    T peek(final int p0);
    
    T getRoot();
    
    int depth();
    
    boolean isEmpty();
    
    void clear();
    
    void visitRootFirst(final Consumer<T> p0);
    
     <X> X findCurrentFirst(final Function<T, X> p0);
    
    @Incubating
     <X, Y> X findCurrentFirstWithParameter(final Y p0, final BiFunction<T, Y, X> p1);
}
