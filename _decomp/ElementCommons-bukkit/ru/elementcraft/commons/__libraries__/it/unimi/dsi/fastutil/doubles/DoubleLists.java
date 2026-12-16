// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.stream.DoubleStream;
import java.util.stream.Stream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Spliterator;
import java.util.function.DoublePredicate;
import java.util.function.DoubleConsumer;
import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.ListIterator;
import java.util.Iterator;
import java.util.List;
import java.util.Comparator;
import java.util.function.DoubleUnaryOperator;
import java.util.function.UnaryOperator;
import java.util.Collection;
import java.io.Serializable;
import java.util.RandomAccess;
import java.util.Random;

public final class DoubleLists
{
    public static final EmptyList EMPTY_LIST;
    
    private DoubleLists() {
    }
    
    public static DoubleList shuffle(final DoubleList l, final Random random) {
        int i = l.size();
        while (i-- != 0) {
            final int p = random.nextInt(i + 1);
            final double t = l.getDouble(i);
            l.set(i, l.getDouble(p));
            l.set(p, t);
        }
        return l;
    }
    
    public static DoubleList emptyList() {
        return DoubleLists.EMPTY_LIST;
    }
    
    public static DoubleList singleton(final double element) {
        return new Singleton(element);
    }
    
    public static DoubleList singleton(final Object element) {
        return new Singleton((double)element);
    }
    
    public static DoubleList synchronize(final DoubleList l) {
        return (l instanceof RandomAccess) ? new SynchronizedRandomAccessList(l) : new SynchronizedList(l);
    }
    
    public static DoubleList synchronize(final DoubleList l, final Object sync) {
        return (l instanceof RandomAccess) ? new SynchronizedRandomAccessList(l, sync) : new SynchronizedList(l, sync);
    }
    
    public static DoubleList unmodifiable(final DoubleList l) {
        return (l instanceof RandomAccess) ? new UnmodifiableRandomAccessList(l) : new UnmodifiableList(l);
    }
    
    static {
        EMPTY_LIST = new EmptyList();
    }
    
    public static class EmptyList extends DoubleCollections.EmptyCollection implements DoubleList, RandomAccess, Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected EmptyList() {
        }
        
        @Override
        public double getDouble(final int i) {
            throw new IndexOutOfBoundsException();
        }
        
