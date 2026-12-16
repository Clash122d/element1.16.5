// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.TransactionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.SystemException;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.synchronization.ExceptionMapper;

public class ExceptionMapperStandardImpl implements ExceptionMapper
{
    public static final ExceptionMapper INSTANCE;
    
    @Override
    public RuntimeException mapStatusCheckFailure(final String message, final SystemException systemException, final SessionImplementor sessionImplementor) {
        return new TransactionException("could not determine transaction status in beforeCompletion()", systemException);
    }
    
    @Override
    public RuntimeException mapManagedFlushFailure(final String message, final RuntimeException failure, final SessionImplementor session) {
        return failure;
    }
    
    static {
        INSTANCE = new ExceptionMapperStandardImpl();
    }
}
