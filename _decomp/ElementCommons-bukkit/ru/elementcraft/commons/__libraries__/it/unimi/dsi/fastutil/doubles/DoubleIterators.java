// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.NoSuchElementException;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.FloatIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.ByteIterator;
import java.util.Objects;
import java.util.function.DoublePredicate;
import java.util.ListIterator;
import java.util.PrimitiveIterator;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigArrays;

public final class DoubleIterators
{
    public static final EmptyIterator EMPTY_ITERATOR;
    
    private DoubleIterators() {
    }
    
    public static DoubleListIterator singleton(final double element) {
        return new SingletonIterator(element);
    }
    
    public static DoubleListIterator wrap(final double[] array, final int offset, final int length) {
        DoubleArrays.ensureOffsetLength(array, offset, length);
        return new ArrayIterator(array, offset, length);
    }
    
    public static DoubleListIterator wrap(final double[] array) {
        return new ArrayIterator(array, 0, array.length);
    }
    
    public static int unwrap(final DoubleIterator i, final double[] array, int offset, final int max) {
        if (max < 0) {
            throw new IllegalArgumentException("The maximum number of elements (" + max + ") is negative");
        }
        if (offset < 0 || offset + max > array.length) {
            throw new IllegalArgumentException();
        }
        int j = max;
        while (j-- != 0 && i.hasNext()) {
            array[offset++] = i.nextDouble();
        }
        return max - j - 1;
    }
    
    public static int unwrap(final DoubleIterator i, final double[] array) {
        return unwrap(i, array, 0, array.length);
    }
    
    public static double[] unwrap(final DoubleIterator i, int max) {
        if (max < 0) {
            throw new IllegalArgumentException("The maximum number of elements (" + max + ") is negative");
        }
        double[] array = new double[16];
        int j = 0;
        while (max-- != 0 && i.hasNext()) {
            if (j == array.length) {
                array = DoubleArrays.grow(array, j + 1);
            }
            array[j++] = i.nextDouble();
        }
        return DoubleArrays.trim(array, j);
    }
    
    public static double[] unwrap(final DoubleIterator i) {
        return unwrap(i, Integer.MAX_VALUE);
    }
    
    public static long unwrap(final DoubleIterator i, final double[][] array, long offset, final long max) {
        if (max < 0L) {
            throw new IllegalArgumentException("The maximum number of elements (" + max + ") is negative");
        }
        if (offset < 0L || offset + max > BigArrays.length(array)) {
            throw new IllegalArgumentException();
        }
        long j = max;
        while (j-- != 0L && i.hasNext()) {
            BigArrays.set(array, offset++, i.nextDouble());
        }
        return max - j - 1L;
    }
    
    public static long unwrap(final DoubleIterator i, final double[][] array) {
        return unwrap(i, array, 0L, BigArrays.length(array));
    }
    
    public static int unwrap(final DoubleIterator i, final DoubleCollection c, final int max) {
        if (max < 0) {
            throw new IllegalArgumentException("The maximum number of elements (" + max + ") is negative");
        }
        int j = max;
        while (j-- != 0 && i.hasNext()) {
            c.add(i.nextDouble());
        }
        return max - j - 1;
    }
    
    public static double[][] unwrapBig(final DoubleIterator i, long max) {
        if (max < 0L) {
            throw new IllegalArgumentException("The maximum number of elements (" + max + ") is negative");
        }
        double[][] array = DoubleBigArrays.newBigArray(16L);
        long j = 0L;
        while (max-- != 0L && i.hasNext()) {
            if (j == BigArrays.length(array)) {
                array = BigArrays.grow(array, j + 1L);
            }
            BigArrays.set(array, j++, i.nextDouble());
        }
        return BigArrays.trim(array, j);
    }
    
    public static double[][] unwrapBig(final DoubleIterator i) {
        return unwrapBig(i, Long.MAX_VALUE);
    }
    
    public static long unwrap(final DoubleIterator i, final DoubleCollection c) {
        long n = 0L;
        while (i.hasNext()) {
            c.add(i.nextDouble());
            ++n;
        }
        return n;
    }
    
    public static int pour(final DoubleIterator i, final DoubleCollection s, final int max) {
        if (max < 0) {
            throw new IllegalArgumentException("The maximum number of elements (" + max + ") is negative");
        }
        int j = max;
        while (j-- != 0 && i.hasNext()) {
            s.add(i.nextDouble());
        }
        return max - j - 1;
    }
    
