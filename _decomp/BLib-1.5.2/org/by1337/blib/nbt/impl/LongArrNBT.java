// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt.impl;

import java.util.function.Consumer;
import java.util.stream.StreamSupport;
import java.util.stream.Stream;
import java.util.Spliterator;
import org.by1337.blib.nbt.NbtType;
import java.util.Arrays;
import org.by1337.blib.nbt.NBT;

public class LongArrNBT extends NBT
{
    private final long[] value;
    
    public LongArrNBT(final long[] value) {
        this.value = value;
    }
    
    public long[] getValue() {
        return this.value;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LongArrNBT that = (LongArrNBT)o;
        return Arrays.equals(this.value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.value);
    }
    
    @Override
    public NbtType getType() {
        return NbtType.LONG_ARR;
    }
    
    @Override
    public Object getAsObject() {
        return this.value;
    }
    
    @Override
    public LongArrNBT copy() {
        return new LongArrNBT(this.value.clone());
    }
    
    public Spliterator<Long> spliterator() {
        return new SpliteratorImp();
    }
    
    public Stream<Long> stream() {
        return StreamSupport.stream(this.spliterator(), false);
    }
    
    private class SpliteratorImp implements Spliterator<Long>
    {
        private int index;
        
        private SpliteratorImp() {
            this.index = 0;
        }
        
        @Override
        public boolean tryAdvance(final Consumer<? super Long> action) {
            if (this.index < LongArrNBT.this.value.length) {
                action.accept(LongArrNBT.this.value[this.index++]);
                return true;
            }
            return false;
        }
        
        @Override
        public Spliterator<Long> trySplit() {
            final int currentSize = LongArrNBT.this.value.length - this.index;
            if (currentSize < 2) {
                return null;
            }
            final int splitSize = currentSize / 2;
            final long[] splitArray = Arrays.copyOfRange(LongArrNBT.this.value, this.index, this.index + splitSize);
            this.index += splitSize;
            return new LongArrNBT(splitArray).spliterator();
        }
        
        @Override
        public long estimateSize() {
            return LongArrNBT.this.value.length - this.index;
        }
        
        @Override
        public int characteristics() {
            return 16464;
        }
    }
}
