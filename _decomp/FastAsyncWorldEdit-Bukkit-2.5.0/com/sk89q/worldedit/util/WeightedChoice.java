// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util;

import java.util.Optional;
import com.google.common.base.Preconditions;
import java.util.function.Function;

public class WeightedChoice<T>
{
    private final Function<T, ? extends Number> function;
    private final double target;
    private double best;
    private T current;
    
    public WeightedChoice(final Function<T, ? extends Number> function, final double target) {
        Preconditions.checkNotNull((Object)function);
        this.function = function;
        this.target = target;
    }
    
    public void consider(final T object) {
        Preconditions.checkNotNull((Object)object);
        final Number value = (Number)Preconditions.checkNotNull((Object)this.function.apply(object));
        final double distance = Math.abs(this.target - value.doubleValue());
        if (this.current == null || distance <= this.best) {
            this.best = distance;
            this.current = object;
        }
    }
    
    public Optional<Choice<T>> getChoice() {
        if (this.current != null) {
            return Optional.of(new Choice<T>(this.current, this.best));
        }
        return Optional.empty();
    }
    
    public static class Choice<T>
    {
        private final T object;
        private final double value;
        
        private Choice(final T object, final double value) {
            this.object = object;
            this.value = value;
        }
        
        public T getValue() {
            return this.object;
        }
        
        public double getScore() {
            return this.value;
        }
    }
}
