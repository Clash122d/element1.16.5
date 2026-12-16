// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.BaseSessionEventListener;

public class StatisticalLoggingSessionEventListener extends BaseSessionEventListener
{
    private static final Logger log;
    private int jdbcConnectionAcquisitionCount;
    private long jdbcConnectionAcquisitionTime;
    private int jdbcConnectionReleaseCount;
    private long jdbcConnectionReleaseTime;
    private int jdbcPrepareStatementCount;
    private long jdbcPrepareStatementTime;
    private int jdbcExecuteStatementCount;
    private long jdbcExecuteStatementTime;
    private int jdbcExecuteBatchCount;
    private long jdbcExecuteBatchTime;
    private int cachePutCount;
    private long cachePutTime;
    private int cacheHitCount;
    private long cacheHitTime;
    private int cacheMissCount;
    private long cacheMissTime;
    private int flushCount;
    private long flushEntityCount;
    private long flushCollectionCount;
    private long flushTime;
    private int partialFlushCount;
    private long partialFlushEntityCount;
    private long partialFlushCollectionCount;
    private long partialFlushTime;
    private int prePartialFlushCount;
    private long prePartialFlushTime;
    private long jdbcConnectionAcquisitionStart;
    private long jdbcConnectionReleaseStart;
    private long jdbcPrepStart;
    private long jdbcExecutionStart;
    private long jdbcBatchExecutionStart;
    private long cachePutStart;
    private long cacheGetStart;
    private long flushStart;
    private long partialFlushStart;
    private long prePartialFlushStart;
    
    public StatisticalLoggingSessionEventListener() {
        this.jdbcConnectionAcquisitionStart = -1L;
        this.jdbcConnectionReleaseStart = -1L;
        this.jdbcPrepStart = -1L;
        this.jdbcExecutionStart = -1L;
        this.jdbcBatchExecutionStart = -1L;
        this.cachePutStart = -1L;
        this.cacheGetStart = -1L;
        this.flushStart = -1L;
        this.partialFlushStart = -1L;
        this.prePartialFlushStart = -1L;
    }
    
    public static boolean isLoggingEnabled() {
        return StatisticalLoggingSessionEventListener.log.isInfoEnabled();
    }
    
    @Override
    public void jdbcConnectionAcquisitionStart() {
        assert this.jdbcConnectionAcquisitionStart < 0L : "Nested calls to jdbcConnectionAcquisitionStart";
        this.jdbcConnectionAcquisitionStart = System.nanoTime();
    }
    
    @Override
    public void jdbcConnectionAcquisitionEnd() {
        assert this.jdbcConnectionAcquisitionStart > 0L : "Unexpected call to jdbcConnectionAcquisitionEnd; expecting jdbcConnectionAcquisitionStart";
        ++this.jdbcConnectionAcquisitionCount;
        this.jdbcConnectionAcquisitionTime += System.nanoTime() - this.jdbcConnectionAcquisitionStart;
        this.jdbcConnectionAcquisitionStart = -1L;
    }
    
    @Override
    public void jdbcConnectionReleaseStart() {
        assert this.jdbcConnectionReleaseStart < 0L : "Nested calls to jdbcConnectionReleaseStart";
        this.jdbcConnectionReleaseStart = System.nanoTime();
    }
    
    @Override
    public void jdbcConnectionReleaseEnd() {
        assert this.jdbcConnectionReleaseStart > 0L : "Unexpected call to jdbcConnectionReleaseEnd; expecting jdbcConnectionReleaseStart";
        ++this.jdbcConnectionReleaseCount;
        this.jdbcConnectionReleaseTime += System.nanoTime() - this.jdbcConnectionReleaseStart;
        this.jdbcConnectionReleaseStart = -1L;
    }
    
    @Override
    public void jdbcPrepareStatementStart() {
        assert this.jdbcPrepStart < 0L : "Nested calls to jdbcPrepareStatementStart";
        this.jdbcPrepStart = System.nanoTime();
    }
    
    @Override
    public void jdbcPrepareStatementEnd() {
        assert this.jdbcPrepStart > 0L : "Unexpected call to jdbcPrepareStatementEnd; expecting jdbcPrepareStatementStart";
        ++this.jdbcPrepareStatementCount;
        this.jdbcPrepareStatementTime += System.nanoTime() - this.jdbcPrepStart;
        this.jdbcPrepStart = -1L;
    }
    
    @Override
    public void jdbcExecuteStatementStart() {
        assert this.jdbcExecutionStart < 0L : "Nested calls to jdbcExecuteStatementStart";
        this.jdbcExecutionStart = System.nanoTime();
    }
    
    @Override
    public void jdbcExecuteStatementEnd() {
        assert this.jdbcExecutionStart > 0L : "Unexpected call to jdbcExecuteStatementEnd; expecting jdbcExecuteStatementStart";
        ++this.jdbcExecuteStatementCount;
        this.jdbcExecuteStatementTime += System.nanoTime() - this.jdbcExecutionStart;
        this.jdbcExecutionStart = -1L;
    }
    
    @Override
    public void jdbcExecuteBatchStart() {
        assert this.jdbcBatchExecutionStart < 0L : "Nested calls to jdbcExecuteBatchStart";
        this.jdbcBatchExecutionStart = System.nanoTime();
    }
    
