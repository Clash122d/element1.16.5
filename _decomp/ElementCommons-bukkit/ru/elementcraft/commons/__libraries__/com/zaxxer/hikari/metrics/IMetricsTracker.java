// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.metrics;

public interface IMetricsTracker extends AutoCloseable
{
    default void recordConnectionCreatedMillis(final long connectionCreatedMillis) {
    }
    
    default void recordConnectionAcquiredNanos(final long elapsedAcquiredNanos) {
    }
    
    default void recordConnectionUsageMillis(final long elapsedBorrowedMillis) {
    }
    
    default void recordConnectionTimeout() {
    }
    
    default void close() {
    }
}
