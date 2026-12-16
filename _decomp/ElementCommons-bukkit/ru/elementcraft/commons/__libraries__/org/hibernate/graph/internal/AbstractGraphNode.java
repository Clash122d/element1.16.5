// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphNodeImplementor;

public abstract class AbstractGraphNode<J> implements GraphNodeImplementor<J>
{
    private final boolean mutable;
    
    public AbstractGraphNode(final boolean mutable) {
        this.mutable = mutable;
    }
    
    @Override
    public boolean isMutable() {
        return this.mutable;
    }
    
    protected void verifyMutability() {
        if (!this.isMutable()) {
            throw new IllegalStateException("Cannot mutate immutable graph node");
        }
    }
}
