// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface AfterTransactionCompletionProcess
{
    void doAfterTransactionCompletion(final boolean p0, final SharedSessionContractImplementor p1);
}
