// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.collect;

import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.DoNotMock;

@DoNotMock("Use Maps.difference")
@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface MapDifference<K, V>
{
    boolean areEqual();
    
    Map<K, V> entriesOnlyOnLeft();
    
    Map<K, V> entriesOnlyOnRight();
    
    Map<K, V> entriesInCommon();
    
    Map<K, ValueDifference<V>> entriesDiffering();
    
    boolean equals(@CheckForNull final Object object);
    
    int hashCode();
    
    @DoNotMock("Use Maps.difference")
    public interface ValueDifference<V>
    {
        @ParametricNullness
        V leftValue();
        
        @ParametricNullness
        V rightValue();
        
        boolean equals(@CheckForNull final Object other);
        
        int hashCode();
    }
}
