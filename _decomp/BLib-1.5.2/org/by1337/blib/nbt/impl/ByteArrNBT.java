// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt.impl;

import java.util.function.Consumer;
import java.util.stream.StreamSupport;
import java.util.stream.Stream;
import java.util.Spliterator;
import java.util.Arrays;
import org.by1337.blib.nbt.NbtType;
import org.by1337.blib.nbt.NBT;

public class ByteArrNBT extends NBT
{
    private final byte[] value;
    
    public ByteArrNBT(final byte[] value) {
        this.value = value;
    }
    
    public byte[] getValue() {
        return this.value;
    }
    
    @Override
    public Object getAsObject() {
        return this.value;
    }
    
    @Override
    public ByteArrNBT copy() {
        return new ByteArrNBT(this.value.clone());
    }
    
    @Override
    public NbtType getType() {
        return NbtType.BYTE_ARR;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ByteArrNBT that = (ByteArrNBT)o;
        return Arrays.equals(this.value, that.value);
    }
    
    public Spliterator<Byte> spliterator() {
        return new SpliteratorImp();
    }
    
    public Stream<Byte> stream() {
        return StreamSupport.stream(this.spliterator(), false);
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.value);
    }
    
    private class SpliteratorImp implements Spliterator<Byte>
    {
        private int index;
        
        private SpliteratorImp() {
            this.index = 0;
        }
        
        @Override
        public boolean tryAdvance(final Consumer<? super Byte> action) {
            if (this.index < ByteArrNBT.this.value.length) {
                action.accept(ByteArrNBT.this.value[this.index++]);
                return true;
            }
            return false;
        }
        
        @Override
        public Spliterator<Byte> trySplit() {
            final int currentSize = ByteArrNBT.this.value.length - this.index;
            if (currentSize < 2) {
                return null;
            }
            final int splitSize = currentSize / 2;
            final byte[] splitArray = Arrays.copyOfRange(ByteArrNBT.this.value, this.index, this.index + splitSize);
            this.index += splitSize;
            return new ByteArrNBT(splitArray).spliterator();
        }
        
        @Override
        public long estimateSize() {
            return ByteArrNBT.this.value.length - this.index;
        }
        
        @Override
        public int characteristics() {
            return 16464;
        }
    }
}
