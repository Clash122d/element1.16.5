// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.SystemException;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.synchronization.ExceptionMapper;

public class ExceptionMapperLegacyJpaImpl implements ExceptionMapper
{
    public static final ExceptionMapperLegacyJpaImpl INSTANCE;
    
    @Override
    public RuntimeException mapStatusCheckFailure(final String message, final SystemException systemException, final SessionImplementor session) {
        throw new PersistenceException(message, systemException);
    }
    
    @Override
    public RuntimeException mapManagedFlushFailure(final String message, final RuntimeException failure, final SessionImplementor session) {
        if (failure instanceof HibernateException) {
            throw session.getExceptionConverter().convert(failure);
        }
        if (failure instanceof PersistenceException) {
            throw failure;
        }
        throw new PersistenceException(message, failure);
    }
    
    static {
        INSTANCE = new ExceptionMapperLegacyJpaImpl();
    }
}
