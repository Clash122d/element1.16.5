// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionSynchronizationRegistry;
import java.io.Serializable;

public interface SynchronizationRegistryAccess extends Serializable
{
    TransactionSynchronizationRegistry getSynchronizationRegistry();
}
