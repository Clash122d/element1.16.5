// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharConsumer;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortConsumer;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.ByteConsumer;
import java.util.NoSuchElementException;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.Comparator;
import java.util.function.Consumer;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharSpliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortSpliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.ByteSpliterator;
import java.util.function.DoubleConsumer;
import java.util.function.DoublePredicate;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleSpliterators;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleSpliterator;
import java.util.Spliterator;

public final class FloatSpliterators
{
    static final int BASE_SPLITERATOR_CHARACTERISTICS = 256;
    public static final int COLLECTION_SPLITERATOR_CHARACTERISTICS = 320;
    public static final int LIST_SPLITERATOR_CHARACTERISTICS = 16720;
    public static final int SET_SPLITERATOR_CHARACTERISTICS = 321;
    private static final int SORTED_CHARACTERISTICS = 20;
    public static final int SORTED_SET_SPLITERATOR_CHARACTERISTICS = 341;
    public static final EmptySpliterator EMPTY_SPLITERATOR;
    
    private FloatSpliterators() {
    }
    
    public static FloatSpliterator singleton(final float element) {
        return new SingletonSpliterator(element);
    }
    
    public static FloatSpliterator singleton(final float element, final FloatComparator comparator) {
        return new SingletonSpliterator(element, comparator);
    }
    
    public static FloatSpliterator wrap(final float[] array, final int offset, final int length) {
        FloatArrays.ensureOffsetLength(array, offset, length);
        return new ArraySpliterator(array, offset, length, 0);
    }
    
    public static FloatSpliterator wrap(final float[] array) {
        return new ArraySpliterator(array, 0, array.length, 0);
    }
    
    public static FloatSpliterator wrap(final float[] array, final int offset, final int length, final int additionalCharacteristics) {
        FloatArrays.ensureOffsetLength(array, offset, length);
        return new ArraySpliterator(array, offset, length, additionalCharacteristics);
    }
    
    public static FloatSpliterator wrapPreSorted(final float[] array, final int offset, final int length, final int additionalCharacteristics, final FloatComparator comparator) {
        FloatArrays.ensureOffsetLength(array, offset, length);
        return new ArraySpliteratorWithComparator(array, offset, length, additionalCharacteristics, comparator);
    }
    
    public static FloatSpliterator wrapPreSorted(final float[] array, final int offset, final int length, final FloatComparator comparator) {
        return wrapPreSorted(array, offset, length, 0, comparator);
    }
    
    public static FloatSpliterator wrapPreSorted(final float[] array, final FloatComparator comparator) {
        return wrapPreSorted(array, 0, array.length, comparator);
    }
    
    public static FloatSpliterator asFloatSpliterator(final Spliterator i) {
        if (i instanceof FloatSpliterator) {
            return (FloatSpliterator)i;
        }
        return new SpliteratorWrapper(i);
    }
    
    public static FloatSpliterator asFloatSpliterator(final Spliterator i, final FloatComparator comparatorOverride) {
        if (i instanceof FloatSpliterator) {
            throw new IllegalArgumentException("Cannot override comparator on instance that is already a " + FloatSpliterator.class.getSimpleName());
        }
        if (i instanceof Spliterator.OfDouble) {
            return new PrimitiveSpliteratorWrapperWithComparator((Spliterator.OfDouble)i, comparatorOverride);
        }
        return new SpliteratorWrapperWithComparator(i, comparatorOverride);
    }
    
    public static FloatSpliterator narrow(final Spliterator.OfDouble i) {
        return new PrimitiveSpliteratorWrapper(i);
    }
    
    public static DoubleSpliterator widen(final FloatSpliterator i) {
        return DoubleSpliterators.wrap(i);
    }
    
    public static void onEachMatching(final FloatSpliterator spliterator, final FloatPredicate predicate, final FloatConsumer action) {
        Objects.requireNonNull(predicate);
        Objects.requireNonNull(action);
        ((Spliterator.OfPrimitive<T, FloatConsumer, T_SPLITR>)spliterator).forEachRemaining(value -> {
            if (predicate.test(value)) {
                action.accept(value);
            }
        });
    }
    
    public static void onEachMatching(final FloatSpliterator spliterator, final DoublePredicate predicate, final DoubleConsumer action) {
        Objects.requireNonNull(predicate);
        Objects.requireNonNull(action);
        ((Spliterator.OfPrimitive<T, FloatConsumer, T_SPLITR>)spliterator).forEachRemaining(value -> {
            if (predicate.test(value)) {
                action.accept(value);
            }
        });
    }
    
