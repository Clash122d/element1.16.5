// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.data.range;

import ru.cwcode.cwutils.numbers.Rand;
import java.io.Serializable;

record IntRange(int min, int max) implements Serializable {
    public int random() {
        return Rand.ofInt(this.min, this.max);
    }
    
    public boolean contains(final int value) {
        return value >= this.min && value <= this.max;
    }
}
