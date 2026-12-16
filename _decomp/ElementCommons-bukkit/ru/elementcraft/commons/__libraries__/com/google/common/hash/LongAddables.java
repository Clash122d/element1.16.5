// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.hash;

import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Supplier;

@ElementTypesAreNonnullByDefault
final class LongAddables
{
    private static final Supplier<LongAddable> SUPPLIER;
    
    public static LongAddable create() {
        return LongAddables.SUPPLIER.get();
    }
    
    static {
        Supplier<LongAddable> supplier;
        try {
            final LongAdder unused = new LongAdder();
            supplier = new Supplier<LongAddable>() {
                @Override
                public LongAddable get() {
                    return new LongAdder();
                }
            };
        }
        catch (final Throwable t) {
            supplier = new Supplier<LongAddable>() {
                @Override
                public LongAddable get() {
                    return new PureJavaLongAddable();
                }
            };
        }
        SUPPLIER = supplier;
    }
    
    private static final class PureJavaLongAddable extends AtomicLong implements LongAddable
    {
        @Override
        public void increment() {
            this.getAndIncrement();
        }
        
        @Override
        public void add(final long x) {
            this.getAndAdd(x);
        }
        
        @Override
        public long sum() {
            return this.get();
        }
    }
}
