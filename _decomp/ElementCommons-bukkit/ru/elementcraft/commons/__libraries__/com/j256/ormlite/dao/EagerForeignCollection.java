// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import java.util.ListIterator;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.sql.SQLException;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import java.util.List;
import java.io.Serializable;

public class EagerForeignCollection<T, ID> extends BaseForeignCollection<T, ID> implements CloseableWrappedIterable<T>, Serializable, List<T>
{
    private static final long serialVersionUID = -2523335606983317721L;
    private List<T> results;
    
    public EagerForeignCollection(final Dao<T, ID> dao, final Object parent, final Object parentId, final FieldType foreignFieldType, final String orderColumn, final boolean orderAscending) throws SQLException {
        super(dao, parent, parentId, foreignFieldType, orderColumn, orderAscending);
        if (parentId == null) {
            this.results = new ArrayList<T>();
        }
        else {
            this.results = dao.query(this.getPreparedQuery());
        }
    }
    
    @Override
    public CloseableIterator<T> iterator() {
        return this.iteratorThrow(-1);
    }
    
    @Override
    public CloseableIterator<T> iterator(final int flags) {
        return this.iteratorThrow(flags);
    }
    
    @Override
    public CloseableIterator<T> closeableIterator() {
        return this.iteratorThrow(-1);
    }
    
    @Override
    public CloseableIterator<T> closeableIterator(final int flags) {
        return this.iteratorThrow(-1);
    }
    
    @Override
    public CloseableIterator<T> iteratorThrow() {
        return this.iteratorThrow(-1);
    }
    
