// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.io.ObjectInput;
import java.io.IOException;
import java.io.ObjectOutput;
import java.util.List;
import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.io.Externalizable;
import java.io.Serializable;

public class ExecutableList<E extends ComparableExecutable> implements Serializable, Iterable<E>, Externalizable
{
    public static final int INIT_QUEUE_LIST_SIZE = 5;
    private final ArrayList<E> executables;
    private final Sorter<E> sorter;
    private final boolean requiresSorting;
    private boolean sorted;
    private transient Set<Serializable> querySpaces;
    
    public ExecutableList() {
        this(5);
    }
    
    public ExecutableList(final int initialCapacity) {
        this(initialCapacity, true);
    }
    
    public ExecutableList(final boolean requiresSorting) {
        this(5, requiresSorting);
    }
    
    public ExecutableList(final int initialCapacity, final boolean requiresSorting) {
        this.sorter = null;
        this.executables = new ArrayList<E>(initialCapacity);
        this.querySpaces = null;
        this.requiresSorting = requiresSorting;
        this.sorted = requiresSorting;
    }
    
    public ExecutableList(final Sorter<E> sorter) {
        this(5, sorter);
    }
    
    public ExecutableList(final int initialCapacity, final Sorter<E> sorter) {
        this.sorter = sorter;
        this.executables = new ArrayList<E>(initialCapacity);
        this.querySpaces = null;
        this.requiresSorting = true;
        this.sorted = true;
    }
    
    public Set<Serializable> getQuerySpaces() {
        if (this.querySpaces == null) {
            for (final ComparableExecutable e : this.executables) {
                final Serializable[] propertySpaces = e.getPropertySpaces();
                if (propertySpaces != null && propertySpaces.length > 0) {
                    if (this.querySpaces == null) {
                        this.querySpaces = new HashSet<Serializable>();
                    }
                    Collections.addAll(this.querySpaces, propertySpaces);
                }
            }
            if (this.querySpaces == null) {
                return Collections.emptySet();
            }
        }
        return this.querySpaces;
    }
    
    public boolean isEmpty() {
        return this.executables.isEmpty();
    }
    
    public ComparableExecutable remove(final int index) {
        final ComparableExecutable e = this.executables.remove(index);
        if (e.getPropertySpaces() != null && e.getPropertySpaces().length > 0) {
            this.querySpaces = null;
        }
        return e;
    }
    
    public void clear() {
        this.executables.clear();
        this.querySpaces = null;
        this.sorted = this.requiresSorting;
    }
    
    public void removeLastN(final int n) {
        if (n > 0) {
            final int size = this.executables.size();
            for (final ComparableExecutable e : this.executables.subList(size - n, size)) {
                if (e.getPropertySpaces() != null && e.getPropertySpaces().length > 0) {
                    this.querySpaces = null;
                    break;
                }
            }
            this.executables.subList(size - n, size).clear();
        }
    }
    
    public boolean add(final E executable) {
        final ComparableExecutable previousLast = (this.sorter != null || this.executables.isEmpty()) ? null : ((E)this.executables.get(this.executables.size() - 1));
        final boolean added = this.executables.add(executable);
        if (!added) {
            return false;
        }
        if (this.sorted) {
            if (this.sorter != null) {
                this.sorted = false;
            }
            else if (previousLast != null && previousLast.compareTo(executable) > 0) {
                this.sorted = false;
            }
        }
        final Serializable[] querySpaces = executable.getPropertySpaces();
        if (this.querySpaces != null && querySpaces != null) {
            Collections.addAll(this.querySpaces, querySpaces);
        }
        return true;
    }
    
    public void sort() {
        if (this.sorted || !this.requiresSorting) {
            return;
        }
        if (this.sorter != null) {
            this.sorter.sort(this.executables);
        }
        else {
            Collections.sort(this.executables);
        }
        this.sorted = true;
    }
    
    public int size() {
        return this.executables.size();
    }
    
    public E get(final int index) {
        return this.executables.get(index);
    }
    
    @Override
    public Iterator<E> iterator() {
        return Collections.unmodifiableList((List<? extends E>)this.executables).iterator();
    }
    
    @Override
    public void writeExternal(final ObjectOutput oos) throws IOException {
        oos.writeBoolean(this.sorted);
        oos.writeInt(this.executables.size());
        for (final ComparableExecutable e : this.executables) {
            oos.writeObject(e);
        }
        if (this.querySpaces == null) {
            oos.writeInt(-1);
        }
        else {
            final Set<Serializable> qs = this.querySpaces;
            oos.writeInt(this.querySpaces.size());
            for (final Serializable querySpace : qs) {
                oos.writeUTF(querySpace.toString());
            }
        }
    }
    
    @Override
    public void readExternal(final ObjectInput in) throws IOException, ClassNotFoundException {
        this.sorted = in.readBoolean();
        final int numberOfExecutables = in.readInt();
        this.executables.ensureCapacity(numberOfExecutables);
        if (numberOfExecutables > 0) {
            for (int i = 0; i < numberOfExecutables; ++i) {
                final E e = (E)in.readObject();
                this.executables.add(e);
            }
        }
        final int numberOfQuerySpaces = in.readInt();
        if (numberOfQuerySpaces < 0) {
            this.querySpaces = null;
        }
        else {
            final Set<Serializable> querySpaces = (Set<Serializable>)CollectionHelper.setOfSize(numberOfQuerySpaces);
            for (int j = 0; j < numberOfQuerySpaces; ++j) {
                querySpaces.add(in.readUTF());
            }
            this.querySpaces = querySpaces;
        }
    }
    
    public void afterDeserialize(final EventSource session) {
        for (final ComparableExecutable e : this.executables) {
            e.afterDeserialize(session);
        }
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        return "ExecutableList{size=" + this.executables.size();
    }
    
    public interface Sorter<ComparableExecutable>
    {
        void sort(final List<ComparableExecutable> p0);
    }
}
