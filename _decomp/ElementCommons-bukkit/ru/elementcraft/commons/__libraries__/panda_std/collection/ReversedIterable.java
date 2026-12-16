// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.collection;

import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import java.util.List;

public final class ReversedIterable<T> implements Iterable<T>
{
    private final List<T> list;
    
    public ReversedIterable(final List<T> list) {
        this.list = list;
    }
    
    @NotNull
    @Override
    public Iterator<T> iterator() {
        return new ReversedIterator();
    }
    
    final class ReversedIterator implements Iterator<T>
    {
        private int index;
        
        ReversedIterator() {
            this.index = ReversedIterable.this.list.size();
        }
        
        @Override
        public boolean hasNext() {
            return this.index > 0;
        }
        
        @Override
        public T next() {
            final List access$000 = ReversedIterable.this.list;
            final int index = this.index - 1;
            this.index = index;
            return (T)access$000.get(index);
        }
    }
}
