// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.TransactionManagementException;
import java.util.function.Function;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Transaction;

public class TransactionManagement
{
    public static <S> void manageTransaction(final S session, final Transaction transaction, final Consumer<S> consumer) {
        try {
            consumer.accept(session);
            commit(transaction);
        }
        catch (final RuntimeException exception) {
            rollback(transaction, exception);
            throw exception;
        }
    }
    
    public static <S, R> R manageTransaction(final S session, final Transaction transaction, final Function<S, R> function) {
        try {
            final R result = function.apply(session);
            commit(transaction);
            return result;
        }
        catch (final RuntimeException exception) {
            rollback(transaction, exception);
            throw exception;
        }
    }
    
    private static void rollback(final Transaction transaction, final RuntimeException exception) {
        if (transaction.isActive()) {
            try {
                transaction.rollback();
            }
            catch (final RuntimeException e) {
                exception.addSuppressed(e);
            }
        }
    }
    
    private static void commit(final Transaction transaction) {
        if (!transaction.isActive()) {
            throw new TransactionManagementException("Execution of action caused managed transaction to be completed");
        }
        transaction.commit();
    }
}
