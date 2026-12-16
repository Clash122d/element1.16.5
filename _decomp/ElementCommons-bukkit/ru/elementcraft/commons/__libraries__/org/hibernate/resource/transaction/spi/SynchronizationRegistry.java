// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;
import java.io.Serializable;

public interface SynchronizationRegistry extends Serializable
{
    void registerSynchronization(final Synchronization p0);
}
