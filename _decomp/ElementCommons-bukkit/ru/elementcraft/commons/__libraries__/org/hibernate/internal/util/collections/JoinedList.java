// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections;

import java.util.stream.Stream;
import java.util.Collection;
import java.util.Iterator;
import java.util.Arrays;
import java.util.function.Function;
import java.util.List;
import java.util.AbstractList;

public class JoinedList<E> extends AbstractList<E>
{
    private final List<List<E>> lists;
    private final int size;
    
    public JoinedList(final List<List<E>> lists) {
        this.lists = lists;
        this.size = lists.stream().map((Function<? super Object, ? extends Integer>)List::size).reduce(0, Integer::sum);
    }
    
    @SafeVarargs
    public JoinedList(final List<E>... lists) {
        this(Arrays.asList(lists));
    }
    
    @Override
    public E get(int index) {
        for (final List<E> list : this.lists) {
            if (list.size() > index) {
                return list.get(index);
            }
            index -= list.size();
        }
        return null;
    }
    
    @Override
    public int size() {
        return this.size;
    }
    
    @Override
    public Iterator<E> iterator() {
        return (Iterator<E>)this.lists.stream().flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).iterator();
    }
}
