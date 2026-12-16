// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public class BaseSessionEventListener implements SessionEventListener
{
    @Override
    public void transactionCompletion(final boolean successful) {
    }
    
    @Override
    public void jdbcConnectionAcquisitionStart() {
    }
    
    @Override
    public void jdbcConnectionAcquisitionEnd() {
    }
    
    @Override
    public void jdbcConnectionReleaseStart() {
    }
    
    @Override
    public void jdbcConnectionReleaseEnd() {
    }
    
    @Override
    public void jdbcPrepareStatementStart() {
    }
    
    @Override
    public void jdbcPrepareStatementEnd() {
    }
    
    @Override
    public void jdbcExecuteStatementStart() {
    }
    
    @Override
    public void jdbcExecuteStatementEnd() {
    }
    
    @Override
    public void jdbcExecuteBatchStart() {
    }
    
    @Override
    public void jdbcExecuteBatchEnd() {
    }
    
    @Override
    public void cachePutStart() {
    }
    
    @Override
    public void cachePutEnd() {
    }
    
    @Override
    public void cacheGetStart() {
    }
    
    @Override
    public void cacheGetEnd(final boolean hit) {
    }
    
    @Override
    public void flushStart() {
    }
    
    @Override
    public void flushEnd(final int numberOfEntities, final int numberOfCollections) {
    }
    
    @Override
    public void partialFlushStart() {
    }
    
    @Override
    public void partialFlushEnd(final int numberOfEntities, final int numberOfCollections) {
    }
    
    @Override
    public void dirtyCalculationStart() {
    }
    
    @Override
    public void dirtyCalculationEnd(final boolean dirty) {
    }
    
    @Override
    public void end() {
    }
}
