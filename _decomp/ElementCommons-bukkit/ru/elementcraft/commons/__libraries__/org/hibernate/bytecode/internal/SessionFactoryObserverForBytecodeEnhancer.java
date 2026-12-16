// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;

public final class SessionFactoryObserverForBytecodeEnhancer implements SessionFactoryObserver
{
    private final BytecodeProvider bytecodeProvider;
    
    public SessionFactoryObserverForBytecodeEnhancer(final BytecodeProvider bytecodeProvider) {
        this.bytecodeProvider = bytecodeProvider;
    }
    
    @Override
    public void sessionFactoryCreated(final SessionFactory factory) {
        this.bytecodeProvider.resetCaches();
    }
    
    @Override
    public void sessionFactoryClosing(final SessionFactory factory) {
    }
    
    @Override
    public void sessionFactoryClosed(final SessionFactory factory) {
        this.bytecodeProvider.resetCaches();
    }
}
