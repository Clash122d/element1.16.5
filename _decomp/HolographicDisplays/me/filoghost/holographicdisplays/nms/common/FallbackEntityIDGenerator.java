// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.common;

import java.util.function.Supplier;

public class FallbackEntityIDGenerator implements Supplier<Integer>
{
    private static final int COUNTER_START_VALUE = -1073741824;
    private static final int COUNTER_END_VALUE = Integer.MIN_VALUE;
    private int counter;
    
    public FallbackEntityIDGenerator() {
        this.counter = -1073741824;
    }
    
    @Override
    public Integer get() {
        if (this.counter == Integer.MIN_VALUE) {
            this.counter = -1073741824;
        }
        --this.counter;
        return this.counter;
    }
}
