// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectations;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;

public class BasicBatchKey implements BatchKey
{
    private final String comparison;
    private final int statementCount;
    private final Expectation expectation;
    
    public BasicBatchKey(final String comparison) {
        this(comparison, Expectations.NONE);
    }
    
    public BasicBatchKey(final String comparison, final Expectation expectation) {
        this.comparison = comparison;
        this.statementCount = 1;
        this.expectation = expectation;
    }
    
    @Override
    public Expectation getExpectation() {
        return this.expectation;
    }
    
    @Override
    public int getBatchedStatementCount() {
        return this.statementCount;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BasicBatchKey that = (BasicBatchKey)o;
        return this.comparison.equals(that.comparison);
    }
    
    @Override
    public int hashCode() {
        return this.comparison.hashCode();
    }
    
    @Override
    public String toLoggableString() {
        return this.comparison;
    }
    
    @Override
    public String toString() {
        return "BasicBatchKey(" + this.comparison;
    }
}