    @Override
    public void jdbcExecuteBatchEnd() {
        assert this.jdbcBatchExecutionStart > 0L : "Unexpected call to jdbcExecuteBatchEnd; expecting jdbcExecuteBatchStart";
        ++this.jdbcExecuteBatchCount;
        this.jdbcExecuteBatchTime += System.nanoTime() - this.jdbcBatchExecutionStart;
        this.jdbcBatchExecutionStart = -1L;
    }
    
    @Override
    public void cachePutStart() {
        assert this.cachePutStart < 0L : "Nested calls to cachePutStart";
        this.cachePutStart = System.nanoTime();
    }
    
    @Override
    public void cachePutEnd() {
        assert this.cachePutStart > 0L : "Unexpected call to cachePutEnd; expecting cachePutStart";
        ++this.cachePutCount;
        this.cachePutTime += System.nanoTime() - this.cachePutStart;
        this.cachePutStart = -1L;
    }
    
    @Override
    public void cacheGetStart() {
        assert this.cacheGetStart < 0L : "Nested calls to cacheGetStart";
        this.cacheGetStart = System.nanoTime();
    }
    
    @Override
    public void cacheGetEnd(final boolean hit) {
        assert this.cacheGetStart > 0L : "Unexpected call to cacheGetEnd; expecting cacheGetStart";
        if (hit) {
            ++this.cacheHitCount;
            this.cacheHitTime += System.nanoTime() - this.cacheGetStart;
        }
        else {
            ++this.cacheMissCount;
            this.cacheMissTime += System.nanoTime() - this.cacheGetStart;
        }
        this.cacheGetStart = -1L;
    }
    
    @Override
    public void flushStart() {
        assert this.flushStart < 0L : "Nested calls to flushStart";
        this.flushStart = System.nanoTime();
    }
    
    @Override
    public void flushEnd(final int numberOfEntities, final int numberOfCollections) {
        assert this.flushStart > 0L : "Unexpected call to flushEnd; expecting flushStart";
        ++this.flushCount;
        this.flushEntityCount += numberOfEntities;
        this.flushCollectionCount += numberOfCollections;
        this.flushTime += System.nanoTime() - this.flushStart;
        this.flushStart = -1L;
    }
    
    @Override
    public void prePartialFlushStart() {
        assert this.prePartialFlushStart < 0L : "Nested calls to prePartialFlushStart";
        this.prePartialFlushStart = System.nanoTime();
    }
    
    @Override
    public void prePartialFlushEnd() {
        assert this.prePartialFlushStart > 0L : "Unexpected call to prePartialFlushEnd; expecting prePartialFlushStart";
        ++this.prePartialFlushCount;
        this.prePartialFlushTime += System.nanoTime() - this.prePartialFlushStart;
        this.prePartialFlushStart = -1L;
    }
    
    @Override
    public void partialFlushStart() {
        assert this.partialFlushStart < 0L : "Nested calls to partialFlushStart";
        this.partialFlushStart = System.nanoTime();
    }
    
    @Override
    public void partialFlushEnd(final int numberOfEntities, final int numberOfCollections) {
        assert this.partialFlushStart > 0L : "Unexpected call to partialFlushEnd; expecting partialFlushStart";
        ++this.partialFlushCount;
        this.partialFlushEntityCount += numberOfEntities;
        this.partialFlushCollectionCount += numberOfCollections;
        this.partialFlushTime += System.nanoTime() - this.partialFlushStart;
        this.partialFlushStart = -1L;
    }
    
    @Override
    public void end() {
        if (StatisticalLoggingSessionEventListener.log.isInfoEnabled()) {
            StatisticalLoggingSessionEventListener.log.infof("Session Metrics {\n    %s nanoseconds spent acquiring %s JDBC connections;\n    %s nanoseconds spent releasing %s JDBC connections;\n    %s nanoseconds spent preparing %s JDBC statements;\n    %s nanoseconds spent executing %s JDBC statements;\n    %s nanoseconds spent executing %s JDBC batches;\n    %s nanoseconds spent performing %s L2C puts;\n    %s nanoseconds spent performing %s L2C hits;\n    %s nanoseconds spent performing %s L2C misses;\n    %s nanoseconds spent executing %s flushes (flushing a total of %s entities and %s collections);\n    %s nanoseconds spent executing %s pre-partial-flushes;\n    %s nanoseconds spent executing %s partial-flushes (flushing a total of %s entities and %s collections)\n}", this.jdbcConnectionAcquisitionTime, this.jdbcConnectionAcquisitionCount, this.jdbcConnectionReleaseTime, this.jdbcConnectionReleaseCount, this.jdbcPrepareStatementTime, this.jdbcPrepareStatementCount, this.jdbcExecuteStatementTime, this.jdbcExecuteStatementCount, this.jdbcExecuteBatchTime, this.jdbcExecuteBatchCount, this.cachePutTime, this.cachePutCount, this.cacheHitTime, this.cacheHitCount, this.cacheMissTime, this.cacheMissCount, this.flushTime, this.flushCount, this.flushEntityCount, this.flushCollectionCount, this.prePartialFlushTime, this.prePartialFlushCount, this.partialFlushTime, this.partialFlushCount, this.partialFlushEntityCount, this.partialFlushCollectionCount);
        }
    }
    
    static {
        log = Logger.getLogger(StatisticalLoggingSessionEventListener.class);
    }
}
