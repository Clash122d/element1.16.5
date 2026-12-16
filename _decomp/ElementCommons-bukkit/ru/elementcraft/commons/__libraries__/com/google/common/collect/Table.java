// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.collect;

import java.util.Collection;
import java.util.Set;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CompatibleWith;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.DoNotMock;

@DoNotMock("Use ImmutableTable, HashBasedTable, or another implementation")
@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface Table<R, C, V>
{
    boolean contains(@CheckForNull @CompatibleWith("R") final Object rowKey, @CheckForNull @CompatibleWith("C") final Object columnKey);
    
    boolean containsRow(@CheckForNull @CompatibleWith("R") final Object rowKey);
    
    boolean containsColumn(@CheckForNull @CompatibleWith("C") final Object columnKey);
    
    boolean containsValue(@CheckForNull @CompatibleWith("V") final Object value);
    
    @CheckForNull
    V get(@CheckForNull @CompatibleWith("R") final Object rowKey, @CheckForNull @CompatibleWith("C") final Object columnKey);
    
    boolean isEmpty();
    
    int size();
    
    boolean equals(@CheckForNull final Object obj);
    
    int hashCode();
    
    void clear();
    
    @CheckForNull
    @CanIgnoreReturnValue
    V put(@ParametricNullness final R rowKey, @ParametricNullness final C columnKey, @ParametricNullness final V value);
    
    void putAll(final Table<? extends R, ? extends C, ? extends V> table);
    
    @CheckForNull
    @CanIgnoreReturnValue
    V remove(@CheckForNull @CompatibleWith("R") final Object rowKey, @CheckForNull @CompatibleWith("C") final Object columnKey);
    
    Map<C, V> row(@ParametricNullness final R rowKey);
    
    Map<R, V> column(@ParametricNullness final C columnKey);
    
    Set<Cell<R, C, V>> cellSet();
    
    Set<R> rowKeySet();
    
    Set<C> columnKeySet();
    
    Collection<V> values();
    
    Map<R, Map<C, V>> rowMap();
    
    Map<C, Map<R, V>> columnMap();
    
    public interface Cell<R, C, V>
    {
        @ParametricNullness
        R getRowKey();
        
        @ParametricNullness
        C getColumnKey();
        
        @ParametricNullness
        V getValue();
        
        boolean equals(@CheckForNull final Object obj);
        
        int hashCode();
    }
}
