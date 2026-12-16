// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.SessionBuilder;

public abstract class AbstractDelegatingSessionBuilderImplementor extends AbstractDelegatingSessionBuilder implements SessionBuilderImplementor
{
    public AbstractDelegatingSessionBuilderImplementor(final SessionBuilderImplementor delegate) {
        super(delegate);
    }
    
    @Override
    protected SessionBuilderImplementor delegate() {
        return (SessionBuilderImplementor)super.delegate();
    }
}
