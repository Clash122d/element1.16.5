// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import java.util.Iterator;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import java.io.Serializable;

public class LazyForeignCollection<T, ID> extends BaseForeignCollection<T, ID> implements Serializable
{
    private static final long serialVersionUID = -5460708106909626233L;
    private transient CloseableIterator<T> lastIterator;
    
    public LazyForeignCollection(final Dao<T, ID> dao, final Object parent, final Object parentId, final FieldType foreignFieldType, final String orderColumn, final boolean orderAscending) {
        super(dao, parent, parentId, foreignFieldType, orderColumn, orderAscending);
    }
    
    @Override
    public CloseableIterator<T> iterator() {
        return this.closeableIterator(-1);
    }
    
    @Override
    public CloseableIterator<T> iterator(final int flags) {
        return this.closeableIterator(flags);
    }
    
    @Override
    public CloseableIterator<T> closeableIterator() {
        return this.closeableIterator(-1);
    }
    
    @Override
    public CloseableIterator<T> closeableIterator(final int flags) {
        try {
            return this.iteratorThrow(flags);
        }
        catch (final SQLException e) {
            throw new IllegalStateException("Could not build lazy iterator for " + this.dao.getDataClass(), e);
        }
    }
    
    @Override
    public CloseableIterator<T> iteratorThrow() throws SQLException {
        return this.iteratorThrow(-1);
    }
    
    @Override
    public CloseableIterator<T> iteratorThrow(final int flags) throws SQLException {
        final CloseableIterator<T> li = this.seperateIteratorThrow(flags);
        return this.lastIterator = li;
    }
    
    @Override
    public CloseableWrappedIterable<T> getWrappedIterable() {
        return this.getWrappedIterable(-1);
    }
    
    @Override
    public CloseableWrappedIterable<T> getWrappedIterable(final int flags) {
        return new CloseableWrappedIterableImpl<T>(new CloseableIterable<T>() {
            @Override
            public CloseableIterator<T> iterator() {
                return this.closeableIterator();
            }
            
            @Override
            public CloseableIterator<T> closeableIterator() {
                try {
                    return LazyForeignCollection.this.seperateIteratorThrow(flags);
                }
                catch (final Exception e) {
                    throw new IllegalStateException("Could not build lazy iterator for " + LazyForeignCollection.this.dao.getDataClass(), e);
                }
            }
        });
    }
    
    @Override
    public void closeLastIterator() throws Exception {
        if (this.lastIterator != null) {
            this.lastIterator.close();
            this.lastIterator = null;
        }
    }
    
    @Override
    public boolean isEager() {
        return false;
    }
    
    @Override
    public int size() {
        final CloseableIterator<T> iterator = this.iterator();
        try {
            int sizeC = 0;
            while (iterator.hasNext()) {
                iterator.moveToNext();
                ++sizeC;
            }
            return sizeC;
        }
        finally {
            IOUtils.closeQuietly(iterator);
        }
    }
    
    @Override
    public boolean isEmpty() {
        final CloseableIterator<T> iterator = this.iterator();
        try {
            return !iterator.hasNext();
        }
        finally {
            IOUtils.closeQuietly(iterator);
        }
    }
    
    @Override
    public boolean contains(final Object obj) {
        final CloseableIterator<T> iterator = this.iterator();
        try {
            while (iterator.hasNext()) {
                if (iterator.next().equals(obj)) {
                    return true;
                }
            }
            return false;
        }
        finally {
            IOUtils.closeQuietly(iterator);
        }
    }
    
    @Override
    public boolean containsAll(final Collection<?> collection) {
        final Set<Object> leftOvers = new HashSet<Object>(collection);
        final CloseableIterator<T> iterator = this.iterator();
        try {
            while (iterator.hasNext()) {
                leftOvers.remove(iterator.next());
            }
            return leftOvers.isEmpty();
        }
        finally {
            IOUtils.closeQuietly(iterator);
        }
    }
    
    @Override
    public boolean remove(final Object data) {
        final CloseableIterator<T> iterator = this.iterator();
        try {
            while (iterator.hasNext()) {
                if (iterator.next().equals(data)) {
                    iterator.remove();
                    return true;
                }
            }
            return false;
        }
        finally {
            IOUtils.closeQuietly(iterator);
        }
    }
    
    @Override
    public boolean removeAll(final Collection<?> collection) {
        boolean changed = false;
        final CloseableIterator<T> iterator = this.iterator();
        try {
            while (iterator.hasNext()) {
                if (collection.contains(iterator.next())) {
                    iterator.remove();
                    changed = true;
                }
            }
            return changed;
        }
        finally {
            IOUtils.closeQuietly(iterator);
        }
    }
    
    public List<T> toList() {
        final List<T> items = new ArrayList<T>();
        final CloseableIterator<T> iterator = this.iterator();
        try {
            while (iterator.hasNext()) {
                items.add(iterator.next());
            }
            return items;
        }
        finally {
            IOUtils.closeQuietly(iterator);
        }
    }
    
    @Override
    public Object[] toArray() {
        final List<T> items = this.toList();
        return items.toArray();
    }
    
    @Override
    public <E> E[] toArray(final E[] array) {
        List<E> items = null;
        int itemC = 0;
        final CloseableIterator<T> iterator = this.iterator();
        try {
            while (iterator.hasNext()) {
                final E castData = (E)iterator.next();
                if (itemC >= array.length) {
                    if (items == null) {
                        items = new ArrayList<E>();
                        for (final E arrayData : array) {
                            items.add(arrayData);
                        }
                    }
                    items.add(castData);
                }
                else {
                    array[itemC] = castData;
                }
                ++itemC;
            }
        }
        finally {
            IOUtils.closeQuietly(iterator);
        }
        if (items == null) {
            if (itemC < array.length - 1) {
                array[itemC] = null;
            }
            return array;
        }
        return items.toArray(array);
    }
    
    @Override
    public int updateAll() {
        throw new UnsupportedOperationException("Cannot call updateAll() on a lazy collection.");
    }
    
    @Override
    public int refreshAll() {
        throw new UnsupportedOperationException("Cannot call updateAll() on a lazy collection.");
    }
    
    @Override
    public int refreshCollection() {
        return 0;
    }
    
    @Override
    public boolean equals(final Object other) {
        return super.equals(other);
    }
    
    @Override
    public int hashCode() {
        return super.hashCode();
    }
    
    CloseableIterator<T> seperateIteratorThrow(final int flags) throws SQLException {
        if (this.dao == null) {
            throw new IllegalStateException("Internal DAO object is null.  Maybe the collection was deserialized or otherwise constructed wrongly.  Use dao.assignEmptyForeignCollection(...) or dao.getEmptyForeignCollection(...) instead");
        }
        return this.dao.iterator(this.getPreparedQuery(), flags);
    }
}