    public static FloatSpliterator concat(final FloatSpliterator... a) {
        return concat(a, 0, a.length);
    }
    
    public static FloatSpliterator concat(final FloatSpliterator[] a, final int offset, final int length) {
        return new SpliteratorConcatenator(a, offset, length);
    }
    
    public static FloatSpliterator asSpliterator(final FloatIterator iter, final long size, final int additionalCharacterisitcs) {
        return new SpliteratorFromIterator(iter, size, additionalCharacterisitcs);
    }
    
    public static FloatSpliterator asSpliteratorFromSorted(final FloatIterator iter, final long size, final int additionalCharacterisitcs, final FloatComparator comparator) {
        return new SpliteratorFromIteratorWithComparator(iter, size, additionalCharacterisitcs, comparator);
    }
    
    public static FloatSpliterator asSpliteratorUnknownSize(final FloatIterator iter, final int characterisitcs) {
        return new SpliteratorFromIterator(iter, characterisitcs);
    }
    
    public static FloatSpliterator asSpliteratorFromSortedUnknownSize(final FloatIterator iter, final int additionalCharacterisitcs, final FloatComparator comparator) {
        return new SpliteratorFromIteratorWithComparator(iter, additionalCharacterisitcs, comparator);
    }
    
    public static FloatIterator asIterator(final FloatSpliterator spliterator) {
        return new IteratorFromSpliterator(spliterator);
    }
    
    public static FloatSpliterator wrap(final ByteSpliterator spliterator) {
        return new ByteSpliteratorWrapper(spliterator);
    }
    
    public static FloatSpliterator wrap(final ShortSpliterator spliterator) {
        return new ShortSpliteratorWrapper(spliterator);
    }
    
    public static FloatSpliterator wrap(final CharSpliterator spliterator) {
        return new CharSpliteratorWrapper(spliterator);
    }
    
    static {
        EMPTY_SPLITERATOR = new EmptySpliterator();
    }
    
    public static class EmptySpliterator implements FloatSpliterator, Serializable, Cloneable
    {
        private static final long serialVersionUID = 8379247926738230492L;
        private static final int CHARACTERISTICS = 16448;
        
        protected EmptySpliterator() {
        }
        
        @Override
        public boolean tryAdvance(final FloatConsumer action) {
            return false;
        }
        
        @Deprecated
        @Override
        public boolean tryAdvance(final Consumer<? super Float> action) {
            return false;
        }
        
        @Override
        public FloatSpliterator trySplit() {
            return null;
        }
        
        @Override
        public long estimateSize() {
            return 0L;
        }
        
        @Override
        public int characteristics() {
            return 16448;
        }
        
        @Override
        public void forEachRemaining(final FloatConsumer action) {
        }
        
        @Deprecated
        @Override
        public void forEachRemaining(final Consumer<? super Float> action) {
        }
        
        public Object clone() {
            return FloatSpliterators.EMPTY_SPLITERATOR;
        }
        
        private Object readResolve() {
            return FloatSpliterators.EMPTY_SPLITERATOR;
        }
    }
    
    private static class SingletonSpliterator implements FloatSpliterator
    {
        private final float element;
        private final FloatComparator comparator;
        private boolean consumed;
        private static final int CHARACTERISTICS = 17749;
        
        public SingletonSpliterator(final float element) {
            this(element, null);
        }
        
        public SingletonSpliterator(final float element, final FloatComparator comparator) {
            this.consumed = false;
            this.element = element;
            this.comparator = comparator;
        }
        
        @Override
        public boolean tryAdvance(final FloatConsumer action) {
            Objects.requireNonNull(action);
            if (this.consumed) {
                return false;
            }
            this.consumed = true;
            action.accept(this.element);
            return true;
        }
        
        @Override
        public FloatSpliterator trySplit() {
            return null;
        }
        
        @Override
        public long estimateSize() {
            return this.consumed ? 0 : 1;
        }
        
        @Override
        public int characteristics() {
            return 17749;
        }
        
        @Override
        public void forEachRemaining(final FloatConsumer action) {
            Objects.requireNonNull(action);
            if (!this.consumed) {
                this.consumed = true;
                action.accept(this.element);
            }
        }
        
        @Override
        public FloatComparator getComparator() {
            return this.comparator;
        }
        
        @Override
        public long skip(final long n) {
            if (n < 0L) {
                throw new IllegalArgumentException("Argument must be nonnegative: " + n);
            }
            if (n == 0L || this.consumed) {
                return 0L;
            }
            this.consumed = true;
            return 1L;
        }
    }
    
