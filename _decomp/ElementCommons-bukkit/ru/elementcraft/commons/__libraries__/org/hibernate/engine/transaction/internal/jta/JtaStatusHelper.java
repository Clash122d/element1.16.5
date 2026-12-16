// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.internal.jta;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.SystemException;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransactionException;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;

public final class JtaStatusHelper
{
    private JtaStatusHelper() {
    }
    
    public static int getStatus(final UserTransaction userTransaction) {
        try {
            final int status = userTransaction.getStatus();
            if (status == 5) {
                throw new TransactionException("UserTransaction reported transaction status as unknown");
            }
            return status;
        }
        catch (final SystemException se) {
            throw new TransactionException("Could not determine transaction status", se);
        }
    }
    
    public static int getStatus(final TransactionManager transactionManager) {
        try {
            final int status = transactionManager.getStatus();
            if (status == 5) {
                throw new TransactionException("TransactionManager reported transaction status as unknwon");
            }
            return status;
        }
        catch (final SystemException se) {
            throw new TransactionException("Could not determine transaction status", se);
        }
    }
    
    public static boolean isActive(final int status) {
        return status == 0;
    }
    
    public static boolean isActive(final UserTransaction userTransaction) {
        final int status = getStatus(userTransaction);
        return isActive(status);
    }
    
    public static boolean isActive(final TransactionManager transactionManager) {
        return isActive(getStatus(transactionManager));
    }
    
    public static boolean isRollback(final int status) {
        return status == 1 || status == 9 || status == 4;
    }
    
    public static boolean isRollback(final UserTransaction userTransaction) {
        return isRollback(getStatus(userTransaction));
    }
    
    public static boolean isRollback(final TransactionManager transactionManager) {
        return isRollback(getStatus(transactionManager));
    }
    
    public static boolean isCommitted(final int status) {
        return status == 3;
    }
    
    public static boolean isCommitted(final UserTransaction userTransaction) {
        return isCommitted(getStatus(userTransaction));
    }
    
    public static boolean isCommitted(final TransactionManager transactionManager) {
        return isCommitted(getStatus(transactionManager));
    }
    
    public static boolean isMarkedForRollback(final int status) {
        return status == 1;
    }
}
