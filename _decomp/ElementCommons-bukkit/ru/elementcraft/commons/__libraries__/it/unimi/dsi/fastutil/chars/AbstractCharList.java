// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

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

public abstract class AbstractCharList extends AbstractCharCollection implements CharList, CharStack
{
    protected AbstractCharList() {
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
    public void add(final int index, final char k) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean add(final char k) {
        this.add(this.size(), k);
        return true;
    }
    
    @Override
    public char removeChar(final int i) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public char set(final int index, final char k) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean addAll(int index, final Collection<? extends Character> c) {
        if (c instanceof CharCollection) {
            return this.addAll(index, (CharCollection)c);
        }
        this.ensureIndex(index);
        final Iterator<? extends Character> i = c.iterator();
        final boolean retVal = i.hasNext();
        while (i.hasNext()) {
            this.add(index++, (char)i.next());
        }
        return retVal;
    }
    
    @Override
    public boolean addAll(final Collection<? extends Character> c) {
        return this.addAll(this.size(), c);
    }
    
    @Override
    public CharListIterator iterator() {
        return this.listIterator();
    }
    
    @Override
    public CharListIterator listIterator() {
        return this.listIterator(0);
    }
    
    @Override
    public CharListIterator listIterator(final int index) {
        this.ensureIndex(index);
        return new CharIterators.AbstractIndexBasedListIterator(0, index) {
            @Override
            protected final char get(final int i) {
                return AbstractCharList.this.getChar(i);
            }
            
            @Override
            protected final void add(final int i, final char k) {
                AbstractCharList.this.add(i, k);
            }
            
            @Override
            protected final void set(final int i, final char k) {
                AbstractCharList.this.set(i, k);
            }
            
            @Override
            protected final void remove(final int i) {
                AbstractCharList.this.removeChar(i);
            }
            
            @Override
            protected final int getMaxPos() {
                return AbstractCharList.this.size();
            }
        };
    }
    
    @Override
    public boolean contains(final char k) {
        return this.indexOf(k) >= 0;
    }
    
    @Override
    public int indexOf(final char k) {
        final CharListIterator i = this.listIterator();
        while (i.hasNext()) {
            final char e = i.nextChar();
            if (k == e) {
                return i.previousIndex();
            }
        }
        return -1;
    }
    
    @Override
    public int lastIndexOf(final char k) {
        final CharListIterator i = this.listIterator(this.size());
        while (i.hasPrevious()) {
            final char e = i.previousChar();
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
                this.add('\0');
            }
        }
        else {
            while (i-- != size) {
                this.removeChar(i);
            }
        }
    }
    
    @Override
    public CharList subList(final int from, final int to) {
        this.ensureIndex(from);
        this.ensureIndex(to);
        if (from > to) {
            throw new IndexOutOfBoundsException("Start index (" + from + ") is greater than end index (" + to + ")");
        }
        return (this instanceof RandomAccess) ? new CharRandomAccessSubList(this, from, to) : new CharSubList(this, from, to);
    }
    
    @Override
    public void forEach(final CharConsumer action) {
        if (this instanceof RandomAccess) {
            for (int i = 0, max = this.size(); i < max; ++i) {
                action.accept(this.getChar(i));
            }
        }
        else {
            super.forEach(action);
        }
    }
    
    @Override
    public void removeElements(final int from, final int to) {
        this.ensureIndex(to);
        final CharListIterator i = this.listIterator(from);
        int n = to - from;
        if (n < 0) {
            throw new IllegalArgumentException("Start index (" + from + ") is greater than end index (" + to + ")");
        }
        while (n-- != 0) {
            i.nextChar();
            i.remove();
        }
    }
    
