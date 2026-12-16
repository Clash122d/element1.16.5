// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;
import java.io.Serializable;

public interface TransactionManagerAccess extends Serializable
{
    TransactionManager getTransactionManager();
}
