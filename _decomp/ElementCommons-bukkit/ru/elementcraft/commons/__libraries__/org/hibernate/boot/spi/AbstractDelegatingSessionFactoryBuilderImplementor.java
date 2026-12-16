// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.SessionFactoryBuilder;

public abstract class AbstractDelegatingSessionFactoryBuilderImplementor<T extends SessionFactoryBuilderImplementor> extends AbstractDelegatingSessionFactoryBuilder<T> implements SessionFactoryBuilderImplementor
{
    public AbstractDelegatingSessionFactoryBuilderImplementor(final SessionFactoryBuilderImplementor delegate) {
        super(delegate);
    }
    
    @Override
    protected SessionFactoryBuilderImplementor delegate() {
        return (SessionFactoryBuilderImplementor)super.delegate();
    }
    
    @Override
    public void disableJtaTransactionAccess() {
        this.delegate().disableJtaTransactionAccess();
    }
    
    @Override
    public SessionFactoryOptions buildSessionFactoryOptions() {
        return this.delegate().buildSessionFactoryOptions();
    }
}