    private static class ArraySpliterator implements FloatSpliterator
    {
        private static final int BASE_CHARACTERISTICS = 16720;
        final float[] array;
        private final int offset;
        private int length;
        private int curr;
        final int characteristics;
        
        public ArraySpliterator(final float[] array, final int offset, final int length, final int additionalCharacteristics) {
            this.array = array;
            this.offset = offset;
            this.length = length;
            this.characteristics = (0x4150 | additionalCharacteristics);
        }
        
        @Override
        public boolean tryAdvance(final FloatConsumer action) {
            if (this.curr >= this.length) {
                return false;
            }
            Objects.requireNonNull(action);
            action.accept(this.array[this.offset + this.curr++]);
            return true;
        }
        
        @Override
        public long estimateSize() {
            return this.length - this.curr;
        }
        
        @Override
        public int characteristics() {
            return this.characteristics;
        }
        
        protected ArraySpliterator makeForSplit(final int newOffset, final int newLength) {
            return new ArraySpliterator(this.array, newOffset, newLength, this.characteristics);
        }
        
        @Override
        public FloatSpliterator trySplit() {
            final int retLength = this.length - this.curr >> 1;
            if (retLength <= 1) {
                return null;
            }
            final int myNewCurr = this.curr + retLength;
            final int retOffset = this.offset + this.curr;
            this.curr = myNewCurr;
            return this.makeForSplit(retOffset, retLength);
        }
        
        @Override
        public void forEachRemaining(final FloatConsumer action) {
            Objects.requireNonNull(action);
            while (this.curr < this.length) {
                action.accept(this.array[this.offset + this.curr]);
                ++this.curr;
            }
        }
        
        @Override
        public long skip(long n) {
            if (n < 0L) {
                throw new IllegalArgumentException("Argument must be nonnegative: " + n);
            }
            if (this.curr >= this.length) {
                return 0L;
            }
            final int remaining = this.length - this.curr;
            if (n < remaining) {
                this.curr = SafeMath.safeLongToInt(this.curr + n);
                return n;
            }
            n = remaining;
            this.curr = this.length;
            return n;
        }
    }
    
    private static class ArraySpliteratorWithComparator extends ArraySpliterator
    {
        private final FloatComparator comparator;
        
        public ArraySpliteratorWithComparator(final float[] array, final int offset, final int length, final int additionalCharacteristics, final FloatComparator comparator) {
            super(array, offset, length, additionalCharacteristics | 0x14);
            this.comparator = comparator;
        }
        
        @Override
        protected ArraySpliteratorWithComparator makeForSplit(final int newOffset, final int newLength) {
            return new ArraySpliteratorWithComparator(this.array, newOffset, newLength, this.characteristics, this.comparator);
        }
        
        @Override
        public FloatComparator getComparator() {
            return this.comparator;
        }
    }
    
    private static class SpliteratorWrapper implements FloatSpliterator
    {
        final Spliterator<Float> i;
        
        public SpliteratorWrapper(final Spliterator<Float> i) {
            this.i = i;
        }
        
        @Override
        public boolean tryAdvance(final FloatConsumer action) {
            return this.i.tryAdvance(action);
        }
        
        @Deprecated
        @Override
        public boolean tryAdvance(final Consumer<? super Float> action) {
            return this.i.tryAdvance(action);
        }
        
        @Override
        public void forEachRemaining(final FloatConsumer action) {
            this.i.forEachRemaining(action);
        }
        
        @Deprecated
        @Override
        public void forEachRemaining(final Consumer<? super Float> action) {
            this.i.forEachRemaining(action);
        }
        
        @Override
        public long estimateSize() {
            return this.i.estimateSize();
        }
        
        @Override
        public int characteristics() {
            return this.i.characteristics();
        }
        
        @Override
        public FloatComparator getComparator() {
            return FloatComparators.asFloatComparator(this.i.getComparator());
        }
        
        @Override
        public FloatSpliterator trySplit() {
            final Spliterator<Float> innerSplit = this.i.trySplit();
            if (innerSplit == null) {
                return null;
            }
            return new SpliteratorWrapper(innerSplit);
        }
    }
    
    private static class SpliteratorWrapperWithComparator extends SpliteratorWrapper
    {
        final FloatComparator comparator;
        
        public SpliteratorWrapperWithComparator(final Spliterator<Float> i, final FloatComparator comparator) {
            super(i);
            this.comparator = comparator;
        }
        
        @Override
        public FloatComparator getComparator() {
            return this.comparator;
        }
        