    public static int pour(final DoubleIterator i, final DoubleCollection s) {
        return pour(i, s, Integer.MAX_VALUE);
    }
    
    public static DoubleList pour(final DoubleIterator i, final int max) {
        final DoubleArrayList l = new DoubleArrayList();
        pour(i, l, max);
        l.trim();
        return l;
    }
    
    public static DoubleList pour(final DoubleIterator i) {
        return pour(i, Integer.MAX_VALUE);
    }
    
    public static DoubleIterator asDoubleIterator(final Iterator i) {
        if (i instanceof DoubleIterator) {
            return (DoubleIterator)i;
        }
        if (i instanceof PrimitiveIterator.OfDouble) {
            return new PrimitiveIteratorWrapper((PrimitiveIterator.OfDouble)i);
        }
        return new IteratorWrapper(i);
    }
    
    public static DoubleListIterator asDoubleIterator(final ListIterator i) {
        if (i instanceof DoubleListIterator) {
            return (DoubleListIterator)i;
        }
        return new ListIteratorWrapper(i);
    }
    
    public static boolean any(final DoubleIterator iterator, final DoublePredicate predicate) {
        return indexOf(iterator, predicate) != -1;
    }
    
    public static boolean all(final DoubleIterator iterator, final DoublePredicate predicate) {
        Objects.requireNonNull(predicate);
        while (iterator.hasNext()) {
            if (!predicate.test(iterator.nextDouble())) {
                return false;
            }
        }
        return true;
    }
    
    public static int indexOf(final DoubleIterator iterator, final DoublePredicate predicate) {
        Objects.requireNonNull(predicate);
        int i = 0;
        while (iterator.hasNext()) {
            if (predicate.test(iterator.nextDouble())) {
                return i;
            }
            ++i;
        }
        return -1;
    }
    
    public static DoubleIterator concat(final DoubleIterator... a) {
        return concat(a, 0, a.length);
    }
    
    public static DoubleIterator concat(final DoubleIterator[] a, final int offset, final int length) {
        return new IteratorConcatenator(a, offset, length);
    }
    
    public static DoubleIterator unmodifiable(final DoubleIterator i) {
        return new UnmodifiableIterator(i);
    }
    
    public static DoubleBidirectionalIterator unmodifiable(final DoubleBidirectionalIterator i) {
        return new UnmodifiableBidirectionalIterator(i);
    }
    
    public static DoubleListIterator unmodifiable(final DoubleListIterator i) {
        return new UnmodifiableListIterator(i);
    }
    
    public static DoubleIterator wrap(final ByteIterator iterator) {
        return new ByteIteratorWrapper(iterator);
    }
    
    public static DoubleIterator wrap(final ShortIterator iterator) {
        return new ShortIteratorWrapper(iterator);
    }
    
    public static DoubleIterator wrap(final CharIterator iterator) {
        return new CharIteratorWrapper(iterator);
    }
    
    public static DoubleIterator wrap(final IntIterator iterator) {
        return new IntIteratorWrapper(iterator);
    }
    
    public static DoubleIterator wrap(final FloatIterator iterator) {
        return new FloatIteratorWrapper(iterator);
    }
    
    static {
        EMPTY_ITERATOR = new EmptyIterator();
    }
    
    public static class EmptyIterator implements DoubleListIterator, Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected EmptyIterator() {
        }
        
        @Override
        public boolean hasNext() {
            return false;
        }
        
        @Override
        public boolean hasPrevious() {
            return false;
        }
        
        @Override
        public double nextDouble() {
            throw new NoSuchElementException();
        }
        
        @Override
        public double previousDouble() {
            throw new NoSuchElementException();
        }
        
        @Override
        public int nextIndex() {
            return 0;
        }
        
        @Override
        public int previousIndex() {
            return -1;
        }
        
        @Override
        public int skip(final int n) {
            return 0;
        }
        
        @Override
        public int back(final int n) {
            return 0;
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
        }
        
        @Deprecated
        @Override
        public void forEachRemaining(final Consumer<? super Double> action) {
        }
        
        public Object clone() {
            return DoubleIterators.EMPTY_ITERATOR;
        }
        
