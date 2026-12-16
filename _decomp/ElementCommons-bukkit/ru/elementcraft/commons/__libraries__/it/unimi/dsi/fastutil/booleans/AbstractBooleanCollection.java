// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;
import java.util.AbstractCollection;

public abstract class AbstractBooleanCollection extends AbstractCollection<Boolean> implements BooleanCollection
{
    protected AbstractBooleanCollection() {
    }
    
    @Override
    public abstract BooleanIterator iterator();
    
    @Override
    public boolean add(final boolean k) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean contains(final boolean k) {
        final BooleanIterator iterator = this.iterator();
        while (iterator.hasNext()) {
            if (k == iterator.nextBoolean()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean rem(final boolean k) {
        final BooleanIterator iterator = this.iterator();
        while (iterator.hasNext()) {
            if (k == iterator.nextBoolean()) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }
    
    @Deprecated
    @Override
    public boolean add(final Boolean key) {
        return super.add(key);
    }
    
    @Deprecated
    @Override
    public boolean contains(final Object key) {
        return super.contains(key);
    }
    
    @Deprecated
    @Override
    public boolean remove(final Object key) {
        return super.remove(key);
    }
    
    @Override
    public boolean[] toArray(boolean[] a) {
        final int size = this.size();
        if (a == null) {
            a = new boolean[size];
        }
        else if (a.length < size) {
            a = Arrays.copyOf(a, size);
        }
        BooleanIterators.unwrap(this.iterator(), a);
        return a;
    }
    
    @Override
    public boolean[] toBooleanArray() {
        final int size = this.size();
        if (size == 0) {
            return BooleanArrays.EMPTY_ARRAY;
        }
        final boolean[] a = new boolean[size];
        BooleanIterators.unwrap(this.iterator(), a);
        return a;
    }
    
    @Deprecated
    @Override
    public boolean[] toBooleanArray(final boolean[] a) {
        return this.toArray(a);
    }
    
    @Override
    public boolean addAll(final BooleanCollection c) {
        boolean retVal = false;
        final BooleanIterator i = c.iterator();
        while (i.hasNext()) {
            if (this.add(i.nextBoolean())) {
                retVal = true;
            }
        }
        return retVal;
    }
    
    @Override
    public boolean addAll(final Collection<? extends Boolean> c) {
        if (c instanceof BooleanCollection) {
            return this.addAll((BooleanCollection)c);
        }
        return super.addAll(c);
    }
    
    @Override
    public boolean containsAll(final BooleanCollection c) {
        final BooleanIterator i = c.iterator();
        while (i.hasNext()) {
            if (!this.contains(i.nextBoolean())) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        if (c instanceof BooleanCollection) {
            return this.containsAll((BooleanCollection)c);
        }
        return super.containsAll(c);
    }
    
    @Override
    public boolean removeAll(final BooleanCollection c) {
        boolean retVal = false;
        final BooleanIterator i = c.iterator();
        while (i.hasNext()) {
            if (this.rem(i.nextBoolean())) {
                retVal = true;
            }
        }
        return retVal;
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        if (c instanceof BooleanCollection) {
            return this.removeAll((BooleanCollection)c);
        }
        return super.removeAll(c);
    }
    
    @Override
    public boolean retainAll(final BooleanCollection c) {
        boolean retVal = false;
        final BooleanIterator i = this.iterator();
        while (i.hasNext()) {
            if (!c.contains(i.nextBoolean())) {
                i.remove();
                retVal = true;
            }
        }
        return retVal;
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        if (c instanceof BooleanCollection) {
            return this.retainAll((BooleanCollection)c);
        }
        return super.retainAll(c);
    }
    
    @Override
    public String toString() {
        final StringBuilder s = new StringBuilder();
        final BooleanIterator i = this.iterator();
        int n = this.size();
        boolean first = true;
        s.append("{");
        while (n-- != 0) {
            if (first) {
                first = false;
            }
            else {
                s.append(", ");
            }
            final boolean k = i.nextBoolean();
            s.append(String.valueOf(k));
        }
        s.append("}");
        return s.toString();
    }
}