        @Override
        public FloatSpliterator trySplit() {
            final Spliterator<Float> innerSplit = this.i.trySplit();
            if (innerSplit == null) {
                return null;
            }
            return new SpliteratorWrapperWithComparator(innerSplit, this.comparator);
        }
    }
    
    private static class PrimitiveSpliteratorWrapper implements FloatSpliterator
    {
        final Spliterator.OfDouble i;
        
        public PrimitiveSpliteratorWrapper(final Spliterator.OfDouble i) {
            this.i = i;
        }
        
        @Override
        public boolean tryAdvance(final FloatConsumer action) {
            return this.i.tryAdvance((DoubleConsumer)action);
        }
        
        @Override
        public void forEachRemaining(final FloatConsumer action) {
            this.i.forEachRemaining((DoubleConsumer)action);
        }
        
        @Override
        public long estimateSize() {
            return this.i.estimateSize();
        }
        
        @Override
        public int characteristics() {
            return this.i.characteristics();
        }
        
        @Override
        public FloatComparator getComparator() {
            final Comparator<? super Double> comp = this.i.getComparator();
            return (left, right) -> comp.compare((double)left, (double)right);
        }
        
        @Override
        public FloatSpliterator trySplit() {
            final Spliterator.OfDouble innerSplit = this.i.trySplit();
            if (innerSplit == null) {
                return null;
            }
            return new PrimitiveSpliteratorWrapper(innerSplit);
        }
    }
    
    private static class PrimitiveSpliteratorWrapperWithComparator extends PrimitiveSpliteratorWrapper
    {
        final FloatComparator comparator;
        
        public PrimitiveSpliteratorWrapperWithComparator(final Spliterator.OfDouble i, final FloatComparator comparator) {
            super(i);
            this.comparator = comparator;
        }
        
        @Override
        public FloatComparator getComparator() {
            return this.comparator;
        }
        
        @Override
        public FloatSpliterator trySplit() {
            final Spliterator.OfDouble innerSplit = this.i.trySplit();
            if (innerSplit == null) {
                return null;
            }
            return new PrimitiveSpliteratorWrapperWithComparator(innerSplit, this.comparator);
        }
    }
    
    public abstract static class AbstractIndexBasedSpliterator extends AbstractFloatSpliterator
    {
        protected int pos;
        
        protected AbstractIndexBasedSpliterator(final int initialPos) {
            this.pos = initialPos;
        }
        
        protected abstract float get(final int p0);
        
        protected abstract int getMaxPos();
        
        protected abstract FloatSpliterator makeForSplit(final int p0, final int p1);
        
        protected int computeSplitPoint() {
            return this.pos + (this.getMaxPos() - this.pos) / 2;
        }
        
        private void splitPointCheck(final int splitPoint, final int observedMax) {
            if (splitPoint < this.pos || splitPoint > observedMax) {
                throw new IndexOutOfBoundsException("splitPoint " + splitPoint + " outside of range of current position " + this.pos + " and range end " + observedMax);
            }
        }
        
        @Override
        public int characteristics() {
            return 16720;
        }
        
        @Override
        public long estimateSize() {
            return this.getMaxPos() - (long)this.pos;
        }
        
        @Override
        public boolean tryAdvance(final FloatConsumer action) {
            if (this.pos >= this.getMaxPos()) {
                return false;
            }
            action.accept(this.get(this.pos++));
            return true;
        }
        
        @Override
        public void forEachRemaining(final FloatConsumer action) {
            final int max = this.getMaxPos();
            while (this.pos < max) {
                action.accept(this.get(this.pos));
                ++this.pos;
            }
        }
        
        @Override
        public long skip(long n) {
            if (n < 0L) {
                throw new IllegalArgumentException("Argument must be nonnegative: " + n);
            }
            final int max = this.getMaxPos();
            if (this.pos >= max) {
                return 0L;
            }
            final int remaining = max - this.pos;
            if (n < remaining) {
                this.pos = SafeMath.safeLongToInt(this.pos + n);
                return n;
            }
            n = remaining;
            this.pos = max;
            return n;
        }
        
        @Override
        public FloatSpliterator trySplit() {
            final int max = this.getMaxPos();
            final int splitPoint = this.computeSplitPoint();
            if (splitPoint == this.pos || splitPoint == max) {
                return null;
            }
            this.splitPointCheck(splitPoint, max);
            final int oldPos = this.pos;
            final FloatSpliterator maybeSplit = this.makeForSplit(oldPos, splitPoint);
            if (maybeSplit != null) {
                this.pos = splitPoint;
            }
            return maybeSplit;
        }
    }
    
    public abstract static class EarlyBindingSizeIndexBasedSpliterator extends AbstractIndexBasedSpliterator
    {
        protected final int maxPos;
        