    @Override
    public CloseableIterator<T> iteratorThrow(final int flags) {
        return new CloseableIterator<T>() {
            private int offset = -1;
            
            @Override
            public boolean hasNext() {
                return this.offset + 1 < EagerForeignCollection.this.results.size();
            }
            
            @Override
            public T first() {
                this.offset = 0;
                if (this.offset >= EagerForeignCollection.this.results.size()) {
                    return null;
                }
                return EagerForeignCollection.this.results.get(0);
            }
            
            @Override
            public T next() {
                ++this.offset;
                return EagerForeignCollection.this.results.get(this.offset);
            }
            
            @Override
            public T nextThrow() {
                ++this.offset;
                if (this.offset >= EagerForeignCollection.this.results.size()) {
                    return null;
                }
                return EagerForeignCollection.this.results.get(this.offset);
            }
            
            @Override
            public T current() {
                if (this.offset < 0) {
                    this.offset = 0;
                }
                if (this.offset >= EagerForeignCollection.this.results.size()) {
                    return null;
                }
                return EagerForeignCollection.this.results.get(this.offset);
            }
            
            @Override
            public T previous() {
                --this.offset;
                if (this.offset < 0 || this.offset >= EagerForeignCollection.this.results.size()) {
                    return null;
                }
                return EagerForeignCollection.this.results.get(this.offset);
            }
            
            @Override
            public T moveRelative(final int relativeOffset) {
                this.offset += relativeOffset;
                if (this.offset < 0 || this.offset >= EagerForeignCollection.this.results.size()) {
                    return null;
                }
                return EagerForeignCollection.this.results.get(this.offset);
            }
            
            @Override
            public T moveAbsolute(final int position) {
                this.offset = position;
                if (this.offset < 0 || this.offset >= EagerForeignCollection.this.results.size()) {
                    return null;
                }
                return EagerForeignCollection.this.results.get(this.offset);
            }
            
            @Override
            public void remove() {
                if (this.offset < 0) {
                    throw new IllegalStateException("next() must be called before remove()");
                }
                if (this.offset >= EagerForeignCollection.this.results.size()) {
                    throw new IllegalStateException("current results position (" + this.offset + ") is out of bounds");
                }
                final T removed = EagerForeignCollection.this.results.remove(this.offset);
                --this.offset;
                if (EagerForeignCollection.this.dao != null) {
                    try {
                        EagerForeignCollection.this.dao.delete((T)removed);
                    }
                    catch (final SQLException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            
            @Override
            public void close() {
            }
            
            @Override
            public void closeQuietly() {
            }
            
            @Override
            public DatabaseResults getRawResults() {
                return null;
            }
            
            @Override
            public void moveToNext() {
                ++this.offset;
            }
        };
    }
    
    @Override
    public CloseableWrappedIterable<T> getWrappedIterable() {
        return this;
    }
    
    @Override
    public CloseableWrappedIterable<T> getWrappedIterable(final int flags) {
        return this;
    }
    
    @Override
    public void close() {
    }
    
    @Override
    public void closeLastIterator() {
    }
    
    @Override
    public boolean isEager() {
        return true;
    }
    
    @Override
    public int size() {
        return this.results.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.results.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.results.contains(o);
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        return this.results.containsAll(c);
    }
    
    @Override
    public Object[] toArray() {
        return this.results.toArray();
    }
    
    @Override
    public <E> E[] toArray(final E[] array) {
        return this.results.toArray(array);
    }
    
    @Override
    public boolean add(final T data) {
        return this.results.add(data) && super.add(data);
    }
    
    @Override
    public boolean addAll(final Collection<? extends T> collection) {
        return this.results.addAll(collection) && super.addAll(collection);
    }
    
    @Override
    public boolean remove(final Object data) {
        if (!this.results.remove(data) || this.dao == null) {
            return false;
        }
        final T castData = (T)data;
        try {
            return this.dao.delete(castData) == 1;
        }
        catch (final SQLException e) {
            throw new IllegalStateException("Could not delete data element from dao", e);
        }
    }
    
    @Override
    public boolean removeAll(final Collection<?> collection) {
        boolean changed = false;
        for (final Object data : collection) {
            if (this.remove(data)) {
                changed = true;
            }
        }
        return changed;
    }
    
    @Override
    public boolean retainAll(final Collection<?> collection) {
        return super.retainAll(collection);
    }
    
    @Override
    public int updateAll() throws SQLException {
        int updatedC = 0;
        for (final T data : this.results) {
            updatedC += this.dao.update(data);
        }
        return updatedC;
    }
    
    @Override
    public int refreshAll() throws SQLException {
        int updatedC = 0;
        for (final T data : this.results) {
            updatedC += this.dao.refresh(data);
        }
        return updatedC;
    }
    
    @Override
    public int refreshCollection() throws SQLException {
        this.results = this.dao.query(this.getPreparedQuery());
        return this.results.size();
    }
    
    @Override
    public boolean addAll(final int index, final Collection<? extends T> c) {
        throw new UnsupportedOperationException("addAll() at an index is not supported by foreign-collections, use addAll()");
    }
    
    @Override
    public T get(final int index) {
        return this.results.get(index);
    }
    
    @Override
    public T set(final int index, final T element) {
        throw new UnsupportedOperationException("setting an element at an index is not supported by foreign-collections, use update");
    }
    
    @Override
    public void add(final int index, final T element) {
        throw new UnsupportedOperationException("adding an element at an index is not supported by foreign-collections");
    }
    
    @Override
    public T remove(final int index) {
        final T result = this.results.get(0);
        this.remove(result);
        return result;
    }
    
    @Override
    public int indexOf(final Object element) {
        return this.results.indexOf(element);
    }
    
    @Override
    public int lastIndexOf(final Object element) {
        return this.results.lastIndexOf(element);
    }
    
    @Override
    public ListIterator<T> listIterator() {
        return this.results.listIterator();
    }
    
    @Override
    public ListIterator<T> listIterator(final int index) {
        return this.results.listIterator(index);
    }
    
    @Override
    public List<T> subList(final int fromIndex, final int toIndex) {
        return this.results.subList(fromIndex, toIndex);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof EagerForeignCollection)) {
            return false;
        }
        final EagerForeignCollection other = (EagerForeignCollection)obj;
        return this.results.equals(other.results);
    }
    
    @Override
    public int hashCode() {
        return this.results.hashCode();
    }
}
