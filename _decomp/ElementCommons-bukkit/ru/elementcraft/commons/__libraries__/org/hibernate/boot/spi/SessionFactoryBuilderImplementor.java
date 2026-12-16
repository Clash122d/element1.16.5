// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.SessionFactoryBuilder;

public interface SessionFactoryBuilderImplementor extends SessionFactoryBuilder
{
    void disableJtaTransactionAccess();
    
    default void disableRefreshDetachedEntity() {
    }
    
    SessionFactoryOptions buildSessionFactoryOptions();
}