        protected EarlyBindingSizeIndexBasedSpliterator(final int initialPos, final int maxPos) {
            super(initialPos);
            this.maxPos = maxPos;
        }
        
        @Override
        protected final int getMaxPos() {
            return this.maxPos;
        }
    }
    
    public abstract static class LateBindingSizeIndexBasedSpliterator extends AbstractIndexBasedSpliterator
    {
        protected int maxPos;
        private boolean maxPosFixed;
        
        protected LateBindingSizeIndexBasedSpliterator(final int initialPos) {
            super(initialPos);
            this.maxPos = -1;
            this.maxPosFixed = false;
        }
        
        protected LateBindingSizeIndexBasedSpliterator(final int initialPos, final int fixedMaxPos) {
            super(initialPos);
            this.maxPos = -1;
            this.maxPos = fixedMaxPos;
            this.maxPosFixed = true;
        }
        
        protected abstract int getMaxPosFromBackingStore();
        
        @Override
        protected final int getMaxPos() {
            return this.maxPosFixed ? this.maxPos : this.getMaxPosFromBackingStore();
        }
        
        @Override
        public FloatSpliterator trySplit() {
            final FloatSpliterator maybeSplit = super.trySplit();
            if (!this.maxPosFixed && maybeSplit != null) {
                this.maxPos = this.getMaxPosFromBackingStore();
                this.maxPosFixed = true;
            }
            return maybeSplit;
        }
    }
    
    private static class SpliteratorConcatenator implements FloatSpliterator
    {
        private static final int EMPTY_CHARACTERISTICS = 16448;
        private static final int CHARACTERISTICS_NOT_SUPPORTED_WHILE_MULTIPLE = 5;
        final FloatSpliterator[] a;
        int offset;
        int length;
        long remainingEstimatedExceptCurrent;
        int characteristics;
        
        public SpliteratorConcatenator(final FloatSpliterator[] a, final int offset, final int length) {
            this.remainingEstimatedExceptCurrent = Long.MAX_VALUE;
            this.characteristics = 0;
            this.a = a;
            this.offset = offset;
            this.length = length;
            this.remainingEstimatedExceptCurrent = this.recomputeRemaining();
            this.characteristics = this.computeCharacteristics();
        }
        
        private long recomputeRemaining() {
            int curLength = this.length - 1;
            int curOffset = this.offset + 1;
            long result = 0L;
            while (curLength > 0) {
                final long cur = this.a[curOffset++].estimateSize();
                --curLength;
                if (cur == Long.MAX_VALUE) {
                    return Long.MAX_VALUE;
                }
                result += cur;
                if (result == Long.MAX_VALUE || result < 0L) {
                    return Long.MAX_VALUE;
                }
            }
            return result;
        }
        
        private int computeCharacteristics() {
            if (this.length <= 0) {
                return 16448;
            }
            int current = -1;
            int curLength = this.length;
            int curOffset = this.offset;
            if (curLength > 1) {
                current &= 0xFFFFFFFA;
            }
            while (curLength > 0) {
                current &= this.a[curOffset++].characteristics();
                --curLength;
            }
            return current;
        }
        
        private void advanceNextSpliterator() {
            if (this.length <= 0) {
                throw new AssertionError((Object)"advanceNextSpliterator() called with none remaining");
            }
            ++this.offset;
            --this.length;
            this.remainingEstimatedExceptCurrent = this.recomputeRemaining();
        }
        
        @Override
        public boolean tryAdvance(final FloatConsumer action) {
            boolean any = false;
            while (this.length > 0) {
                if (((Spliterator.OfPrimitive<T, FloatConsumer, T_SPLITR>)this.a[this.offset]).tryAdvance(action)) {
                    any = true;
                    break;
                }
                this.advanceNextSpliterator();
            }
            return any;
        }
        
        @Override
        public void forEachRemaining(final FloatConsumer action) {
            while (this.length > 0) {
                ((Spliterator.OfPrimitive<T, FloatConsumer, T_SPLITR>)this.a[this.offset]).forEachRemaining(action);
                this.advanceNextSpliterator();
            }
        }
        
        @Deprecated
        @Override
        public void forEachRemaining(final Consumer<? super Float> action) {
            while (this.length > 0) {
                this.a[this.offset].forEachRemaining(action);
                this.advanceNextSpliterator();
            }
        }
        
        @Override
        public long estimateSize() {
            if (this.length <= 0) {
                return 0L;
            }
            final long est = this.a[this.offset].estimateSize() + this.remainingEstimatedExceptCurrent;
            if (est < 0L) {
                return Long.MAX_VALUE;
            }
            return est;
        }
        