    @Override
    public void addElements(int index, final char[] a, int offset, int length) {
        this.ensureIndex(index);
        CharArrays.ensureOffsetLength(a, offset, length);
        if (this instanceof RandomAccess) {
            while (length-- != 0) {
                this.add(index++, a[offset++]);
            }
        }
        else {
            final CharListIterator iter = this.listIterator(index);
            while (length-- != 0) {
                iter.add(a[offset++]);
            }
        }
    }
    
    @Override
    public void addElements(final int index, final char[] a) {
        this.addElements(index, a, 0, a.length);
    }
    
    @Override
    public void getElements(final int from, final char[] a, int offset, int length) {
        this.ensureIndex(from);
        CharArrays.ensureOffsetLength(a, offset, length);
        if (from + length > this.size()) {
            throw new IndexOutOfBoundsException("End index (" + (from + length) + ") is greater than list size (" + this.size() + ")");
        }
        if (this instanceof RandomAccess) {
            int current = from;
            while (length-- != 0) {
                a[offset++] = this.getChar(current++);
            }
        }
        else {
            final CharListIterator i = this.listIterator(from);
            while (length-- != 0) {
                a[offset++] = i.nextChar();
            }
        }
    }
    
    @Override
    public void setElements(final int index, final char[] a, final int offset, final int length) {
        this.ensureIndex(index);
        CharArrays.ensureOffsetLength(a, offset, length);
        if (index + length > this.size()) {
            throw new IndexOutOfBoundsException("End index (" + (index + length) + ") is greater than list size (" + this.size() + ")");
        }
        if (this instanceof RandomAccess) {
            for (int i = 0; i < length; ++i) {
                this.set(i + index, a[i + offset]);
            }
        }
        else {
            final CharListIterator iter = this.listIterator(index);
            int j = 0;
            while (j < length) {
                iter.nextChar();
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
        final CharIterator i = this.iterator();
        int h = 1;
        int s = this.size();
        while (s-- != 0) {
            final char k = i.nextChar();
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
        if (l instanceof CharList) {
            final CharListIterator i1 = this.listIterator();
            final CharListIterator i2 = ((CharList)l).listIterator();
            while (s-- != 0) {
                if (i1.nextChar() != i2.nextChar()) {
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
    public int compareTo(final List<? extends Character> l) {
        if (l == this) {
            return 0;
        }
        if (l instanceof CharList) {
            final CharListIterator i1 = this.listIterator();
            final CharListIterator i2 = ((CharList)l).listIterator();
            while (i1.hasNext() && i2.hasNext()) {
                final char e1 = i1.nextChar();
                final char e2 = i2.nextChar();
                final int r;
                if ((r = Character.compare(e1, e2)) != 0) {
                    return r;
                }
            }
            return i2.hasNext() ? -1 : (i1.hasNext() ? 1 : 0);
        }
        final ListIterator<? extends Character> i3 = this.listIterator();
        final ListIterator<? extends Character> i4 = l.listIterator();
        while (i3.hasNext() && i4.hasNext()) {
            final int r;
            if ((r = ((Comparable)i3.next()).compareTo(i4.next())) != 0) {
                return r;
            }
        }
        return i4.hasNext() ? -1 : (i3.hasNext() ? 1 : 0);
    }
    
    @Override
    public void push(final char o) {
        this.add(o);
    }
    
    @Override
    public char popChar() {
        if (this.isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.removeChar(this.size() - 1);
    }
    
    @Override
    public char topChar() {
        if (this.isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.getChar(this.size() - 1);
    }
    
    @Override
    public char peekChar(final int i) {
        return this.getChar(this.size() - 1 - i);
    }
    
    @Override
    public boolean rem(final char k) {
        final int index = this.indexOf(k);
        if (index == -1) {
            return false;
        }
        this.removeChar(index);
        return true;
    }
    
    @Override
    public char[] toCharArray() {
        final int size = this.size();
        if (size == 0) {
            return CharArrays.EMPTY_ARRAY;
        }
        final char[] ret = new char[size];
        this.getElements(0, ret, 0, size);
        return ret;
    }
    
    @Override
    public char[] toArray(char[] a) {
        final int size = this.size();
        if (a.length < size) {
            a = Arrays.copyOf(a, size);
        }
        this.getElements(0, a, 0, size);
        return a;
    }
    
    @Override
    public boolean addAll(int index, final CharCollection c) {
        this.ensureIndex(index);
        final CharIterator i = c.iterator();
        final boolean retVal = i.hasNext();
        while (i.hasNext()) {
            this.add(index++, i.nextChar());
        }
        return retVal;
    }
    
    @Override
    public boolean addAll(final CharCollection c) {
        return this.addAll(this.size(), c);
    }
    
    @Override
    public String toString() {
        final StringBuilder s = new StringBuilder();
        final CharIterator i = this.iterator();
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
            final char k = i.nextChar();
            s.append(String.valueOf(k));
        }
        s.append("]");
        return s.toString();
    }
    
    static final class IndexBasedSpliterator extends CharSpliterators.LateBindingSizeIndexBasedSpliterator
    {
        final CharList l;
        
        IndexBasedSpliterator(final CharList l, final int pos) {
            super(pos);
            this.l = l;
        }
        
        IndexBasedSpliterator(final CharList l, final int pos, final int maxPos) {
            super(pos, maxPos);
            this.l = l;
        }
        
        @Override
        protected final int getMaxPosFromBackingStore() {
            return this.l.size();
        }
        
        @Override
        protected final char get(final int i) {
            return this.l.getChar(i);
        }
        
        @Override
        protected final IndexBasedSpliterator makeForSplit(final int pos, final int maxPos) {
            return new IndexBasedSpliterator(this.l, pos, maxPos);
        }
    }
    
    public static class CharSubList extends AbstractCharList implements Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final CharList l;
        protected final int from;
        protected int to;
        
        public CharSubList(final CharList l, final int from, final int to) {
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
        public boolean add(final char k) {
            this.l.add(this.to, k);
            ++this.to;
            assert this.assertRange();
            return true;
        }
        
        @Override
        public void add(final int index, final char k) {
            this.ensureIndex(index);
            this.l.add(this.from + index, k);
            ++this.to;
            assert this.assertRange();
        }
        
        @Override
        public boolean addAll(final int index, final Collection<? extends Character> c) {
            this.ensureIndex(index);
            this.to += c.size();
            return this.l.addAll(this.from + index, c);
        }
        
        @Override
        public char getChar(final int index) {
            this.ensureRestrictedIndex(index);
            return this.l.getChar(this.from + index);
        }
        
        @Override
        public char removeChar(final int index) {
            this.ensureRestrictedIndex(index);
            --this.to;
            return this.l.removeChar(this.from + index);
        }
        
        @Override
        public char set(final int index, final char k) {
            this.ensureRestrictedIndex(index);
            return this.l.set(this.from + index, k);
        }
        
        @Override
        public int size() {
            return this.to - this.from;
        }
        
        @Override
        public void getElements(final int from, final char[] a, final int offset, final int length) {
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
        public void addElements(final int index, final char[] a, final int offset, final int length) {
            this.ensureIndex(index);
            this.l.addElements(this.from + index, a, offset, length);
            this.to += length;
            assert this.assertRange();
        }
        
        @Override
        public void setElements(final int index, final char[] a, final int offset, final int length) {
            this.ensureIndex(index);
            this.l.setElements(this.from + index, a, offset, length);
            assert this.assertRange();
        }
        
        @Override
        public CharListIterator listIterator(final int index) {
            this.ensureIndex(index);
            return (this.l instanceof RandomAccess) ? new RandomAccessIter(index) : new ParentWrappingIter(this.l.listIterator(index + this.from));
        }
        
        @Override
        public CharSpliterator spliterator() {
            return (this.l instanceof RandomAccess) ? new IndexBasedSpliterator(this.l, this.from, this.to) : super.spliterator();
        }
        
        @Override
        public CharList subList(final int from, final int to) {
            this.ensureIndex(from);
            this.ensureIndex(to);
            if (from > to) {
                throw new IllegalArgumentException("Start index (" + from + ") is greater than end index (" + to + ")");
            }
            return new CharSubList(this, from, to);
        }
        
        @Override
        public boolean rem(final char k) {
            final int index = this.indexOf(k);
            if (index == -1) {
                return false;
            }
            --this.to;
            this.l.removeChar(this.from + index);
            assert this.assertRange();
            return true;
        }
        
        @Override
        public boolean addAll(final int index, final CharCollection c) {
            this.ensureIndex(index);
            return super.addAll(index, c);
        }
        
        @Override
        public boolean addAll(final int index, final CharList l) {
            this.ensureIndex(index);
            return super.addAll(index, l);
        }
        
        private final class RandomAccessIter extends CharIterators.AbstractIndexBasedListIterator
        {
            RandomAccessIter(final int pos) {
                super(0, pos);
            }
            
            @Override
            protected final char get(final int i) {
                return CharSubList.this.l.getChar(CharSubList.this.from + i);
            }
            
            @Override
            protected final void add(final int i, final char k) {
                CharSubList.this.add(i, k);
            }
            
            @Override
            protected final void set(final int i, final char k) {
                CharSubList.this.set(i, k);
            }
            
            @Override
            protected final void remove(final int i) {
                CharSubList.this.removeChar(i);
            }
            
            @Override
            protected final int getMaxPos() {
                return CharSubList.this.to - CharSubList.this.from;
            }
            
            @Override
            public void add(final char k) {
                super.add(k);
                assert CharSubList.this.assertRange();
            }
            
            @Override
            public void remove() {
                super.remove();
                assert CharSubList.this.assertRange();
            }
        }
        
        private class ParentWrappingIter implements CharListIterator
        {
            private CharListIterator parent;
            
            ParentWrappingIter(final CharListIterator parent) {
                this.parent = parent;
            }
            
            @Override
            public int nextIndex() {
                return this.parent.nextIndex() - CharSubList.this.from;
            }
            
            @Override
            public int previousIndex() {
                return this.parent.previousIndex() - CharSubList.this.from;
            }
            
            @Override
            public boolean hasNext() {
                return this.parent.nextIndex() < CharSubList.this.to;
            }
            
            @Override
            public boolean hasPrevious() {
                return this.parent.previousIndex() >= CharSubList.this.from;
            }
            
            @Override
            public char nextChar() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException();
                }
                return this.parent.nextChar();
            }
            
            @Override
            public char previousChar() {
                if (!this.hasPrevious()) {
                    throw new NoSuchElementException();
                }
                return this.parent.previousChar();
            }
            
            @Override
            public void add(final char k) {
                this.parent.add(k);
            }
            
            @Override
            public void set(final char k) {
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
                if (parentNewPos < CharSubList.this.from - 1) {
                    parentNewPos = CharSubList.this.from - 1;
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
                if (parentNewPos > CharSubList.this.to) {
                    parentNewPos = CharSubList.this.to;
                }
                final int toSkip = parentNewPos - currentPos;
                return this.parent.skip(toSkip);
            }
        }
    }
    
    public static class CharRandomAccessSubList extends CharSubList implements RandomAccess
    {
        private static final long serialVersionUID = -107070782945191929L;
        
        public CharRandomAccessSubList(final CharList l, final int from, final int to) {
            super(l, from, to);
        }
        
        @Override
        public CharList subList(final int from, final int to) {
            this.ensureIndex(from);
            this.ensureIndex(to);
            if (from > to) {
                throw new IllegalArgumentException("Start index (" + from + ") is greater than end index (" + to + ")");
            }
            return new CharRandomAccessSubList(this, from, to);
        }
    }
}
