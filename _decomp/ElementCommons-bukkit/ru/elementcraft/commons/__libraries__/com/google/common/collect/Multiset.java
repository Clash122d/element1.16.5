// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.collect;

import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.util.function.ObjIntConsumer;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CompatibleWith;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;
import java.util.Collection;

@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface Multiset<E> extends Collection<E>
{
    int size();
    
    int count(@CheckForNull @CompatibleWith("E") final Object element);
    
    @CanIgnoreReturnValue
    int add(@ParametricNullness final E element, final int occurrences);
    
    @CanIgnoreReturnValue
    boolean add(@ParametricNullness final E element);
    
    @CanIgnoreReturnValue
    int remove(@CheckForNull @CompatibleWith("E") final Object element, final int occurrences);
    
    @CanIgnoreReturnValue
    boolean remove(@CheckForNull final Object element);
    
    @CanIgnoreReturnValue
    int setCount(@ParametricNullness final E element, final int count);
    
    @CanIgnoreReturnValue
    boolean setCount(@ParametricNullness final E element, final int oldCount, final int newCount);
    
    Set<E> elementSet();
    
    Set<Entry<E>> entrySet();
    
    default void forEachEntry(final ObjIntConsumer<? super E> action) {
        Preconditions.checkNotNull(action);
        this.entrySet().forEach(entry -> action.accept(entry.getElement(), entry.getCount()));
    }
    
    boolean equals(@CheckForNull final Object object);
    
    int hashCode();
    
    String toString();
    
    Iterator<E> iterator();
    
    boolean contains(@CheckForNull final Object element);
    
    boolean containsAll(final Collection<?> elements);
    
    @CanIgnoreReturnValue
    boolean removeAll(final Collection<?> c);
    
    @CanIgnoreReturnValue
    boolean retainAll(final Collection<?> c);
    
    default void forEach(final Consumer<? super E> action) {
        Preconditions.checkNotNull(action);
        this.entrySet().forEach(entry -> {
            final E elem = entry.getElement();
            for (int count = entry.getCount(), i = 0; i < count; ++i) {
                action.accept(elem);
            }
        });
    }
    
    default Spliterator<E> spliterator() {
        return Multisets.spliteratorImpl(this);
    }
    
    public interface Entry<E>
    {
        @ParametricNullness
        E getElement();
        
        int getCount();
        
        boolean equals(@CheckForNull final Object o);
        
        int hashCode();
        
        String toString();
    }
}
