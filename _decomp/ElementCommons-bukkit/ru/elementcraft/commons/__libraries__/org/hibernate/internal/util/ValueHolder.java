// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

public class ValueHolder<T>
{
    private final DeferredInitializer<T> valueInitializer;
    private T value;
    private static final DeferredInitializer NO_DEFERRED_INITIALIZER;
    
    public ValueHolder(final DeferredInitializer<T> valueInitializer) {
        this.valueInitializer = valueInitializer;
    }
    
    public ValueHolder(final T value) {
        this(ValueHolder.NO_DEFERRED_INITIALIZER);
        this.value = value;
    }
    
    public T getValue() {
        if (this.value == null) {
            this.value = this.valueInitializer.initialize();
        }
        return this.value;
    }
    
    static {
        NO_DEFERRED_INITIALIZER = new DeferredInitializer() {
            @Override
            public Void initialize() {
                return null;
            }
        };
    }
    
    public interface DeferredInitializer<T>
    {
        T initialize();
    }
}
