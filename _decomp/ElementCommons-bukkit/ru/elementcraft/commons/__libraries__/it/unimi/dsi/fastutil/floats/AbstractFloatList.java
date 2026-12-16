// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import java.util.Spliterator;
import java.io.Serializable;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.ListIterator;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.RandomAccess;
import java.util.Iterator;
import java.util.Collection;

public abstract class AbstractFloatList extends AbstractFloatCollection implements FloatList, FloatStack
{
    protected AbstractFloatList() {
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
    public void add(final int index, final float k) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean add(final float k) {
        this.add(this.size(), k);
        return true;
    }
    
    @Override
    public float removeFloat(final int i) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public float set(final int index, final float k) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean addAll(int index, final Collection<? extends Float> c) {
        if (c instanceof FloatCollection) {
            return this.addAll(index, (FloatCollection)c);
        }
        this.ensureIndex(index);
        final Iterator<? extends Float> i = c.iterator();
        final boolean retVal = i.hasNext();
        while (i.hasNext()) {
            this.add(index++, (float)i.next());
        }
        return retVal;
    }
    
    @Override
    public boolean addAll(final Collection<? extends Float> c) {
        return this.addAll(this.size(), c);
    }
    
    @Override
    public FloatListIterator iterator() {
        return this.listIterator();
    }
    
    @Override
    public FloatListIterator listIterator() {
        return this.listIterator(0);
    }
    
    @Override
    public FloatListIterator listIterator(final int index) {
        this.ensureIndex(index);
        return new FloatIterators.AbstractIndexBasedListIterator(0, index) {
            @Override
            protected final float get(final int i) {
                return AbstractFloatList.this.getFloat(i);
            }
            
            @Override
            protected final void add(final int i, final float k) {
                AbstractFloatList.this.add(i, k);
            }
            
            @Override
            protected final void set(final int i, final float k) {
                AbstractFloatList.this.set(i, k);
            }
            
            @Override
            protected final void remove(final int i) {
                AbstractFloatList.this.removeFloat(i);
            }
            
            @Override
            protected final int getMaxPos() {
                return AbstractFloatList.this.size();
            }
        };
    }
    
    @Override
    public boolean contains(final float k) {
        return this.indexOf(k) >= 0;
    }
    
    @Override
    public int indexOf(final float k) {
        final FloatListIterator i = this.listIterator();
        while (i.hasNext()) {
            final float e = i.nextFloat();
            if (Float.floatToIntBits(k) == Float.floatToIntBits(e)) {
                return i.previousIndex();
            }
        }
        return -1;
    }
    
    @Override
    public int lastIndexOf(final float k) {
        final FloatListIterator i = this.listIterator(this.size());
        while (i.hasPrevious()) {
            final float e = i.previousFloat();
            if (Float.floatToIntBits(k) == Float.floatToIntBits(e)) {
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
                this.add(0.0f);
            }
        }
        else {
            while (i-- != size) {
                this.removeFloat(i);
            }
        }
    }
    
    @Override
    public FloatList subList(final int from, final int to) {
        this.ensureIndex(from);
        this.ensureIndex(to);
        if (from > to) {
            throw new IndexOutOfBoundsException("Start index (" + from + ") is greater than end index (" + to + ")");
        }
        return (this instanceof RandomAccess) ? new FloatRandomAccessSubList(this, from, to) : new FloatSubList(this, from, to);
    }
    
    @Override
    public void forEach(final FloatConsumer action) {
        if (this instanceof RandomAccess) {
            for (int i = 0, max = this.size(); i < max; ++i) {
                action.accept(this.getFloat(i));
            }
        }
        else {
            super.forEach(action);
        }
    }
    
    @Override
    public void removeElements(final int from, final int to) {
        this.ensureIndex(to);
        final FloatListIterator i = this.listIterator(from);
        int n = to - from;
        if (n < 0) {
            throw new IllegalArgumentException("Start index (" + from + ") is greater than end index (" + to + ")");
        }
        while (n-- != 0) {
            i.nextFloat();
            i.remove();
        }
    }
    
    @Override
    public void addElements(int index, final float[] a, int offset, int length) {
        this.ensureIndex(index);
        FloatArrays.ensureOffsetLength(a, offset, length);
        if (this instanceof RandomAccess) {
            while (length-- != 0) {
                this.add(index++, a[offset++]);
            }
        }
        else {
            final FloatListIterator iter = this.listIterator(index);
            while (length-- != 0) {
                iter.add(a[offset++]);
            }
        }
    }
    
    @Override
    public void addElements(final int index, final float[] a) {
        this.addElements(index, a, 0, a.length);
    }
    
    @Override
    public void getElements(final int from, final float[] a, int offset, int length) {
        this.ensureIndex(from);
        FloatArrays.ensureOffsetLength(a, offset, length);
        if (from + length > this.size()) {
            throw new IndexOutOfBoundsException("End index (" + (from + length) + ") is greater than list size (" + this.size() + ")");
        }
        if (this instanceof RandomAccess) {
            int current = from;
            while (length-- != 0) {
                a[offset++] = this.getFloat(current++);
            }
        }
        else {
            final FloatListIterator i = this.listIterator(from);
            while (length-- != 0) {
                a[offset++] = i.nextFloat();
            }
        }
    }
    
    @Override
    public void setElements(final int index, final float[] a, final int offset, final int length) {
        this.ensureIndex(index);
        FloatArrays.ensureOffsetLength(a, offset, length);
        if (index + length > this.size()) {
            throw new IndexOutOfBoundsException("End index (" + (index + length) + ") is greater than list size (" + this.size() + ")");
        }
        if (this instanceof RandomAccess) {
            for (int i = 0; i < length; ++i) {
                this.set(i + index, a[i + offset]);
            }
        }
        else {
            final FloatListIterator iter = this.listIterator(index);
            int j = 0;
            while (j < length) {
                iter.nextFloat();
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
        final FloatIterator i = this.iterator();
        int h = 1;
        int s = this.size();
        while (s-- != 0) {
            final float k = i.nextFloat();
            h = 31 * h + HashCommon.float2int(k);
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
        if (l instanceof FloatList) {
            final FloatListIterator i1 = this.listIterator();
            final FloatListIterator i2 = ((FloatList)l).listIterator();
            while (s-- != 0) {
                if (i1.nextFloat() != i2.nextFloat()) {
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
    public int compareTo(final List<? extends Float> l) {
        if (l == this) {
            return 0;
        }
        if (l instanceof FloatList) {
            final FloatListIterator i1 = this.listIterator();
            final FloatListIterator i2 = ((FloatList)l).listIterator();
            while (i1.hasNext() && i2.hasNext()) {
                final float e1 = i1.nextFloat();
                final float e2 = i2.nextFloat();
                final int r;
                if ((r = Float.compare(e1, e2)) != 0) {
                    return r;
                }
            }
            return i2.hasNext() ? -1 : (i1.hasNext() ? 1 : 0);
        }
        final ListIterator<? extends Float> i3 = this.listIterator();
        final ListIterator<? extends Float> i4 = l.listIterator();
        while (i3.hasNext() && i4.hasNext()) {
            final int r;
            if ((r = ((Comparable)i3.next()).compareTo(i4.next())) != 0) {
                return r;
            }
        }
        return i4.hasNext() ? -1 : (i3.hasNext() ? 1 : 0);
    }
    
    @Override
    public void push(final float o) {
        this.add(o);
    }
    
    @Override
    public float popFloat() {
        if (this.isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.removeFloat(this.size() - 1);
    }
    
    @Override
    public float topFloat() {
        if (this.isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.getFloat(this.size() - 1);
    }
    
    @Override
    public float peekFloat(final int i) {
        return this.getFloat(this.size() - 1 - i);
    }
    
    @Override
    public boolean rem(final float k) {
        final int index = this.indexOf(k);
        if (index == -1) {
            return false;
        }
        this.removeFloat(index);
        return true;
    }
    
    @Override
    public float[] toFloatArray() {
        final int size = this.size();
        if (size == 0) {
            return FloatArrays.EMPTY_ARRAY;
        }
        final float[] ret = new float[size];
        this.getElements(0, ret, 0, size);
        return ret;
    }
    
    @Override
    public float[] toArray(float[] a) {
        final int size = this.size();
        if (a.length < size) {
            a = Arrays.copyOf(a, size);
        }
        this.getElements(0, a, 0, size);
        return a;
    }
    
    @Override
    public boolean addAll(int index, final FloatCollection c) {
        this.ensureIndex(index);
        final FloatIterator i = c.iterator();
        final boolean retVal = i.hasNext();
        while (i.hasNext()) {
            this.add(index++, i.nextFloat());
        }
        return retVal;
    }
    
    @Override
    public boolean addAll(final FloatCollection c) {
        return this.addAll(this.size(), c);
    }
    
    @Override
    public String toString() {
        final StringBuilder s = new StringBuilder();
        final FloatIterator i = this.iterator();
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
            final float k = i.nextFloat();
            s.append(String.valueOf(k));
        }
        s.append("]");
        return s.toString();
    }
    
    static final class IndexBasedSpliterator extends FloatSpliterators.LateBindingSizeIndexBasedSpliterator
    {
        final FloatList l;
        
        IndexBasedSpliterator(final FloatList l, final int pos) {
            super(pos);
            this.l = l;
        }
        
        IndexBasedSpliterator(final FloatList l, final int pos, final int maxPos) {
            super(pos, maxPos);
            this.l = l;
        }
        
        @Override
        protected final int getMaxPosFromBackingStore() {
            return this.l.size();
        }
        
        @Override
        protected final float get(final int i) {
            return this.l.getFloat(i);
        }
        
        @Override
        protected final IndexBasedSpliterator makeForSplit(final int pos, final int maxPos) {
            return new IndexBasedSpliterator(this.l, pos, maxPos);
        }
    }
    
    public static class FloatSubList extends AbstractFloatList implements Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final FloatList l;
        protected final int from;
        protected int to;
        
        public FloatSubList(final FloatList l, final int from, final int to) {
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
        public boolean add(final float k) {
            this.l.add(this.to, k);
            ++this.to;
            assert this.assertRange();
            return true;
        }
        
        @Override
        public void add(final int index, final float k) {
            this.ensureIndex(index);
            this.l.add(this.from + index, k);
            ++this.to;
            assert this.assertRange();
        }
        
        @Override
        public boolean addAll(final int index, final Collection<? extends Float> c) {
            this.ensureIndex(index);
            this.to += c.size();
            return this.l.addAll(this.from + index, c);
        }
        
        @Override
        public float getFloat(final int index) {
            this.ensureRestrictedIndex(index);
            return this.l.getFloat(this.from + index);
        }
        
        @Override
        public float removeFloat(final int index) {
            this.ensureRestrictedIndex(index);
            --this.to;
            return this.l.removeFloat(this.from + index);
        }
        
        @Override
        public float set(final int index, final float k) {
            this.ensureRestrictedIndex(index);
            return this.l.set(this.from + index, k);
        }
        
        @Override
        public int size() {
            return this.to - this.from;
        }
        
        @Override
        public void getElements(final int from, final float[] a, final int offset, final int length) {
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
        public void addElements(final int index, final float[] a, final int offset, final int length) {
            this.ensureIndex(index);
            this.l.addElements(this.from + index, a, offset, length);
            this.to += length;
            assert this.assertRange();
        }
        
        @Override
        public void setElements(final int index, final float[] a, final int offset, final int length) {
            this.ensureIndex(index);
            this.l.setElements(this.from + index, a, offset, length);
            assert this.assertRange();
        }
        
        @Override
        public FloatListIterator listIterator(final int index) {
            this.ensureIndex(index);
            return (this.l instanceof RandomAccess) ? new RandomAccessIter(index) : new ParentWrappingIter(this.l.listIterator(index + this.from));
        }
        
        @Override
        public FloatSpliterator spliterator() {
            return (this.l instanceof RandomAccess) ? new IndexBasedSpliterator(this.l, this.from, this.to) : super.spliterator();
        }
        
        @Override
        public FloatList subList(final int from, final int to) {
            this.ensureIndex(from);
            this.ensureIndex(to);
            if (from > to) {
                throw new IllegalArgumentException("Start index (" + from + ") is greater than end index (" + to + ")");
            }
            return new FloatSubList(this, from, to);
        }
        
        @Override
        public boolean rem(final float k) {
            final int index = this.indexOf(k);
            if (index == -1) {
                return false;
            }
            --this.to;
            this.l.removeFloat(this.from + index);
            assert this.assertRange();
            return true;
        }
        
        @Override
        public boolean addAll(final int index, final FloatCollection c) {
            this.ensureIndex(index);
            return super.addAll(index, c);
        }
        
        @Override
        public boolean addAll(final int index, final FloatList l) {
            this.ensureIndex(index);
            return super.addAll(index, l);
        }
        
        private final class RandomAccessIter extends FloatIterators.AbstractIndexBasedListIterator
        {
            RandomAccessIter(final int pos) {
                super(0, pos);
            }
            
            @Override
            protected final float get(final int i) {
                return FloatSubList.this.l.getFloat(FloatSubList.this.from + i);
            }
            
            @Override
            protected final void add(final int i, final float k) {
                FloatSubList.this.add(i, k);
            }
            
            @Override
            protected final void set(final int i, final float k) {
                FloatSubList.this.set(i, k);
            }
            
            @Override
            protected final void remove(final int i) {
                FloatSubList.this.removeFloat(i);
            }
            
            @Override
            protected final int getMaxPos() {
                return FloatSubList.this.to - FloatSubList.this.from;
            }
            
            @Override
            public void add(final float k) {
                super.add(k);
                assert FloatSubList.this.assertRange();
            }
            
            @Override
            public void remove() {
                super.remove();
                assert FloatSubList.this.assertRange();
            }
        }
        
        private class ParentWrappingIter implements FloatListIterator
        {
            private FloatListIterator parent;
            
            ParentWrappingIter(final FloatListIterator parent) {
                this.parent = parent;
            }
            
            @Override
            public int nextIndex() {
                return this.parent.nextIndex() - FloatSubList.this.from;
            }
            
            @Override
            public int previousIndex() {
                return this.parent.previousIndex() - FloatSubList.this.from;
            }
            
            @Override
            public boolean hasNext() {
                return this.parent.nextIndex() < FloatSubList.this.to;
            }
            
            @Override
            public boolean hasPrevious() {
                return this.parent.previousIndex() >= FloatSubList.this.from;
            }
            
            @Override
            public float nextFloat() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException();
                }
                return this.parent.nextFloat();
            }
            
            @Override
            public float previousFloat() {
                if (!this.hasPrevious()) {
                    throw new NoSuchElementException();
                }
                return this.parent.previousFloat();
            }
            
            @Override
            public void add(final float k) {
                this.parent.add(k);
            }
            
            @Override
            public void set(final float k) {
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
                if (parentNewPos < FloatSubList.this.from - 1) {
                    parentNewPos = FloatSubList.this.from - 1;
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
                if (parentNewPos > FloatSubList.this.to) {
                    parentNewPos = FloatSubList.this.to;
                }
                final int toSkip = parentNewPos - currentPos;
                return this.parent.skip(toSkip);
            }
        }
    }
    
    public static class FloatRandomAccessSubList extends FloatSubList implements RandomAccess
    {
        private static final long serialVersionUID = -107070782945191929L;
        
        public FloatRandomAccessSubList(final FloatList l, final int from, final int to) {
            super(l, from, to);
        }
        
        @Override
        public FloatList subList(final int from, final int to) {
            this.ensureIndex(from);
            this.ensureIndex(to);
            if (from > to) {
                throw new IllegalArgumentException("Start index (" + from + ") is greater than end index (" + to + ")");
            }
            return new FloatRandomAccessSubList(this, from, to);
        }
    }
}
