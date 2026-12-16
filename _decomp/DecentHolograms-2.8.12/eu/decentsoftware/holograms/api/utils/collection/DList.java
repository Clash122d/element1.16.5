// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.collection;

import java.util.function.Function;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import eu.decentsoftware.holograms.api.utils.Common;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;

public class DList<T> extends ArrayList<T>
{
    public DList() {
    }
    
    public DList(final int cap) {
        super(cap);
    }
    
    public DList(final Collection<T> collection) {
        if (collection == null) {
            return;
        }
        for (final T t : collection) {
            this.add(t);
        }
    }
    
    @SafeVarargs
    public DList(final T... array) {
        if (array == null) {
            return;
        }
        for (final T t : array) {
            this.add(t);
        }
    }
    
    @SafeVarargs
    public final void add(final T... ts) {
        for (final T t : ts) {
            this.add(t);
        }
    }
    
    public void add(final Collection<T> collection) {
        for (final T t : collection) {
            this.add(t);
        }
    }
    
    @Override
    public void addFirst(final T t) {
        this.add(0, t);
    }
    
    public T first() {
        if (this.size() < 1) {
            return null;
        }
        return this.get(0);
    }
    
    public T random() {
        return this.get(this.randomIndex());
    }
    
    public T last() {
        if (this.size() < 1) {
            return null;
        }
        return this.get(this.lastIndex());
    }
    
    public T pop() {
        if (this.isEmpty()) {
            return null;
        }
        return this.remove(0);
    }
    
    public T popLast() {
        if (this.isEmpty()) {
            return null;
        }
        return this.remove(this.lastIndex());
    }
    
    public T popRandom() {
        if (this.isEmpty()) {
            return null;
        }
        if (this.size() == 1) {
            return this.pop();
        }
        return this.remove(this.randomIndex());
    }
    
    public boolean isNotEmpty() {
        return !this.isEmpty();
    }
    
    public boolean hasElements() {
        return !this.isEmpty();
    }
    
    public int lastIndex() {
        return this.size() - 1;
    }
    
    public int randomIndex() {
        return Common.randomInt(0, this.size() - 1);
    }
    
    public boolean hasDuplicates() {
        return this.size() != new LinkedHashSet(this).size();
    }
    
    public boolean hasIndex(final int i) {
        return i >= 0 && i < this.size();
    }
    
    public DList<T> copy() {
        return new DList<T>(this);
    }
    
    public DList<T> sort() {
        this.sort(null);
        return this;
    }
    
    public DList<T> sortCopy() {
        final DList<T> list = this.copy();
        list.sort(null);
        return list;
    }
    
    public DList<T> shuffle() {
        Collections.shuffle(this);
        return this;
    }
    
    public DList<T> shuffleCopy() {
        final DList<T> list = this.copy();
        Collections.shuffle(list);
        return list;
    }
    
    public DList<T> reverse() {
        Collections.reverse(this);
        return this;
    }
    
    public DList<T> reverseCopy() {
        final DList<T> list = this.copy();
        Collections.reverse(list);
        return list;
    }
    
    public DList<String> toStringList() {
        final DList<String> list = new DList<String>();
        for (final T t : this) {
            list.add(t.toString());
        }
        return list;
    }
    
    @Override
    public DList<T> subList(final int start, final int end) {
        final DList<T> list = new DList<T>();
        for (int i = start; i < Math.min(this.size(), end); ++i) {
            list.add(this.get(i));
        }
        return list;
    }
    
    public <R> DList<R> convert(final Function<T, R> converter) {
        final DList<R> list = new DList<R>();
        for (final T i : this) {
            final R r = converter.apply(i);
            if (r != null) {
                list.add(r);
            }
        }
        return list;
    }
}
