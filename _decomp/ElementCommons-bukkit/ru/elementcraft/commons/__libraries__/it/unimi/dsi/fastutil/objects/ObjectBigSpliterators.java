// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Spliterator;
import java.util.function.Consumer;

public final class ObjectBigSpliterators
{
    public abstract static class AbstractIndexBasedSpliterator<K> extends AbstractObjectSpliterator<K>
    {
        protected long pos;
        
        protected AbstractIndexBasedSpliterator(final long initialPos) {
            this.pos = initialPos;
        }
        
        protected abstract K get(final long p0);
        
        protected abstract long getMaxPos();
        
        protected abstract ObjectSpliterator<K> makeForSplit(final long p0, final long p1);
        
        protected long computeSplitPoint() {
            return this.pos + (this.getMaxPos() - this.pos) / 2L;
        }
        
        private void splitPointCheck(final long splitPoint, final long observedMax) {
            if (splitPoint < this.pos || splitPoint > observedMax) {
                throw new IndexOutOfBoundsException("splitPoint " + splitPoint + " outside of range of current position " + this.pos + " and range end " + observedMax);
            }
        }
        
        @Override
        public int characteristics() {
            return 16464;
        }
        
        @Override
        public long estimateSize() {
            return this.getMaxPos() - this.pos;
        }
        
        @Override
        public boolean tryAdvance(final Consumer<? super K> action) {
            if (this.pos >= this.getMaxPos()) {
                return false;
            }
            action.accept(this.get(this.pos++));
            return true;
        }
        
        @Override
        public void forEachRemaining(final Consumer<? super K> action) {
            final long max = this.getMaxPos();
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
            final long max = this.getMaxPos();
            if (this.pos >= max) {
                return 0L;
            }
            final long remaining = max - this.pos;
            if (n < remaining) {
                this.pos += n;
                return n;
            }
            n = remaining;
            this.pos = max;
            return n;
        }
        
        @Override
        public ObjectSpliterator<K> trySplit() {
            final long max = this.getMaxPos();
            final long splitPoint = this.computeSplitPoint();
            if (splitPoint == this.pos || splitPoint == max) {
                return null;
            }
            this.splitPointCheck(splitPoint, max);
            final long oldPos = this.pos;
            final ObjectSpliterator<K> maybeSplit = this.makeForSplit(oldPos, splitPoint);
            if (maybeSplit != null) {
                this.pos = splitPoint;
            }
            return maybeSplit;
        }
    }
    
    public abstract static class EarlyBindingSizeIndexBasedSpliterator<K> extends AbstractIndexBasedSpliterator<K>
    {
        protected final long maxPos;
        
        protected EarlyBindingSizeIndexBasedSpliterator(final long initialPos, final long maxPos) {
            super(initialPos);
            this.maxPos = maxPos;
        }
        
        @Override
        protected final long getMaxPos() {
            return this.maxPos;
        }
    }
    
    public abstract static class LateBindingSizeIndexBasedSpliterator<K> extends AbstractIndexBasedSpliterator<K>
    {
        protected long maxPos;
        private boolean maxPosFixed;
        
        protected LateBindingSizeIndexBasedSpliterator(final long initialPos) {
            super(initialPos);
            this.maxPos = -1L;
            this.maxPosFixed = false;
        }
        
        protected LateBindingSizeIndexBasedSpliterator(final long initialPos, final long fixedMaxPos) {
            super(initialPos);
            this.maxPos = -1L;
            this.maxPos = fixedMaxPos;
            this.maxPosFixed = true;
        }
        
        protected abstract long getMaxPosFromBackingStore();
        
        @Override
        protected final long getMaxPos() {
            return this.maxPosFixed ? this.maxPos : this.getMaxPosFromBackingStore();
        }
        
        @Override
        public ObjectSpliterator<K> trySplit() {
            final ObjectSpliterator<K> maybeSplit = super.trySplit();
            if (!this.maxPosFixed && maybeSplit != null) {
                this.maxPos = this.getMaxPosFromBackingStore();
                this.maxPosFixed = true;
            }
            return maybeSplit;
        }
    }
}
