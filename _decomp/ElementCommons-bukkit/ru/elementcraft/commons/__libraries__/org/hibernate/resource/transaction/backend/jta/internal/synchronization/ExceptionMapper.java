// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.synchronization;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.SystemException;
import java.io.Serializable;

public interface ExceptionMapper extends Serializable
{
    RuntimeException mapStatusCheckFailure(final String p0, final SystemException p1, final SessionImplementor p2);
    
    RuntimeException mapManagedFlushFailure(final String p0, final RuntimeException p1, final SessionImplementor p2);
}
