// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;

public interface BeforeTransactionCompletionProcess
{
    void doBeforeTransactionCompletion(final SessionImplementor p0);
}
