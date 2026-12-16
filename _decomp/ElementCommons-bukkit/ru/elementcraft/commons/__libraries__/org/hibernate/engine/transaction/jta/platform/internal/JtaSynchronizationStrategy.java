// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;
import java.io.Serializable;

public interface JtaSynchronizationStrategy extends Serializable
{
    void registerSynchronization(final Synchronization p0);
    
    boolean canRegisterSynchronization();
}
