// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.context;

import java.util.Objects;
import java.util.Optional;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public interface ContextSet extends Iterable<Context>
{
    boolean isImmutable();
    
    ImmutableContextSet immutableCopy();
    
    MutableContextSet mutableCopy();
    
    Set<Context> toSet();
    
    Map<String, Set<String>> toMap();
    
    @Deprecated
    Map<String, String> toFlattenedMap();
    
    Iterator<Context> iterator();
    
    boolean containsKey(final String p0);
    
    Set<String> getValues(final String p0);
    
    default Optional<String> getAnyValue(final String key) {
        return this.getValues(key).stream().findAny();
    }
    
    boolean contains(final String p0, final String p1);
    
    default boolean contains(final Context entry) {
        Objects.requireNonNull(entry, "entry");
        return this.contains(entry.getKey(), entry.getValue());
    }
    
    default boolean containsAny(final String key, final Iterable<String> values) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(values, "values");
        for (final String value : values) {
            if (this.contains(key, value)) {
                return true;
            }
        }
        return false;
    }
    
    default boolean isSatisfiedBy(final ContextSet other) {
        return this.isSatisfiedBy(other, ContextSatisfyMode.AT_LEAST_ONE_VALUE_PER_KEY);
    }
    
    boolean isSatisfiedBy(final ContextSet p0, final ContextSatisfyMode p1);
    
    boolean isEmpty();
    
    int size();
}
