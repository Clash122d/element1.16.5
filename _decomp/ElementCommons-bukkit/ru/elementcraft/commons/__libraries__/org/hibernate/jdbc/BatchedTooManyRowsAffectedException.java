// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jdbc;

public class BatchedTooManyRowsAffectedException extends TooManyRowsAffectedException
{
    private final int batchPosition;
    
    public BatchedTooManyRowsAffectedException(final String message, final int expectedRowCount, final int actualRowCount, final int batchPosition) {
        super(message, expectedRowCount, actualRowCount);
        this.batchPosition = batchPosition;
    }
    
    public int getBatchPosition() {
        return this.batchPosition;
    }
}
