// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

interface InternalEmptySink<T> extends Sinks.Empty<T>, ContextHolder
{
    default void emitEmpty(final Sinks.EmitFailureHandler failureHandler) {
        while (true) {
            final Sinks.EmitResult emitResult = this.tryEmitEmpty();
            if (emitResult.isSuccess()) {
                return;
            }
            final boolean shouldRetry = failureHandler.onEmitFailure(SignalType.ON_COMPLETE, emitResult);
            if (shouldRetry) {
                continue;
            }
            switch (emitResult) {
                case FAIL_ZERO_SUBSCRIBER:
                case FAIL_OVERFLOW:
                case FAIL_CANCELLED:
                case FAIL_TERMINATED: {
                    return;
                }
                case FAIL_NON_SERIALIZED: {
                    throw new Sinks.EmissionException(emitResult, "Spec. Rule 1.3 - onSubscribe, onNext, onError and onComplete signaled to a Subscriber MUST be signaled serially.");
                }
                default: {
                    throw new Sinks.EmissionException(emitResult, "Unknown emitResult value");
                }
            }
        }
    }
    
    default void emitError(final Throwable error, final Sinks.EmitFailureHandler failureHandler) {
        while (true) {
            final Sinks.EmitResult emitResult = this.tryEmitError(error);
            if (emitResult.isSuccess()) {
                return;
            }
            final boolean shouldRetry = failureHandler.onEmitFailure(SignalType.ON_ERROR, emitResult);
            if (shouldRetry) {
                continue;
            }
            switch (emitResult) {
                case FAIL_ZERO_SUBSCRIBER:
                case FAIL_OVERFLOW:
                case FAIL_CANCELLED: {
                    return;
                }
                case FAIL_TERMINATED: {
                    Operators.onErrorDropped(error, this.currentContext());
                    return;
                }
                case FAIL_NON_SERIALIZED: {
                    throw new Sinks.EmissionException(emitResult, "Spec. Rule 1.3 - onSubscribe, onNext, onError and onComplete signaled to a Subscriber MUST be signaled serially.");
                }
                default: {
                    throw new Sinks.EmissionException(emitResult, "Unknown emitResult value");
                }
            }
        }
    }
}
