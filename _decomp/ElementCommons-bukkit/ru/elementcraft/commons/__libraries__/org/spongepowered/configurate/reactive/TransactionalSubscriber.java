// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive;

public interface TransactionalSubscriber<V> extends Subscriber<V>
{
    default void submit(final V item) {
        try {
            this.beginTransaction(item);
            this.commit();
        }
        catch (final TransactionFailedException ex) {
            this.rollback();
        }
        catch (final Exception ex2) {
            this.rollback();
            throw ex2;
        }
    }
    
    void beginTransaction(final V newValue) throws TransactionFailedException;
    
    void commit();
    
    void rollback();
}
