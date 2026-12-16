// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import java.io.Serializable;

public abstract class AbstractSqmNode implements SqmNode, Serializable
{
    private final NodeBuilder builder;
    
    protected AbstractSqmNode(final NodeBuilder builder) {
        this.builder = builder;
    }
    
    @Override
    public NodeBuilder nodeBuilder() {
        return this.builder;
    }
}