        private Object readResolve() {
            return DoubleIterators.EMPTY_ITERATOR;
        }
    }
    
    private static class SingletonIterator implements DoubleListIterator
    {
        private final double element;
        private byte curr;
        
        public SingletonIterator(final double element) {
            this.element = element;
        }
        
        @Override
        public boolean hasNext() {
            return this.curr == 0;
        }
        
        @Override
        public boolean hasPrevious() {
            return this.curr == 1;
        }
        
        @Override
        public double nextDouble() {
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            this.curr = 1;
            return this.element;
        }
        
        @Override
        public double previousDouble() {
            if (!this.hasPrevious()) {
                throw new NoSuchElementException();
            }
            this.curr = 0;
            return this.element;
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
            Objects.requireNonNull(action);
            if (this.curr == 0) {
                action.accept(this.element);
                this.curr = 1;
            }
        }
        
        @Override
        public int nextIndex() {
            return this.curr;
        }
        
        @Override
        public int previousIndex() {
            return this.curr - 1;
        }
        
        @Override
        public int back(final int n) {
            if (n < 0) {
                throw new IllegalArgumentException("Argument must be nonnegative: " + n);
            }
            if (n == 0 || this.curr < 1) {
                return 0;
            }
            this.curr = 1;
            return 1;
        }
        
        @Override
        public int skip(final int n) {
            if (n < 0) {
                throw new IllegalArgumentException("Argument must be nonnegative: " + n);
            }
            if (n == 0 || this.curr > 0) {
                return 0;
            }
            this.curr = 0;
            return 1;
        }
    }
    
    private static class ArrayIterator implements DoubleListIterator
    {
        private final double[] array;
        private final int offset;
        private final int length;
        private int curr;
        
        public ArrayIterator(final double[] array, final int offset, final int length) {
            this.array = array;
            this.offset = offset;
            this.length = length;
        }
        
        @Override
        public boolean hasNext() {
            return this.curr < this.length;
        }
        
        @Override
        public boolean hasPrevious() {
            return this.curr > 0;
        }
        
        @Override
        public double nextDouble() {
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            return this.array[this.offset + this.curr++];
        }
        
        @Override
        public double previousDouble() {
            if (!this.hasPrevious()) {
                throw new NoSuchElementException();
            }
            final double[] array = this.array;
            final int offset = this.offset;
            final int curr = this.curr - 1;
            this.curr = curr;
            return array[offset + curr];
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
            Objects.requireNonNull(action);
            while (this.curr < this.length) {
                action.accept(this.array[this.offset + this.curr]);
                ++this.curr;
            }
        }
        
        @Override
        public int skip(int n) {
            if (n < 0) {
                throw new IllegalArgumentException("Argument must be nonnegative: " + n);
            }
            if (n <= this.length - this.curr) {
                this.curr += n;
                return n;
            }
            n = this.length - this.curr;
            this.curr = this.length;
            return n;
        }
        
        @Override
        public int back(int n) {
            if (n < 0) {
                throw new IllegalArgumentException("Argument must be nonnegative: " + n);
            }
            if (n <= this.curr) {
                this.curr -= n;
                return n;
            }
            n = this.curr;
            this.curr = 0;
            return n;
        }
        
        @Override
        public int nextIndex() {
            return this.curr;
        }
        
        @Override
        public int previousIndex() {
            return this.curr - 1;
        }
    }
    
    private static class IteratorWrapper implements DoubleIterator
    {
        final Iterator<Double> i;
        
        public IteratorWrapper(final Iterator<Double> i) {
            this.i = i;
        }
        
        @Override
        public boolean hasNext() {
            return this.i.hasNext();
        }
        
        @Override
        public void remove() {
            this.i.remove();
        }
        
        @Override
        public double nextDouble() {
            return this.i.next();
        }
        
        @Override
        public void forEachRemaining(final ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleConsumer action) {
            this.i.forEachRemaining(action);
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
            Objects.requireNonNull(action);
            final Iterator<Double> i = this.i;
            Consumer<Double> action2;
            if (action instanceof Consumer) {
                action2 = (Consumer)action;
            }
            else {
                Objects.requireNonNull(action);
                action2 = action::accept;
            }
            i.forEachRemaining(action2);
        }
        
        @Deprecated
        @Override
        public void forEachRemaining(final Consumer<? super Double> action) {
            this.i.forEachRemaining(action);
        }
    }
    
    private static class PrimitiveIteratorWrapper implements DoubleIterator
    {
        final PrimitiveIterator.OfDouble i;
        
        public PrimitiveIteratorWrapper(final PrimitiveIterator.OfDouble i) {
            this.i = i;
        }
        
        @Override
        public boolean hasNext() {
            return this.i.hasNext();
        }
        
        @Override
        public void remove() {
            this.i.remove();
        }
        
        @Override
        public double nextDouble() {
            return this.i.nextDouble();
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
            this.i.forEachRemaining(action);
        }
    }
    
    private static class ListIteratorWrapper implements DoubleListIterator
    {
        final ListIterator<Double> i;
        
        public ListIteratorWrapper(final ListIterator<Double> i) {
            this.i = i;
        }
        
        @Override
        public boolean hasNext() {
            return this.i.hasNext();
        }
        
        @Override
        public boolean hasPrevious() {
            return this.i.hasPrevious();
        }
        
        @Override
        public int nextIndex() {
            return this.i.nextIndex();
        }
        
        @Override
        public int previousIndex() {
            return this.i.previousIndex();
        }
        
        @Override
        public void set(final double k) {
            this.i.set(k);
        }
        
        @Override
        public void add(final double k) {
            this.i.add(k);
        }
        
        @Override
        public void remove() {
            this.i.remove();
        }
        
        @Override
        public double nextDouble() {
            return this.i.next();
        }
        
        @Override
        public double previousDouble() {
            return this.i.previous();
        }
        
        @Override
        public void forEachRemaining(final ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleConsumer action) {
            this.i.forEachRemaining(action);
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
            Objects.requireNonNull(action);
            final ListIterator<Double> i = this.i;
            Consumer<Double> action2;
            if (action instanceof Consumer) {
                action2 = (Consumer)action;
            }
            else {
                Objects.requireNonNull(action);
                action2 = action::accept;
            }
            i.forEachRemaining(action2);
        }
        
        @Deprecated
        @Override
        public void forEachRemaining(final Consumer<? super Double> action) {
            this.i.forEachRemaining(action);
        }
    }
    
    public abstract static class AbstractIndexBasedIterator extends AbstractDoubleIterator
    {
        protected final int minPos;
        protected int pos;
        protected int lastReturned;
        
        protected AbstractIndexBasedIterator(final int minPos, final int initialPos) {
            this.minPos = minPos;
            this.pos = initialPos;
        }
        
        protected abstract double get(final int p0);
        
        protected abstract void remove(final int p0);
        
        protected abstract int getMaxPos();
        
        @Override
        public boolean hasNext() {
            return this.pos < this.getMaxPos();
        }
        
        @Override
        public double nextDouble() {
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            final int lastReturned = this.pos++;
            this.lastReturned = lastReturned;
            return this.get(lastReturned);
        }
        
        @Override
        public void remove() {
            if (this.lastReturned == -1) {
                throw new IllegalStateException();
            }
            this.remove(this.lastReturned);
            if (this.lastReturned < this.pos) {
                --this.pos;
            }
            this.lastReturned = -1;
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
            while (this.pos < this.getMaxPos()) {
                final int lastReturned = this.pos++;
                this.lastReturned = lastReturned;
                action.accept(this.get(lastReturned));
            }
        }
        
        @Override
        public int skip(int n) {
            if (n < 0) {
                throw new IllegalArgumentException("Argument must be nonnegative: " + n);
            }
            final int max = this.getMaxPos();
            final int remaining = max - this.pos;
            if (n < remaining) {
                this.pos += n;
            }
            else {
                n = remaining;
                this.pos = max;
            }
            this.lastReturned = this.pos - 1;
            return n;
        }
    }
    
    public abstract static class AbstractIndexBasedListIterator extends AbstractIndexBasedIterator implements DoubleListIterator
    {
        protected AbstractIndexBasedListIterator(final int minPos, final int initialPos) {
            super(minPos, initialPos);
        }
        
        protected abstract void add(final int p0, final double p1);
        
        protected abstract void set(final int p0, final double p1);
        
        @Override
        public boolean hasPrevious() {
            return this.pos > this.minPos;
        }
        
        @Override
        public double previousDouble() {
            if (!this.hasPrevious()) {
                throw new NoSuchElementException();
            }
            final int n = this.pos - 1;
            this.pos = n;
            this.lastReturned = n;
            return this.get(n);
        }
        
        @Override
        public int nextIndex() {
            return this.pos;
        }
        
        @Override
        public int previousIndex() {
            return this.pos - 1;
        }
        
        @Override
        public void add(final double k) {
            this.add(this.pos++, k);
            this.lastReturned = -1;
        }
        
        @Override
        public void set(final double k) {
            if (this.lastReturned == -1) {
                throw new IllegalStateException();
            }
            this.set(this.lastReturned, k);
        }
        
        @Override
        public int back(int n) {
            if (n < 0) {
                throw new IllegalArgumentException("Argument must be nonnegative: " + n);
            }
            final int remaining = this.pos - this.minPos;
            if (n < remaining) {
                this.pos -= n;
            }
            else {
                n = remaining;
                this.pos = this.minPos;
            }
            this.lastReturned = this.pos;
            return n;
        }
    }
    
    private static class IteratorConcatenator implements DoubleIterator
    {
        final DoubleIterator[] a;
        int offset;
        int length;
        int lastOffset;
        
        public IteratorConcatenator(final DoubleIterator[] a, final int offset, final int length) {
            this.lastOffset = -1;
            this.a = a;
            this.offset = offset;
            this.length = length;
            this.advance();
        }
        
        private void advance() {
            while (this.length != 0 && !this.a[this.offset].hasNext()) {
                --this.length;
                ++this.offset;
            }
        }
        
        @Override
        public boolean hasNext() {
            return this.length > 0;
        }
        
        @Override
        public double nextDouble() {
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            final DoubleIterator[] a = this.a;
            final int offset = this.offset;
            this.lastOffset = offset;
            final double next = a[offset].nextDouble();
            this.advance();
            return next;
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
            while (this.length > 0) {
                final DoubleIterator[] a = this.a;
                final int offset = this.offset;
                this.lastOffset = offset;
                a[offset].forEachRemaining(action);
                this.advance();
            }
        }
        
        @Deprecated
        @Override
        public void forEachRemaining(final Consumer<? super Double> action) {
            while (this.length > 0) {
                final DoubleIterator[] a = this.a;
                final int offset = this.offset;
                this.lastOffset = offset;
                a[offset].forEachRemaining(action);
                this.advance();
            }
        }
        
        @Override
        public void remove() {
            if (this.lastOffset == -1) {
                throw new IllegalStateException();
            }
            this.a[this.lastOffset].remove();
        }
        
        @Override
        public int skip(final int n) {
            if (n < 0) {
                throw new IllegalArgumentException("Argument must be nonnegative: " + n);
            }
            this.lastOffset = -1;
            int skipped = 0;
            while (skipped < n && this.length != 0) {
                skipped += this.a[this.offset].skip(n - skipped);
                if (this.a[this.offset].hasNext()) {
                    break;
                }
                --this.length;
                ++this.offset;
            }
            return skipped;
        }
    }
    
    public static class UnmodifiableIterator implements DoubleIterator
    {
        protected final DoubleIterator i;
        
        public UnmodifiableIterator(final DoubleIterator i) {
            this.i = i;
        }
        
        @Override
        public boolean hasNext() {
            return this.i.hasNext();
        }
        
        @Override
        public double nextDouble() {
            return this.i.nextDouble();
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
            this.i.forEachRemaining(action);
        }
        
        @Deprecated
        @Override
        public void forEachRemaining(final Consumer<? super Double> action) {
            this.i.forEachRemaining(action);
        }
    }
    
    public static class UnmodifiableBidirectionalIterator implements DoubleBidirectionalIterator
    {
        protected final DoubleBidirectionalIterator i;
        
        public UnmodifiableBidirectionalIterator(final DoubleBidirectionalIterator i) {
            this.i = i;
        }
        
        @Override
        public boolean hasNext() {
            return this.i.hasNext();
        }
        
        @Override
        public boolean hasPrevious() {
            return this.i.hasPrevious();
        }
        
        @Override
        public double nextDouble() {
            return this.i.nextDouble();
        }
        
        @Override
        public double previousDouble() {
            return this.i.previousDouble();
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
            this.i.forEachRemaining(action);
        }
        
        @Deprecated
        @Override
        public void forEachRemaining(final Consumer<? super Double> action) {
            this.i.forEachRemaining(action);
        }
    }
    
    public static class UnmodifiableListIterator implements DoubleListIterator
    {
        protected final DoubleListIterator i;
        
        public UnmodifiableListIterator(final DoubleListIterator i) {
            this.i = i;
        }
        
        @Override
        public boolean hasNext() {
            return this.i.hasNext();
        }
        
        @Override
        public boolean hasPrevious() {
            return this.i.hasPrevious();
        }
        
        @Override
        public double nextDouble() {
            return this.i.nextDouble();
        }
        
        @Override
        public double previousDouble() {
            return this.i.previousDouble();
        }
        
        @Override
        public int nextIndex() {
            return this.i.nextIndex();
        }
        
        @Override
        public int previousIndex() {
            return this.i.previousIndex();
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
            this.i.forEachRemaining(action);
        }
        
        @Deprecated
        @Override
        public void forEachRemaining(final Consumer<? super Double> action) {
            this.i.forEachRemaining(action);
        }
    }
    
    private static final class ByteIteratorWrapper implements DoubleIterator
    {
        final ByteIterator iterator;
        
        public ByteIteratorWrapper(final ByteIterator iterator) {
            this.iterator = iterator;
        }
        
        @Override
        public boolean hasNext() {
            return this.iterator.hasNext();
        }
        
        @Deprecated
        @Override
        public Double next() {
            return (double)this.iterator.nextByte();
        }
        
        @Override
        public double nextDouble() {
            return this.iterator.nextByte();
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
            Objects.requireNonNull(action);
            final ByteIterator iterator = this.iterator;
            Objects.requireNonNull(action);
            iterator.forEachRemaining(action::accept);
        }
        
        @Override
        public void remove() {
            this.iterator.remove();
        }
        
        @Override
        public int skip(final int n) {
            return this.iterator.skip(n);
        }
    }
    
    private static final class ShortIteratorWrapper implements DoubleIterator
    {
        final ShortIterator iterator;
        
        public ShortIteratorWrapper(final ShortIterator iterator) {
            this.iterator = iterator;
        }
        
        @Override
        public boolean hasNext() {
            return this.iterator.hasNext();
        }
        
        @Deprecated
        @Override
        public Double next() {
            return (double)this.iterator.nextShort();
        }
        
        @Override
        public double nextDouble() {
            return this.iterator.nextShort();
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
            Objects.requireNonNull(action);
            final ShortIterator iterator = this.iterator;
            Objects.requireNonNull(action);
            iterator.forEachRemaining(action::accept);
        }
        
        @Override
        public void remove() {
            this.iterator.remove();
        }
        
        @Override
        public int skip(final int n) {
            return this.iterator.skip(n);
        }
    }
    
    private static final class CharIteratorWrapper implements DoubleIterator
    {
        final CharIterator iterator;
        
        public CharIteratorWrapper(final CharIterator iterator) {
            this.iterator = iterator;
        }
        
        @Override
        public boolean hasNext() {
            return this.iterator.hasNext();
        }
        
        @Deprecated
        @Override
        public Double next() {
            return (double)this.iterator.nextChar();
        }
        
        @Override
        public double nextDouble() {
            return this.iterator.nextChar();
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
            Objects.requireNonNull(action);
            final CharIterator iterator = this.iterator;
            Objects.requireNonNull(action);
            iterator.forEachRemaining(action::accept);
        }
        
        @Override
        public void remove() {
            this.iterator.remove();
        }
        
        @Override
        public int skip(final int n) {
            return this.iterator.skip(n);
        }
    }
    
    private static final class IntIteratorWrapper implements DoubleIterator
    {
        final IntIterator iterator;
        
        public IntIteratorWrapper(final IntIterator iterator) {
            this.iterator = iterator;
        }
        
        @Override
        public boolean hasNext() {
            return this.iterator.hasNext();
        }
        
        @Deprecated
        @Override
        public Double next() {
            return (double)this.iterator.nextInt();
        }
        
        @Override
        public double nextDouble() {
            return this.iterator.nextInt();
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
            Objects.requireNonNull(action);
            final IntIterator iterator = this.iterator;
            Objects.requireNonNull(action);
            iterator.forEachRemaining(action::accept);
        }
        
        @Override
        public void remove() {
            this.iterator.remove();
        }
        
        @Override
        public int skip(final int n) {
            return this.iterator.skip(n);
        }
    }
    
    private static final class FloatIteratorWrapper implements DoubleIterator
    {
        final FloatIterator iterator;
        
        public FloatIteratorWrapper(final FloatIterator iterator) {
            this.iterator = iterator;
        }
        
        @Override
        public boolean hasNext() {
            return this.iterator.hasNext();
        }
        
        @Deprecated
        @Override
        public Double next() {
            return (double)this.iterator.nextFloat();
        }
        
        @Override
        public double nextDouble() {
            return this.iterator.nextFloat();
        }
        
        @Override
        public void forEachRemaining(final DoubleConsumer action) {
            Objects.requireNonNull(action);
            final FloatIterator iterator = this.iterator;
            Objects.requireNonNull(action);
            iterator.forEachRemaining(action::accept);
        }
        
        @Override
        public void remove() {
            this.iterator.remove();
        }
        
        @Override
        public int skip(final int n) {
            return this.iterator.skip(n);
        }
    }
}
