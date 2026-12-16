// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import java.util.IdentityHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;

public class SimpleSqmCopyContext implements SqmCopyContext
{
    private final IdentityHashMap<Object, Object> map;
    private final SqmQuerySource querySource;
    
    public SimpleSqmCopyContext() {
        this(null);
    }
    
    public SimpleSqmCopyContext(final SqmQuerySource querySource) {
        this.map = new IdentityHashMap<Object, Object>();
        this.querySource = querySource;
    }
    
    @Override
    public <T> T getCopy(final T original) {
        return (T)this.map.get(original);
    }
    
    @Override
    public <T> T registerCopy(final T original, final T copy) {
        final Object old = this.map.put(original, copy);
        if (old != null) {
            throw new IllegalArgumentException("Already registered a copy: " + old);
        }
        return copy;
    }
    
    @Override
    public SqmQuerySource getQuerySource() {
        return this.querySource;
    }
}