        @Override
        public int characteristics() {
            return this.characteristics;
        }
        
        @Override
        public FloatComparator getComparator() {
            if (this.length == 1 && (this.characteristics & 0x4) != 0x0) {
                return this.a[this.offset].getComparator();
            }
            throw new IllegalStateException();
        }
        
        @Override
        public FloatSpliterator trySplit() {
            switch (this.length) {
                case 0: {
                    return null;
                }
                case 1: {
                    final FloatSpliterator split = this.a[this.offset].trySplit();
                    this.characteristics = this.a[this.offset].characteristics();
                    return split;
                }
                case 2: {
                    final FloatSpliterator split = this.a[this.offset++];
                    --this.length;
                    this.characteristics = this.a[this.offset].characteristics();
                    this.remainingEstimatedExceptCurrent = 0L;
                    return split;
                }
                default: {
                    final int mid = this.length >> 1;
                    final int ret_offset = this.offset;
                    final int new_offset = this.offset + mid;
                    final int ret_length = mid;
                    final int new_length = this.length - mid;
                    this.offset = new_offset;
                    this.length = new_length;
                    this.remainingEstimatedExceptCurrent = this.recomputeRemaining();
                    this.characteristics = this.computeCharacteristics();
                    return new SpliteratorConcatenator(this.a, ret_offset, ret_length);
                }
            }
        }
        
        @Override
        public long skip(final long n) {
            long skipped = 0L;
            if (this.length <= 0) {
                return 0L;
            }
            while (skipped < n && this.length >= 0) {
                final long curSkipped = this.a[this.offset].skip(n - skipped);
                skipped += curSkipped;
                if (skipped < n) {
                    this.advanceNextSpliterator();
                }
            }
            return skipped;
        }
    }
    
    private static class SpliteratorFromIterator implements FloatSpliterator
    {
        private static final int BATCH_INCREMENT_SIZE = 1024;
        private static final int BATCH_MAX_SIZE = 33554432;
        private final FloatIterator iter;
        final int characteristics;
        private final boolean knownSize;
        private long size;
        private int nextBatchSize;
        private FloatSpliterator delegate;
        
        SpliteratorFromIterator(final FloatIterator iter, final int characteristics) {
            this.size = Long.MAX_VALUE;
            this.nextBatchSize = 1024;
            this.delegate = null;
            this.iter = iter;
            this.characteristics = (0x100 | characteristics);
            this.knownSize = false;
        }
        
        SpliteratorFromIterator(final FloatIterator iter, final long size, final int additionalCharacteristics) {
            this.size = Long.MAX_VALUE;
            this.nextBatchSize = 1024;
            this.delegate = null;
            this.iter = iter;
            this.knownSize = true;
            this.size = size;
            if ((additionalCharacteristics & 0x1000) != 0x0) {
                this.characteristics = (0x100 | additionalCharacteristics);
            }
            else {
                this.characteristics = (0x4140 | additionalCharacteristics);
            }
        }
        
        @Override
        public boolean tryAdvance(final FloatConsumer action) {
            if (this.delegate != null) {
                final boolean hadRemaining = ((Spliterator.OfPrimitive<T, FloatConsumer, T_SPLITR>)this.delegate).tryAdvance(action);
                if (!hadRemaining) {
                    this.delegate = null;
                }
                return hadRemaining;
            }
            if (!this.iter.hasNext()) {
                return false;
            }
            --this.size;
            action.accept(this.iter.nextFloat());
            return true;
        }
        
        @Override
        public void forEachRemaining(final FloatConsumer action) {
            if (this.delegate != null) {
                ((Spliterator.OfPrimitive<T, FloatConsumer, T_SPLITR>)this.delegate).forEachRemaining(action);
                this.delegate = null;
            }
            this.iter.forEachRemaining(action);
            this.size = 0L;
        }
        
        @Override
        public long estimateSize() {
            if (this.delegate != null) {
                return this.delegate.estimateSize();
            }
            if (!this.iter.hasNext()) {
                return 0L;
            }
            return (this.knownSize && this.size >= 0L) ? this.size : Long.MAX_VALUE;
        }
        
        @Override
        public int characteristics() {
            return this.characteristics;
        }
        
        protected FloatSpliterator makeForSplit(final float[] batch, final int len) {
            return FloatSpliterators.wrap(batch, 0, len, this.characteristics);
        }
        
