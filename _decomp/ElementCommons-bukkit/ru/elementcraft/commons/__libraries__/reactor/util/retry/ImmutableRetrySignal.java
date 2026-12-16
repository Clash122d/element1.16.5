// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.retry;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;

final class ImmutableRetrySignal implements Retry.RetrySignal
{
    final long failureTotalIndex;
    final long failureSubsequentIndex;
    final Throwable failure;
    final ContextView retryContext;
    
    ImmutableRetrySignal(final long failureTotalIndex, final long failureSubsequentIndex, final Throwable failure) {
        this(failureTotalIndex, failureSubsequentIndex, failure, Context.empty());
    }
    
    ImmutableRetrySignal(final long failureTotalIndex, final long failureSubsequentIndex, final Throwable failure, final ContextView retryContext) {
        this.failureTotalIndex = failureTotalIndex;
        this.failureSubsequentIndex = failureSubsequentIndex;
        this.failure = failure;
        this.retryContext = retryContext;
    }
    
    @Override
    public long totalRetries() {
        return this.failureTotalIndex;
    }
    
    @Override
    public long totalRetriesInARow() {
        return this.failureSubsequentIndex;
    }
    
    @Override
    public Throwable failure() {
        return this.failure;
    }
    
    @Override
    public ContextView retryContextView() {
        return this.retryContext;
    }
    
    @Override
    public Retry.RetrySignal copy() {
        return this;
    }
    
    @Override
    public String toString() {
        return "attempt #" + (this.failureTotalIndex + 1L) + " (" + (this.failureSubsequentIndex + 1L) + " in a row), last failure={" + this.failure + '}';
    }
}
