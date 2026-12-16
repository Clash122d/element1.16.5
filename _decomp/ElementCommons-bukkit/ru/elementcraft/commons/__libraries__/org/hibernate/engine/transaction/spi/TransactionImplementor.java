// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.Transaction;

public interface TransactionImplementor extends Transaction
{
    boolean isActive(final boolean p0);
}
