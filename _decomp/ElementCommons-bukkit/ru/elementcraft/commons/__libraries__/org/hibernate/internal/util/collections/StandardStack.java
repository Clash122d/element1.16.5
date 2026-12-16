// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections;

import java.util.Arrays;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.NoSuchElementException;
import java.lang.reflect.Array;

public final class StandardStack<T> implements Stack<T>
{
    private T[] elements;
    private int top;
    private Class<T> type;
    
    public StandardStack(final Class<T> type) {
        this.top = 0;
        this.type = type;
    }
    
    public StandardStack(final Class<T> type, final T initial) {
        this(type);
        this.push(initial);
    }
    
    private void init() {
        this.elements = (T[])Array.newInstance(this.type, 8);
        this.type = null;
    }
    
    @Override
    public void push(final T e) {
        if (this.elements == null) {
            this.init();
        }
        if (this.top == this.elements.length) {
            this.grow();
        }
        this.elements[this.top++] = e;
    }
    
    @Override
    public T pop() {
        if (this.isEmpty()) {
            throw new NoSuchElementException();
        }
        final T[] elements = this.elements;
        final int top = this.top - 1;
        this.top = top;
        final T e = elements[top];
        this.elements[this.top] = null;
        return e;
    }
    
    @Override
    public T getCurrent() {
        if (this.isEmpty()) {
            return null;
        }
        return this.elements[this.top - 1];
    }
    
    @Override
    public T peek(final int offsetFromTop) {
        if (this.isEmpty()) {
            return null;
        }
        return this.elements[this.top - offsetFromTop - 1];
    }
    
    @Override
    public T getRoot() {
        if (this.isEmpty()) {
            return null;
        }
        return this.elements[0];
    }
    
    @Override
    public int depth() {
        return this.top;
    }
    
    @Override
    public boolean isEmpty() {
        return this.top == 0;
    }
    
    @Override
    public void clear() {
        for (int i = 0; i < this.top; ++i) {
            this.elements[i] = null;
        }
        this.top = 0;
    }
    
    @Override
    public void visitRootFirst(final Consumer<T> action) {
        for (int i = 0; i < this.top; ++i) {
            action.accept(this.elements[i]);
        }
    }
    
    @Override
    public <X> X findCurrentFirst(final Function<T, X> function) {
        for (int i = this.top - 1; i >= 0; --i) {
            final X result = function.apply(this.elements[i]);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    
    @Override
    public <X, Y> X findCurrentFirstWithParameter(final Y parameter, final BiFunction<T, Y, X> biFunction) {
        for (int i = this.top - 1; i >= 0; --i) {
            final X result = biFunction.apply(this.elements[i], parameter);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    
    private void grow() {
        final int oldCapacity = this.elements.length;
        final int jump = (oldCapacity < 64) ? (oldCapacity + 2) : (oldCapacity >> 1);
        this.elements = Arrays.copyOf(this.elements, oldCapacity + jump);
    }
}