        @Override
        public FloatSpliterator trySplit() {
            if (!this.iter.hasNext()) {
                return null;
            }
            int batchSizeEst;
            float[] batch;
            int actualSeen;
            for (batchSizeEst = ((this.knownSize && this.size > 0L) ? ((int)Math.min(this.nextBatchSize, this.size)) : this.nextBatchSize), batch = new float[batchSizeEst], actualSeen = 0; actualSeen < batchSizeEst && this.iter.hasNext(); batch[actualSeen++] = this.iter.nextFloat(), --this.size) {}
            if (batchSizeEst < this.nextBatchSize && this.iter.hasNext()) {
                for (batch = Arrays.copyOf(batch, this.nextBatchSize); this.iter.hasNext() && actualSeen < this.nextBatchSize; batch[actualSeen++] = this.iter.nextFloat(), --this.size) {}
            }
            this.nextBatchSize = Math.min(33554432, this.nextBatchSize + 1024);
            final FloatSpliterator split = this.makeForSplit(batch, actualSeen);
            if (!this.iter.hasNext()) {
                this.delegate = split;
                return split.trySplit();
            }
            return split;
        }
        
        @Override
        public long skip(final long n) {
            if (n < 0L) {
                throw new IllegalArgumentException("Argument must be nonnegative: " + n);
            }
            if (this.iter instanceof FloatBigListIterator) {
                final long skipped = ((FloatBigListIterator)this.iter).skip(n);
                this.size -= skipped;
                return skipped;
            }
            long skippedSoFar;
            int skipped2;
            for (skippedSoFar = 0L; skippedSoFar < n && this.iter.hasNext(); skippedSoFar += skipped2) {
                skipped2 = this.iter.skip(SafeMath.safeLongToInt(Math.min(n, 2147483647L)));
                this.size -= skipped2;
            }
            return skippedSoFar;
        }
    }
    
    private static class SpliteratorFromIteratorWithComparator extends SpliteratorFromIterator
    {
        private final FloatComparator comparator;
        
        SpliteratorFromIteratorWithComparator(final FloatIterator iter, final int additionalCharacteristics, final FloatComparator comparator) {
            super(iter, additionalCharacteristics | 0x14);
            this.comparator = comparator;
        }
        
        SpliteratorFromIteratorWithComparator(final FloatIterator iter, final long size, final int additionalCharacteristics, final FloatComparator comparator) {
            super(iter, size, additionalCharacteristics | 0x14);
            this.comparator = comparator;
        }
        
        @Override
        public FloatComparator getComparator() {
            return this.comparator;
        }
        
        @Override
        protected FloatSpliterator makeForSplit(final float[] array, final int len) {
            return FloatSpliterators.wrapPreSorted(array, 0, len, this.characteristics, this.comparator);
        }
    }
    
    private static final class IteratorFromSpliterator implements FloatIterator, FloatConsumer
    {
        private final FloatSpliterator spliterator;
        private float holder;
        private boolean hasPeeked;
        
        IteratorFromSpliterator(final FloatSpliterator spliterator) {
            this.holder = 0.0f;
            this.hasPeeked = false;
            this.spliterator = spliterator;
        }
        
        @Override
        public void accept(final float item) {
            this.holder = item;
        }
        
        @Override
        public boolean hasNext() {
            if (this.hasPeeked) {
                return true;
            }
            final boolean hadElement = ((Spliterator.OfPrimitive<T, IteratorFromSpliterator, T_SPLITR>)this.spliterator).tryAdvance(this);
            return hadElement && (this.hasPeeked = true);
        }
        
        @Override
        public float nextFloat() {
            if (this.hasPeeked) {
                this.hasPeeked = false;
                return this.holder;
            }
            final boolean hadElement = ((Spliterator.OfPrimitive<T, IteratorFromSpliterator, T_SPLITR>)this.spliterator).tryAdvance(this);
            if (!hadElement) {
                throw new NoSuchElementException();
            }
            return this.holder;
        }
        
        @Override
        public void forEachRemaining(final FloatConsumer action) {
            if (this.hasPeeked) {
                this.hasPeeked = false;
                action.accept(this.holder);
            }
            ((Spliterator.OfPrimitive<T, FloatConsumer, T_SPLITR>)this.spliterator).forEachRemaining(action);
        }
        
        @Override
        public int skip(int n) {
            if (n < 0) {
                throw new IllegalArgumentException("Argument must be nonnegative: " + n);
            }
            int skipped = 0;
            if (this.hasPeeked) {
                this.hasPeeked = false;
                this.spliterator.skip(1L);
                ++skipped;
                --n;
            }
            if (n > 0) {
                skipped += SafeMath.safeLongToInt(this.spliterator.skip(n));
            }
            return skipped;
        }
    }
    
