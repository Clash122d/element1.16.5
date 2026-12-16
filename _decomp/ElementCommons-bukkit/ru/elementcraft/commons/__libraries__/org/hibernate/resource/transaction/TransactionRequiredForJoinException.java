// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class TransactionRequiredForJoinException extends HibernateException
{
    public TransactionRequiredForJoinException(final String message) {
        super(message);
    }
    
    public TransactionRequiredForJoinException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
