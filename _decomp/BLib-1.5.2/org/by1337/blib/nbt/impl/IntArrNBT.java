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

public class IntArrNBT extends NBT
{
    private final int[] value;
    
    public IntArrNBT(final int[] value) {
        this.value = value;
    }
    
    public int[] getValue() {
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
        final IntArrNBT intArrNBT = (IntArrNBT)o;
        return Arrays.equals(this.value, intArrNBT.value);
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.value);
    }
    
    @Override
    public NbtType getType() {
        return NbtType.INT_ARR;
    }
    
    @Override
    public Object getAsObject() {
        return this.value;
    }
    
    @Override
    public IntArrNBT copy() {
        return new IntArrNBT(this.value.clone());
    }
    
    public Spliterator<Integer> spliterator() {
        return new SpliteratorImp();
    }
    
    public Stream<Integer> stream() {
        return StreamSupport.stream(this.spliterator(), false);
    }
    
    private class SpliteratorImp implements Spliterator<Integer>
    {
        private int index;
        
        private SpliteratorImp() {
            this.index = 0;
        }
        
        @Override
        public boolean tryAdvance(final Consumer<? super Integer> action) {
            if (this.index < IntArrNBT.this.value.length) {
                action.accept(IntArrNBT.this.value[this.index++]);
                return true;
            }
            return false;
        }
        
        @Override
        public Spliterator<Integer> trySplit() {
            final int currentSize = IntArrNBT.this.value.length - this.index;
            if (currentSize < 2) {
                return null;
            }
            final int splitSize = currentSize / 2;
            final int[] splitArray = Arrays.copyOfRange(IntArrNBT.this.value, this.index, this.index + splitSize);
            this.index += splitSize;
            return new IntArrNBT(splitArray).spliterator();
        }
        
        @Override
        public long estimateSize() {
            return IntArrNBT.this.value.length - this.index;
        }
        
        @Override
        public int characteristics() {
            return 16464;
        }
    }
}
