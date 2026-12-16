// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;

public abstract class FkSecondPass implements SecondPass
{
    protected SimpleValue value;
    protected AnnotatedJoinColumns columns;
    private final int uniqueCounter;
    private static final AtomicInteger globalCounter;
    
    public FkSecondPass(final SimpleValue value, final AnnotatedJoinColumns columns) {
        this.value = value;
        this.columns = columns;
        this.uniqueCounter = FkSecondPass.globalCounter.getAndIncrement();
    }
    
    public Value getValue() {
        return this.value;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FkSecondPass)) {
            return false;
        }
        final FkSecondPass that = (FkSecondPass)o;
        return this.uniqueCounter == that.uniqueCounter;
    }
    
    @Override
    public int hashCode() {
        return this.uniqueCounter;
    }
    
    public abstract String getReferencedEntityName();
    
    public abstract boolean isInPrimaryKey();
    
    static {
        globalCounter = new AtomicInteger();
    }
}