    private static final class ByteSpliteratorWrapper implements FloatSpliterator
    {
        final ByteSpliterator spliterator;
        
        public ByteSpliteratorWrapper(final ByteSpliterator spliterator) {
            this.spliterator = spliterator;
        }
        
        @Override
        public boolean tryAdvance(final FloatConsumer action) {
            Objects.requireNonNull(action);
            final ByteSpliterator spliterator = this.spliterator;
            Objects.requireNonNull(action);
            return ((Spliterator.OfPrimitive<T, ByteConsumer, T_SPLITR>)spliterator).tryAdvance(action::accept);
        }
        
        @Override
        public void forEachRemaining(final FloatConsumer action) {
            Objects.requireNonNull(action);
            final ByteSpliterator spliterator = this.spliterator;
            Objects.requireNonNull(action);
            ((Spliterator.OfPrimitive<T, ByteConsumer, T_SPLITR>)spliterator).forEachRemaining(action::accept);
        }
        
        @Override
        public long estimateSize() {
            return this.spliterator.estimateSize();
        }
        
        @Override
        public int characteristics() {
            return this.spliterator.characteristics();
        }
        
        @Override
        public long skip(final long n) {
            return this.spliterator.skip(n);
        }
        
        @Override
        public FloatSpliterator trySplit() {
            final ByteSpliterator possibleSplit = this.spliterator.trySplit();
            if (possibleSplit == null) {
                return null;
            }
            return new ByteSpliteratorWrapper(possibleSplit);
        }
    }
    
    private static final class ShortSpliteratorWrapper implements FloatSpliterator
    {
        final ShortSpliterator spliterator;
        
        public ShortSpliteratorWrapper(final ShortSpliterator spliterator) {
            this.spliterator = spliterator;
        }
        
        @Override
        public boolean tryAdvance(final FloatConsumer action) {
            Objects.requireNonNull(action);
            final ShortSpliterator spliterator = this.spliterator;
            Objects.requireNonNull(action);
            return ((Spliterator.OfPrimitive<T, ShortConsumer, T_SPLITR>)spliterator).tryAdvance(action::accept);
        }
        
        @Override
        public void forEachRemaining(final FloatConsumer action) {
            Objects.requireNonNull(action);
            final ShortSpliterator spliterator = this.spliterator;
            Objects.requireNonNull(action);
            ((Spliterator.OfPrimitive<T, ShortConsumer, T_SPLITR>)spliterator).forEachRemaining(action::accept);
        }
        
        @Override
        public long estimateSize() {
            return this.spliterator.estimateSize();
        }
        
        @Override
        public int characteristics() {
            return this.spliterator.characteristics();
        }
        
        @Override
        public long skip(final long n) {
            return this.spliterator.skip(n);
        }
        
        @Override
        public FloatSpliterator trySplit() {
            final ShortSpliterator possibleSplit = this.spliterator.trySplit();
            if (possibleSplit == null) {
                return null;
            }
            return new ShortSpliteratorWrapper(possibleSplit);
        }
    }
    
    private static final class CharSpliteratorWrapper implements FloatSpliterator
    {
        final CharSpliterator spliterator;
        
        public CharSpliteratorWrapper(final CharSpliterator spliterator) {
            this.spliterator = spliterator;
        }
        
        @Override
        public boolean tryAdvance(final FloatConsumer action) {
            Objects.requireNonNull(action);
            final CharSpliterator spliterator = this.spliterator;
            Objects.requireNonNull(action);
            return ((Spliterator.OfPrimitive<T, CharConsumer, T_SPLITR>)spliterator).tryAdvance(action::accept);
        }
        
        @Override
        public void forEachRemaining(final FloatConsumer action) {
            Objects.requireNonNull(action);
            final CharSpliterator spliterator = this.spliterator;
            Objects.requireNonNull(action);
            ((Spliterator.OfPrimitive<T, CharConsumer, T_SPLITR>)spliterator).forEachRemaining(action::accept);
        }
        
        @Override
        public long estimateSize() {
            return this.spliterator.estimateSize();
        }
        
        @Override
        public int characteristics() {
            return this.spliterator.characteristics();
        }
        
        @Override
        public long skip(final long n) {
            return this.spliterator.skip(n);
        }
        
        @Override
        public FloatSpliterator trySplit() {
            final CharSpliterator possibleSplit = this.spliterator.trySplit();
            if (possibleSplit == null) {
                return null;
            }
            return new CharSpliteratorWrapper(possibleSplit);
        }
    }
}