        @Override
        public boolean rem(final double k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public double removeDouble(final int i) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void add(final int index, final double k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public double set(final int index, final double k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public int indexOf(final double k) {
            return -1;
        }
        
        @Override
        public int lastIndexOf(final double k) {
            return -1;
        }
        
        @Override
        public boolean addAll(final int i, final Collection<? extends Double> c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public void replaceAll(final UnaryOperator<Double> operator) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void replaceAll(final DoubleUnaryOperator operator) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean addAll(final DoubleList c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean addAll(final int i, final DoubleCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean addAll(final int i, final DoubleList c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public void add(final int index, final Double k) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Double get(final int index) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public boolean add(final Double k) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Double set(final int index, final Double k) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Double remove(final int k) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public int indexOf(final Object k) {
            return -1;
        }
        
        @Deprecated
        @Override
        public int lastIndexOf(final Object k) {
            return -1;
        }
        
        @Override
        public void sort(final DoubleComparator comparator) {
        }
        
        @Override
        public void unstableSort(final DoubleComparator comparator) {
        }
        
        @Deprecated
        @Override
        public void sort(final Comparator<? super Double> comparator) {
        }
        
        @Deprecated
        @Override
        public void unstableSort(final Comparator<? super Double> comparator) {
        }
        
        @Override
        public DoubleListIterator listIterator() {
            return DoubleIterators.EMPTY_ITERATOR;
        }
        
        @Override
        public DoubleListIterator iterator() {
            return DoubleIterators.EMPTY_ITERATOR;
        }
        
        @Override
        public DoubleListIterator listIterator(final int i) {
            if (i == 0) {
                return DoubleIterators.EMPTY_ITERATOR;
            }
            throw new IndexOutOfBoundsException(String.valueOf(i));
        }
        
        @Override
        public DoubleList subList(final int from, final int to) {
            if (from == 0 && to == 0) {
                return this;
            }
            throw new IndexOutOfBoundsException();
        }
        
        @Override
        public void getElements(final int from, final double[] a, final int offset, final int length) {
            if (from == 0 && length == 0 && offset >= 0 && offset <= a.length) {
                return;
            }
            throw new IndexOutOfBoundsException();
        }
        
        @Override
        public void removeElements(final int from, final int to) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void addElements(final int index, final double[] a, final int offset, final int length) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void addElements(final int index, final double[] a) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void setElements(final double[] a) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void setElements(final int index, final double[] a) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void setElements(final int index, final double[] a, final int offset, final int length) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void size(final int s) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public int compareTo(final List<? extends Double> o) {
            if (o == this) {
                return 0;
            }
            return o.isEmpty() ? 0 : -1;
        }
        
        public Object clone() {
            return DoubleLists.EMPTY_LIST;
        }
        
        @Override
        public int hashCode() {
            return 1;
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof List && ((List)o).isEmpty();
        }
        
        @Override
        public String toString() {
            return "[]";
        }
        
        private Object readResolve() {
            return DoubleLists.EMPTY_LIST;
        }
    }
    
    public static class Singleton extends AbstractDoubleList implements RandomAccess, Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        private final double element;
        
        protected Singleton(final double element) {
            this.element = element;
        }
        
        @Override
        public double getDouble(final int i) {
            if (i == 0) {
                return this.element;
            }
            throw new IndexOutOfBoundsException();
        }
        
        @Override
        public boolean rem(final double k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public double removeDouble(final int i) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean contains(final double k) {
            return Double.doubleToLongBits(k) == Double.doubleToLongBits(this.element);
        }
        
        @Override
        public int indexOf(final double k) {
            return (Double.doubleToLongBits(k) == Double.doubleToLongBits(this.element)) ? 0 : -1;
        }
        
        @Override
        public double[] toDoubleArray() {
            return new double[] { this.element };
        }
        
        @Override
        public DoubleListIterator listIterator() {
            return DoubleIterators.singleton(this.element);
        }
        
        @Override
        public DoubleListIterator iterator() {
            return this.listIterator();
        }
        
        @Override
        public DoubleSpliterator spliterator() {
            return DoubleSpliterators.singleton(this.element);
        }
        
        @Override
        public DoubleListIterator listIterator(final int i) {
            if (i > 1 || i < 0) {
                throw new IndexOutOfBoundsException();
            }
            final DoubleListIterator l = this.listIterator();
            if (i == 1) {
                l.nextDouble();
            }
            return l;
        }
        
        @Override
        public DoubleList subList(final int from, final int to) {
            this.ensureIndex(from);
            this.ensureIndex(to);
            if (from > to) {
                throw new IndexOutOfBoundsException("Start index (" + from + ") is greater than end index (" + to + ")");
            }
            if (from != 0 || to != 1) {
                return DoubleLists.EMPTY_LIST;
            }
            return this;
        }
        
        @Deprecated
        @Override
        public void forEach(final Consumer<? super Double> action) {
            action.accept(this.element);
        }
        
        @Override
        public boolean addAll(final int i, final Collection<? extends Double> c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean addAll(final Collection<? extends Double> c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean removeAll(final Collection<?> c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean retainAll(final Collection<?> c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public boolean removeIf(final Predicate<? super Double> filter) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public void replaceAll(final UnaryOperator<Double> operator) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void replaceAll(final DoubleUnaryOperator operator) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void forEach(final DoubleConsumer action) {
            action.accept(this.element);
        }
        
        @Override
        public boolean addAll(final DoubleList c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean addAll(final int i, final DoubleList c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean addAll(final int i, final DoubleCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean addAll(final DoubleCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean removeAll(final DoubleCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean retainAll(final DoubleCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean removeIf(final DoublePredicate filter) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Object[] toArray() {
            return new Object[] { this.element };
        }
        
        @Override
        public void sort(final DoubleComparator comparator) {
        }
        
        @Override
        public void unstableSort(final DoubleComparator comparator) {
        }
        
        @Deprecated
        @Override
        public void sort(final Comparator<? super Double> comparator) {
        }
        
        @Deprecated
        @Override
        public void unstableSort(final Comparator<? super Double> comparator) {
        }
        
        @Override
        public void getElements(final int from, final double[] a, final int offset, final int length) {
            if (offset < 0) {
                throw new ArrayIndexOutOfBoundsException("Offset (" + offset + ") is negative");
            }
            if (offset + length > a.length) {
                throw new ArrayIndexOutOfBoundsException("End index (" + (offset + length) + ") is greater than array length (" + a.length + ")");
            }
            if (from + length > this.size()) {
                throw new IndexOutOfBoundsException("End index (" + (from + length) + ") is greater than list size (" + this.size() + ")");
            }
            if (length <= 0) {
                return;
            }
            a[offset] = this.element;
        }
        
        @Override
        public void removeElements(final int from, final int to) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void addElements(final int index, final double[] a) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void addElements(final int index, final double[] a, final int offset, final int length) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void setElements(final double[] a) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void setElements(final int index, final double[] a) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void setElements(final int index, final double[] a, final int offset, final int length) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public int size() {
            return 1;
        }
        
        @Override
        public void size(final int size) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void clear() {
            throw new UnsupportedOperationException();
        }
        
        public Object clone() {
            return this;
        }
    }
    
    public static class SynchronizedList extends DoubleCollections.SynchronizedCollection implements DoubleList, Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final DoubleList list;
        
        protected SynchronizedList(final DoubleList l, final Object sync) {
            super(l, sync);
            this.list = l;
        }
        
        protected SynchronizedList(final DoubleList l) {
            super(l);
            this.list = l;
        }
        
        @Override
        public double getDouble(final int i) {
            synchronized (this.sync) {
                return this.list.getDouble(i);
            }
        }
        
        @Override
        public double set(final int i, final double k) {
            synchronized (this.sync) {
                return this.list.set(i, k);
            }
        }
        
        @Override
        public void add(final int i, final double k) {
            synchronized (this.sync) {
                this.list.add(i, k);
            }
        }
        
        @Override
        public double removeDouble(final int i) {
            synchronized (this.sync) {
                return this.list.removeDouble(i);
            }
        }
        
        @Override
        public int indexOf(final double k) {
            synchronized (this.sync) {
                return this.list.indexOf(k);
            }
        }
        
        @Override
        public int lastIndexOf(final double k) {
            synchronized (this.sync) {
                return this.list.lastIndexOf(k);
            }
        }
        
        @Override
        public boolean removeIf(final DoublePredicate filter) {
            synchronized (this.sync) {
                return this.list.removeIf(filter);
            }
        }
        
        @Override
        public void replaceAll(final DoubleUnaryOperator operator) {
            synchronized (this.sync) {
                this.list.replaceAll(operator);
            }
        }
        
        @Override
        public boolean addAll(final int index, final Collection<? extends Double> c) {
            synchronized (this.sync) {
                return this.list.addAll(index, c);
            }
        }
        
        @Override
        public void getElements(final int from, final double[] a, final int offset, final int length) {
            synchronized (this.sync) {
                this.list.getElements(from, a, offset, length);
            }
        }
        
        @Override
        public void removeElements(final int from, final int to) {
            synchronized (this.sync) {
                this.list.removeElements(from, to);
            }
        }
        
        @Override
        public void addElements(final int index, final double[] a, final int offset, final int length) {
            synchronized (this.sync) {
                this.list.addElements(index, a, offset, length);
            }
        }
        
        @Override
        public void addElements(final int index, final double[] a) {
            synchronized (this.sync) {
                this.list.addElements(index, a);
            }
        }
        
        @Override
        public void setElements(final double[] a) {
            synchronized (this.sync) {
                this.list.setElements(a);
            }
        }
        
        @Override
        public void setElements(final int index, final double[] a) {
            synchronized (this.sync) {
                this.list.setElements(index, a);
            }
        }
        
        @Override
        public void setElements(final int index, final double[] a, final int offset, final int length) {
            synchronized (this.sync) {
                this.list.setElements(index, a, offset, length);
            }
        }
        
        @Override
        public void size(final int size) {
            synchronized (this.sync) {
                this.list.size(size);
            }
        }
        
        @Override
        public DoubleListIterator listIterator() {
            return this.list.listIterator();
        }
        
        @Override
        public DoubleListIterator iterator() {
            return this.listIterator();
        }
        
        @Override
        public DoubleListIterator listIterator(final int i) {
            return this.list.listIterator(i);
        }
        
        @Override
        public DoubleList subList(final int from, final int to) {
            synchronized (this.sync) {
                return new SynchronizedList(this.list.subList(from, to), this.sync);
            }
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            synchronized (this.sync) {
                return this.collection.equals(o);
            }
        }
        
        @Override
        public int hashCode() {
            synchronized (this.sync) {
                return this.collection.hashCode();
            }
        }
        
        @Override
        public int compareTo(final List<? extends Double> o) {
            synchronized (this.sync) {
                return this.list.compareTo(o);
            }
        }
        
        @Override
        public boolean addAll(final int index, final DoubleCollection c) {
            synchronized (this.sync) {
                return this.list.addAll(index, c);
            }
        }
        
        @Override
        public boolean addAll(final int index, final DoubleList l) {
            synchronized (this.sync) {
                return this.list.addAll(index, l);
            }
        }
        
        @Override
        public boolean addAll(final DoubleList l) {
            synchronized (this.sync) {
                return this.list.addAll(l);
            }
        }
        
        @Deprecated
        @Override
        public Double get(final int i) {
            synchronized (this.sync) {
                return this.list.get(i);
            }
        }
        
        @Deprecated
        @Override
        public void add(final int i, final Double k) {
            synchronized (this.sync) {
                this.list.add(i, k);
            }
        }
        
        @Deprecated
        @Override
        public Double set(final int index, final Double k) {
            synchronized (this.sync) {
                return this.list.set(index, k);
            }
        }
        
        @Deprecated
        @Override
        public Double remove(final int i) {
            synchronized (this.sync) {
                return this.list.remove(i);
            }
        }
        
        @Deprecated
        @Override
        public int indexOf(final Object o) {
            synchronized (this.sync) {
                return this.list.indexOf(o);
            }
        }
        
        @Deprecated
        @Override
        public int lastIndexOf(final Object o) {
            synchronized (this.sync) {
                return this.list.lastIndexOf(o);
            }
        }
        
        @Override
        public void sort(final DoubleComparator comparator) {
            synchronized (this.sync) {
                this.list.sort(comparator);
            }
        }
        
        @Override
        public void unstableSort(final DoubleComparator comparator) {
            synchronized (this.sync) {
                this.list.unstableSort(comparator);
            }
        }
        
        @Deprecated
        @Override
        public void sort(final Comparator<? super Double> comparator) {
            synchronized (this.sync) {
                this.list.sort(comparator);
            }
        }
        
        @Deprecated
        @Override
        public void unstableSort(final Comparator<? super Double> comparator) {
            synchronized (this.sync) {
                this.list.unstableSort(comparator);
            }
        }
        
        private void writeObject(final ObjectOutputStream s) throws IOException {
            synchronized (this.sync) {
                s.defaultWriteObject();
            }
        }
    }
    
    public static class SynchronizedRandomAccessList extends SynchronizedList implements RandomAccess, Serializable
    {
        private static final long serialVersionUID = 0L;
        
        protected SynchronizedRandomAccessList(final DoubleList l, final Object sync) {
            super(l, sync);
        }
        
        protected SynchronizedRandomAccessList(final DoubleList l) {
            super(l);
        }
        
        @Override
        public DoubleList subList(final int from, final int to) {
            synchronized (this.sync) {
                return new SynchronizedRandomAccessList(this.list.subList(from, to), this.sync);
            }
        }
    }
    
    public static class UnmodifiableList extends DoubleCollections.UnmodifiableCollection implements DoubleList, Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final DoubleList list;
        
        protected UnmodifiableList(final DoubleList l) {
            super(l);
            this.list = l;
        }
        
        @Override
        public double getDouble(final int i) {
            return this.list.getDouble(i);
        }
        
        @Override
        public double set(final int i, final double k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void add(final int i, final double k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public double removeDouble(final int i) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public int indexOf(final double k) {
            return this.list.indexOf(k);
        }
        
        @Override
        public int lastIndexOf(final double k) {
            return this.list.lastIndexOf(k);
        }
        
        @Override
        public boolean addAll(final int index, final Collection<? extends Double> c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public void replaceAll(final UnaryOperator<Double> operator) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void getElements(final int from, final double[] a, final int offset, final int length) {
            this.list.getElements(from, a, offset, length);
        }
        
        @Override
        public void removeElements(final int from, final int to) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void addElements(final int index, final double[] a, final int offset, final int length) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void addElements(final int index, final double[] a) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void setElements(final double[] a) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void setElements(final int index, final double[] a) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void setElements(final int index, final double[] a, final int offset, final int length) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void size(final int size) {
            this.list.size(size);
        }
        
        @Override
        public DoubleListIterator listIterator() {
            return DoubleIterators.unmodifiable(this.list.listIterator());
        }
        
        @Override
        public DoubleListIterator iterator() {
            return this.listIterator();
        }
        
        @Override
        public DoubleListIterator listIterator(final int i) {
            return DoubleIterators.unmodifiable(this.list.listIterator(i));
        }
        
        @Override
        public DoubleList subList(final int from, final int to) {
            return new UnmodifiableList(this.list.subList(from, to));
        }
        
        @Override
        public boolean equals(final Object o) {
            return o == this || this.collection.equals(o);
        }
        
        @Override
        public int hashCode() {
            return this.collection.hashCode();
        }
        
        @Override
        public int compareTo(final List<? extends Double> o) {
            return this.list.compareTo(o);
        }
        
        @Override
        public boolean addAll(final int index, final DoubleCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean addAll(final DoubleList l) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean addAll(final int index, final DoubleList l) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void replaceAll(final DoubleUnaryOperator operator) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Double get(final int i) {
            return this.list.get(i);
        }
        
        @Deprecated
        @Override
        public void add(final int i, final Double k) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Double set(final int index, final Double k) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Double remove(final int i) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public int indexOf(final Object o) {
            return this.list.indexOf(o);
        }
        
        @Deprecated
        @Override
        public int lastIndexOf(final Object o) {
            return this.list.lastIndexOf(o);
        }
        
        @Override
        public void sort(final DoubleComparator comparator) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void unstableSort(final DoubleComparator comparator) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public void sort(final Comparator<? super Double> comparator) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public void unstableSort(final Comparator<? super Double> comparator) {
            throw new UnsupportedOperationException();
        }
    }
    
    public static class UnmodifiableRandomAccessList extends UnmodifiableList implements RandomAccess, Serializable
    {
        private static final long serialVersionUID = 0L;
        
        protected UnmodifiableRandomAccessList(final DoubleList l) {
            super(l);
        }
        
        @Override
        public DoubleList subList(final int from, final int to) {
            return new UnmodifiableRandomAccessList(this.list.subList(from, to));
        }
    }
    
    abstract static class ImmutableListBase extends AbstractDoubleList implements DoubleList
    {
        @Deprecated
        @Override
        public final void add(final int index, final double k) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean add(final double k) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean addAll(final Collection<? extends Double> c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean addAll(final int index, final Collection<? extends Double> c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final double removeDouble(final int index) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean rem(final double k) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean removeAll(final Collection<?> c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean retainAll(final Collection<?> c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean removeIf(final Predicate<? super Double> c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean removeIf(final DoublePredicate c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final void replaceAll(final UnaryOperator<Double> operator) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final void replaceAll(final DoubleUnaryOperator operator) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final void add(final int index, final Double k) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean add(final Double k) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final Double remove(final int index) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean remove(final Object k) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final Double set(final int index, final Double k) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean addAll(final DoubleCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean addAll(final DoubleList c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean addAll(final int index, final DoubleCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean addAll(final int index, final DoubleList c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean removeAll(final DoubleCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final boolean retainAll(final DoubleCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final double set(final int index, final double k) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final void clear() {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final void size(final int size) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final void removeElements(final int from, final int to) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final void addElements(final int index, final double[] a, final int offset, final int length) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final void setElements(final int index, final double[] a, final int offset, final int length) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final void sort(final DoubleComparator comp) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final void unstableSort(final DoubleComparator comp) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final void sort(final Comparator<? super Double> comparator) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public final void unstableSort(final Comparator<? super Double> comparator) {
            throw new UnsupportedOperationException();
        }
    }
}
