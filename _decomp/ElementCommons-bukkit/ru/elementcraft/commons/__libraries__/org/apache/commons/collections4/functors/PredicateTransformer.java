// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors;

import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.Predicate;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.Transformer;

public class PredicateTransformer<T> implements Transformer<T, Boolean>, Serializable
{
    private static final long serialVersionUID = 5278818408044349346L;
    private final Predicate<? super T> iPredicate;
    
    public static <T> Transformer<T, Boolean> predicateTransformer(final Predicate<? super T> predicate) {
        if (predicate == null) {
            throw new IllegalArgumentException("Predicate must not be null");
        }
        return new PredicateTransformer<T>(predicate);
    }
    
    public PredicateTransformer(final Predicate<? super T> predicate) {
        this.iPredicate = predicate;
    }
    
    @Override
    public Boolean transform(final T input) {
        return this.iPredicate.evaluate(input);
    }
    
    public Predicate<? super T> getPredicate() {
        return this.iPredicate;
    }
}
