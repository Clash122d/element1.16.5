// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IntegralDataTypeHolder;

public final class NoopOptimizer extends AbstractOptimizer
{
    private IntegralDataTypeHolder lastSourceValue;
    
    public NoopOptimizer(final Class<?> returnClass, final int incrementSize) {
        super(returnClass, incrementSize);
    }
    
    @Override
    public Serializable generate(final AccessCallback callback) {
        final IntegralDataTypeHolder value = callback.getNextValue();
        this.lastSourceValue = value;
        return value.makeValue();
    }
    
    @Override
    public IntegralDataTypeHolder getLastSourceValue() {
        return this.lastSourceValue;
    }
    
    @Override
    public boolean applyIncrementSizeToSourceValues() {
        return this.getIncrementSize() != 0 && this.getIncrementSize() != 1;
    }
}
