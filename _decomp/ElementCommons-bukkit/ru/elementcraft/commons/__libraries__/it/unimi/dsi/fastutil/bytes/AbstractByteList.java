// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import java.util.Spliterator;
import java.io.Serializable;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.ListIterator;
import java.util.Objects;
import java.util.List;
import java.util.RandomAccess;
import java.util.Iterator;
import java.util.Collection;

public abstract class AbstractByteList extends AbstractByteCollection implements ByteList, ByteStack
{
    protected AbstractByteList() {
    }
    
    protected void ensureIndex(final int index) {
        if (index < 0) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is negative");
        }
        if (index > this.size()) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is greater than list size (" + this.size() + ")");
        }
    }
    
    protected void ensureRestrictedIndex(final int index) {
        if (index < 0) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is negative");
        }
        if (index >= this.size()) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is greater than or equal to list size (" + this.size() + ")");
        }
    }
    
    @Override
    public void add(final int index, final byte k) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean add(final byte k) {
        this.add(this.size(), k);
        return true;
    }
    
    @Override
    public byte removeByte(final int i) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public byte set(final int index, final byte k) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean addAll(int index, final Collection<? extends Byte> c) {
        if (c instanceof ByteCollection) {
            return this.addAll(index, (ByteCollection)c);
        }
        this.ensureIndex(index);
        final Iterator<? extends Byte> i = c.iterator();
        final boolean retVal = i.hasNext();
        while (i.hasNext()) {
            this.add(index++, (byte)i.next());
        }
        return retVal;
    }
    
    @Override
    public boolean addAll(final Collection<? extends Byte> c) {
        return this.addAll(this.size(), c);
    }
    
    @Override
    public ByteListIterator iterator() {
        return this.listIterator();
    }
    
    @Override
    public ByteListIterator listIterator() {
        return this.listIterator(0);
    }
    
    @Override
    public ByteListIterator listIterator(final int index) {
        this.ensureIndex(index);
        return new ByteIterators.AbstractIndexBasedListIterator(0, index) {
            @Override
            protected final byte get(final int i) {
                return AbstractByteList.this.getByte(i);
            }
            
            @Override
            protected final void add(final int i, final byte k) {
                AbstractByteList.this.add(i, k);
            }
            
            @Override
            protected final void set(final int i, final byte k) {
                AbstractByteList.this.set(i, k);
            }
            
            @Override
            protected final void remove(final int i) {
                AbstractByteList.this.removeByte(i);
            }
            
            @Override
            protected final int getMaxPos() {
                return AbstractByteList.this.size();
            }
        };
    }
    
    @Override
    public boolean contains(final byte k) {
        return this.indexOf(k) >= 0;
    }
    
    @Override
    public int indexOf(final byte k) {
        final ByteListIterator i = this.listIterator();
        while (i.hasNext()) {
            final byte e = i.nextByte();
            if (k == e) {
                return i.previousIndex();
            }
        }
        return -1;
    }
    
    @Override
    public int lastIndexOf(final byte k) {
        final ByteListIterator i = this.listIterator(this.size());
        while (i.hasPrevious()) {
            final byte e = i.previousByte();
            if (k == e) {
                return i.nextIndex();
            }
        }
        return -1;
    }
    
    @Override
    public void size(final int size) {
        int i = this.size();
        if (size > i) {
            while (i++ < size) {
                this.add((byte)0);
            }
        }
        else {
            while (i-- != size) {
                this.removeByte(i);
            }
        }
    }
    
    @Override
    public ByteList subList(final int from, final int to) {
        this.ensureIndex(from);
        this.ensureIndex(to);
        if (from > to) {
            throw new IndexOutOfBoundsException("Start index (" + from + ") is greater than end index (" + to + ")");
        }
        return (this instanceof RandomAccess) ? new ByteRandomAccessSubList(this, from, to) : new ByteSubList(this, from, to);
    }
    
    @Override
    public void forEach(final ByteConsumer action) {
        if (this instanceof RandomAccess) {
            for (int i = 0, max = this.size(); i < max; ++i) {
                action.accept(this.getByte(i));
            }
        }
        else {
            super.forEach(action);
        }
    }
    
    @Override
    public void removeElements(final int from, final int to) {
        this.ensureIndex(to);
        final ByteListIterator i = this.listIterator(from);
        int n = to - from;
        if (n < 0) {
            throw new IllegalArgumentException("Start index (" + from + ") is greater than end index (" + to + ")");
        }
        while (n-- != 0) {
            i.nextByte();
            i.remove();
        }
    }
    
    @Override
    public void addElements(int index, final byte[] a, int offset, int length) {
        this.ensureIndex(index);
        ByteArrays.ensureOffsetLength(a, offset, length);
        if (this instanceof RandomAccess) {
            while (length-- != 0) {
                this.add(index++, a[offset++]);
            }
        }
        else {
            final ByteListIterator iter = this.listIterator(index);
            while (length-- != 0) {
                iter.add(a[offset++]);
            }
        }
    }
    
    @Override
    public void addElements(final int index, final byte[] a) {
        this.addElements(index, a, 0, a.length);
    }
    
    @Override
    public void getElements(final int from, final byte[] a, int offset, int length) {
        this.ensureIndex(from);
        ByteArrays.ensureOffsetLength(a, offset, length);
        if (from + length > this.size()) {
            throw new IndexOutOfBoundsException("End index (" + (from + length) + ") is greater than list size (" + this.size() + ")");
        }
        if (this instanceof RandomAccess) {
            int current = from;
            while (length-- != 0) {
                a[offset++] = this.getByte(current++);
            }
        }
        else {
            final ByteListIterator i = this.listIterator(from);
            while (length-- != 0) {
                a[offset++] = i.nextByte();
            }
        }
    }
    
    @Override
    public void setElements(final int index, final byte[] a, final int offset, final int length) {
        this.ensureIndex(index);
        ByteArrays.ensureOffsetLength(a, offset, length);
        if (index + length > this.size()) {
            throw new IndexOutOfBoundsException("End index (" + (index + length) + ") is greater than list size (" + this.size() + ")");
        }
        if (this instanceof RandomAccess) {
            for (int i = 0; i < length; ++i) {
                this.set(i + index, a[i + offset]);
            }
        }
        else {
            final ByteListIterator iter = this.listIterator(index);
            int j = 0;
            while (j < length) {
                iter.nextByte();
                iter.set(a[offset + j++]);
            }
        }
    }
    
    @Override
    public void clear() {
        this.removeElements(0, this.size());
    }
    
    @Override
    public int hashCode() {
        final ByteIterator i = this.iterator();
        int h = 1;
        int s = this.size();
        while (s-- != 0) {
            final byte k = i.nextByte();
            h = 31 * h + k;
        }
        return h;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof List)) {
            return false;
        }
        final List<?> l = (List<?>)o;
        int s = this.size();
        if (s != l.size()) {
            return false;
        }
        if (l instanceof ByteList) {
            final ByteListIterator i1 = this.listIterator();
            final ByteListIterator i2 = ((ByteList)l).listIterator();
            while (s-- != 0) {
                if (i1.nextByte() != i2.nextByte()) {
                    return false;
                }
            }
            return true;
        }
        final ListIterator<?> i3 = this.listIterator();
        final ListIterator<?> i4 = l.listIterator();
        while (s-- != 0) {
            if (!Objects.equals(i3.next(), i4.next())) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int compareTo(final List<? extends Byte> l) {
        if (l == this) {
            return 0;
        }
        if (l instanceof ByteList) {
            final ByteListIterator i1 = this.listIterator();
            final ByteListIterator i2 = ((ByteList)l).listIterator();
            while (i1.hasNext() && i2.hasNext()) {
                final byte e1 = i1.nextByte();
                final byte e2 = i2.nextByte();
                final int r;
                if ((r = Byte.compare(e1, e2)) != 0) {
                    return r;
                }
            }
            return i2.hasNext() ? -1 : (i1.hasNext() ? 1 : 0);
        }
        final ListIterator<? extends Byte> i3 = this.listIterator();
        final ListIterator<? extends Byte> i4 = l.listIterator();
        while (i3.hasNext() && i4.hasNext()) {
            final int r;
            if ((r = ((Comparable)i3.next()).compareTo(i4.next())) != 0) {
                return r;
            }
        }
        return i4.hasNext() ? -1 : (i3.hasNext() ? 1 : 0);
    }
    
    @Override
    public void push(final byte o) {
        this.add(o);
    }
    
    @Override
    public byte popByte() {
        if (this.isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.removeByte(this.size() - 1);
    }
    
    @Override
    public byte topByte() {
        if (this.isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.getByte(this.size() - 1);
    }
    
    @Override
    public byte peekByte(final int i) {
        return this.getByte(this.size() - 1 - i);
    }
    
    @Override
    public boolean rem(final byte k) {
        final int index = this.indexOf(k);
        if (index == -1) {
            return false;
        }
        this.removeByte(index);
        return true;
    }
    
    @Override
    public byte[] toByteArray() {
        final int size = this.size();
        if (size == 0) {
            return ByteArrays.EMPTY_ARRAY;
        }
        final byte[] ret = new byte[size];
        this.getElements(0, ret, 0, size);
        return ret;
    }
    
    @Override
    public byte[] toArray(byte[] a) {
        final int size = this.size();
        if (a.length < size) {
            a = Arrays.copyOf(a, size);
        }
        this.getElements(0, a, 0, size);
        return a;
    }
    
    @Override
    public boolean addAll(int index, final ByteCollection c) {
        this.ensureIndex(index);
        final ByteIterator i = c.iterator();
        final boolean retVal = i.hasNext();
        while (i.hasNext()) {
            this.add(index++, i.nextByte());
        }
        return retVal;
    }
    
    @Override
    public boolean addAll(final ByteCollection c) {
        return this.addAll(this.size(), c);
    }
    
    @Override
    public String toString() {
        final StringBuilder s = new StringBuilder();
        final ByteIterator i = this.iterator();
        int n = this.size();
        boolean first = true;
        s.append("[");
        while (n-- != 0) {
            if (first) {
                first = false;
            }
            else {
                s.append(", ");
            }
            final byte k = i.nextByte();
            s.append(String.valueOf(k));
        }
        s.append("]");
        return s.toString();
    }
    
    static final class IndexBasedSpliterator extends ByteSpliterators.LateBindingSizeIndexBasedSpliterator
    {
        final ByteList l;
        
        IndexBasedSpliterator(final ByteList l, final int pos) {
            super(pos);
            this.l = l;
        }
        
        IndexBasedSpliterator(final ByteList l, final int pos, final int maxPos) {
            super(pos, maxPos);
            this.l = l;
        }
        
        @Override
        protected final int getMaxPosFromBackingStore() {
            return this.l.size();
        }
        
        @Override
        protected final byte get(final int i) {
            return this.l.getByte(i);
        }
        
        @Override
        protected final IndexBasedSpliterator makeForSplit(final int pos, final int maxPos) {
            return new IndexBasedSpliterator(this.l, pos, maxPos);
        }
    }
    
    public static class ByteSubList extends AbstractByteList implements Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final ByteList l;
        protected final int from;
        protected int to;
        
        public ByteSubList(final ByteList l, final int from, final int to) {
            this.l = l;
            this.from = from;
            this.to = to;
        }
        
        private boolean assertRange() {
            assert this.from <= this.l.size();
            assert this.to <= this.l.size();
            assert this.to >= this.from;
            return true;
        }
        
        @Override
        public boolean add(final byte k) {
            this.l.add(this.to, k);
            ++this.to;
            assert this.assertRange();
            return true;
        }
        
        @Override
        public void add(final int index, final byte k) {
            this.ensureIndex(index);
            this.l.add(this.from + index, k);
            ++this.to;
            assert this.assertRange();
        }
        
        @Override
        public boolean addAll(final int index, final Collection<? extends Byte> c) {
            this.ensureIndex(index);
            this.to += c.size();
            return this.l.addAll(this.from + index, c);
        }
        
        @Override
        public byte getByte(final int index) {
            this.ensureRestrictedIndex(index);
            return this.l.getByte(this.from + index);
        }
        
        @Override
        public byte removeByte(final int index) {
            this.ensureRestrictedIndex(index);
            --this.to;
            return this.l.removeByte(this.from + index);
        }
        
        @Override
        public byte set(final int index, final byte k) {
            this.ensureRestrictedIndex(index);
            return this.l.set(this.from + index, k);
        }
        
        @Override
        public int size() {
            return this.to - this.from;
        }
        
        @Override
        public void getElements(final int from, final byte[] a, final int offset, final int length) {
            this.ensureIndex(from);
            if (from + length > this.size()) {
                throw new IndexOutOfBoundsException("End index (" + from + length + ") is greater than list size (" + this.size() + ")");
            }
            this.l.getElements(this.from + from, a, offset, length);
        }
        
        @Override
        public void removeElements(final int from, final int to) {
            this.ensureIndex(from);
            this.ensureIndex(to);
            this.l.removeElements(this.from + from, this.from + to);
            this.to -= to - from;
            assert this.assertRange();
        }
        
        @Override
        public void addElements(final int index, final byte[] a, final int offset, final int length) {
            this.ensureIndex(index);
            this.l.addElements(this.from + index, a, offset, length);
            this.to += length;
            assert this.assertRange();
        }
        
        @Override
        public void setElements(final int index, final byte[] a, final int offset, final int length) {
            this.ensureIndex(index);
            this.l.setElements(this.from + index, a, offset, length);
            assert this.assertRange();
        }
        
        @Override
        public ByteListIterator listIterator(final int index) {
            this.ensureIndex(index);
            return (this.l instanceof RandomAccess) ? new RandomAccessIter(index) : new ParentWrappingIter(this.l.listIterator(index + this.from));
        }
        
        @Override
        public ByteSpliterator spliterator() {
            return (this.l instanceof RandomAccess) ? new IndexBasedSpliterator(this.l, this.from, this.to) : super.spliterator();
        }
        
        @Override
        public ByteList subList(final int from, final int to) {
            this.ensureIndex(from);
            this.ensureIndex(to);
            if (from > to) {
                throw new IllegalArgumentException("Start index (" + from + ") is greater than end index (" + to + ")");
            }
            return new ByteSubList(this, from, to);
        }
        
        @Override
        public boolean rem(final byte k) {
            final int index = this.indexOf(k);
            if (index == -1) {
                return false;
            }
            --this.to;
            this.l.removeByte(this.from + index);
            assert this.assertRange();
            return true;
        }
        
        @Override
        public boolean addAll(final int index, final ByteCollection c) {
            this.ensureIndex(index);
            return super.addAll(index, c);
        }
        
        @Override
        public boolean addAll(final int index, final ByteList l) {
            this.ensureIndex(index);
            return super.addAll(index, l);
        }
        
        private final class RandomAccessIter extends ByteIterators.AbstractIndexBasedListIterator
        {
            RandomAccessIter(final int pos) {
                super(0, pos);
            }
            
            @Override
            protected final byte get(final int i) {
                return ByteSubList.this.l.getByte(ByteSubList.this.from + i);
            }
            
            @Override
            protected final void add(final int i, final byte k) {
                ByteSubList.this.add(i, k);
            }
            
            @Override
            protected final void set(final int i, final byte k) {
                ByteSubList.this.set(i, k);
            }
            
            @Override
            protected final void remove(final int i) {
                ByteSubList.this.removeByte(i);
            }
            
            @Override
            protected final int getMaxPos() {
                return ByteSubList.this.to - ByteSubList.this.from;
            }
            
            @Override
            public void add(final byte k) {
                super.add(k);
                assert ByteSubList.this.assertRange();
            }
            
            @Override
            public void remove() {
                super.remove();
                assert ByteSubList.this.assertRange();
            }
        }
        
        private class ParentWrappingIter implements ByteListIterator
        {
            private ByteListIterator parent;
            
            ParentWrappingIter(final ByteListIterator parent) {
                this.parent = parent;
            }
            
            @Override
            public int nextIndex() {
                return this.parent.nextIndex() - ByteSubList.this.from;
            }
            
            @Override
            public int previousIndex() {
                return this.parent.previousIndex() - ByteSubList.this.from;
            }
            
            @Override
            public boolean hasNext() {
                return this.parent.nextIndex() < ByteSubList.this.to;
            }
            
            @Override
            public boolean hasPrevious() {
                return this.parent.previousIndex() >= ByteSubList.this.from;
            }
            
            @Override
            public byte nextByte() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException();
                }
                return this.parent.nextByte();
            }
            
            @Override
            public byte previousByte() {
                if (!this.hasPrevious()) {
                    throw new NoSuchElementException();
                }
                return this.parent.previousByte();
            }
            
            @Override
            public void add(final byte k) {
                this.parent.add(k);
            }
            
            @Override
            public void set(final byte k) {
                this.parent.set(k);
            }
            
            @Override
            public void remove() {
                this.parent.remove();
            }
            
            @Override
            public int back(final int n) {
                if (n < 0) {
                    throw new IllegalArgumentException("Argument must be nonnegative: " + n);
                }
                final int currentPos = this.parent.previousIndex();
                int parentNewPos = currentPos - n;
                if (parentNewPos < ByteSubList.this.from - 1) {
                    parentNewPos = ByteSubList.this.from - 1;
                }
                final int toSkip = parentNewPos - currentPos;
                return this.parent.back(toSkip);
            }
            
            @Override
            public int skip(final int n) {
                if (n < 0) {
                    throw new IllegalArgumentException("Argument must be nonnegative: " + n);
                }
                final int currentPos = this.parent.nextIndex();
                int parentNewPos = currentPos + n;
                if (parentNewPos > ByteSubList.this.to) {
                    parentNewPos = ByteSubList.this.to;
                }
                final int toSkip = parentNewPos - currentPos;
                return this.parent.skip(toSkip);
            }
        }
    }
    
    public static class ByteRandomAccessSubList extends ByteSubList implements RandomAccess
    {
        private static final long serialVersionUID = -107070782945191929L;
        
        public ByteRandomAccessSubList(final ByteList l, final int from, final int to) {
            super(l, from, to);
        }
        
        @Override
        public ByteList subList(final int from, final int to) {
            this.ensureIndex(from);
            this.ensureIndex(to);
            if (from > to) {
                throw new IllegalArgumentException("Start index (" + from + ") is greater than end index (" + to + ")");
            }
            return new ByteRandomAccessSubList(this, from, to);
        }
    }
}
