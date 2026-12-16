// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.data.range;

import ru.cwcode.cwutils.numbers.Rand;
import java.io.Serializable;

record DoubleRange(double min, double max) implements Serializable {
    public double random() {
        return Rand.ofDouble(this.min, this.max);
    }
    
    public boolean contains(final double value) {
        return value >= this.min && value <= this.max;
    }
}
