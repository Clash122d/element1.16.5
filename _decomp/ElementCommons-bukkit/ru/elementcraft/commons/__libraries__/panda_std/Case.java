// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std;

import java.util.function.Function;
import java.util.function.Predicate;

public class Case<T, R>
{
    private final Predicate<T> condition;
    private final Function<T, R> value;
    
    private Case(final Predicate<T> condition, final Function<T, R> value) {
        this.condition = condition;
        this.value = value;
    }
    
    public Predicate<T> getCondition() {
        return this.condition;
    }
    
    public Function<T, R> getValue() {
        return this.value;
    }
    
    public static <T, R> Case<T, R> of(final Predicate<T> predicate, final Function<T, R> function) {
        return new Case<T, R>(predicate, function);
    }
}
