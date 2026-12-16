// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi;

public enum TransactionStatus
{
    NOT_ACTIVE, 
    ACTIVE, 
    COMMITTED, 
    ROLLED_BACK, 
    MARKED_ROLLBACK, 
    FAILED_COMMIT, 
    FAILED_ROLLBACK, 
    COMMITTING, 
    ROLLING_BACK;
    
    public boolean isOneOf(final TransactionStatus... statuses) {
        for (final TransactionStatus status : statuses) {
            if (this == status) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isNotOneOf(final TransactionStatus... statuses) {
        return !this.isOneOf(statuses);
    }
    
    public boolean canRollback() {
        return this.isOneOf(TransactionStatus.ACTIVE, TransactionStatus.FAILED_COMMIT, TransactionStatus.MARKED_ROLLBACK);
    }
}
