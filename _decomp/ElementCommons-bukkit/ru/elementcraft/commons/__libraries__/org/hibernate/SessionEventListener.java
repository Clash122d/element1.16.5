// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.io.Serializable;

@Incubating
public interface SessionEventListener extends Serializable
{
    default void transactionCompletion(final boolean successful) {
    }
    
    default void jdbcConnectionAcquisitionStart() {
    }
    
    default void jdbcConnectionAcquisitionEnd() {
    }
    
    default void jdbcConnectionReleaseStart() {
    }
    
    default void jdbcConnectionReleaseEnd() {
    }
    
    default void jdbcPrepareStatementStart() {
    }
    
    default void jdbcPrepareStatementEnd() {
    }
    
    default void jdbcExecuteStatementStart() {
    }
    
    default void jdbcExecuteStatementEnd() {
    }
    
    default void jdbcExecuteBatchStart() {
    }
    
    default void jdbcExecuteBatchEnd() {
    }
    
    default void cachePutStart() {
    }
    
    default void cachePutEnd() {
    }
    
    default void cacheGetStart() {
    }
    
    default void cacheGetEnd(final boolean hit) {
    }
    
    default void flushStart() {
    }
    
    default void flushEnd(final int numberOfEntities, final int numberOfCollections) {
    }
    
    default void prePartialFlushStart() {
    }
    
    default void prePartialFlushEnd() {
    }
    
    default void partialFlushStart() {
    }
    
    default void partialFlushEnd(final int numberOfEntities, final int numberOfCollections) {
    }
    
    default void dirtyCalculationStart() {
    }
    
    default void dirtyCalculationEnd(final boolean dirty) {
    }
    
    default void end() {
    }
}
