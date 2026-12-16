// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;

interface InternalManySink<T> extends Sinks.Many<T>, ContextHolder
{
    default void emitNext(final T value, final Sinks.EmitFailureHandler failureHandler) {
        while (true) {
            final Sinks.EmitResult emitResult = this.tryEmitNext(value);
            if (emitResult.isSuccess()) {
                return;
            }
            final boolean shouldRetry = failureHandler.onEmitFailure(SignalType.ON_NEXT, emitResult);
            if (shouldRetry) {
                continue;
            }
            switch (emitResult) {
                case FAIL_ZERO_SUBSCRIBER: {
                    return;
                }
                case FAIL_OVERFLOW: {
                    Operators.onDiscard(value, this.currentContext());
                    this.emitError(Exceptions.failWithOverflow("Backpressure overflow during Sinks.Many#emitNext"), failureHandler);
                    return;
                }
                case FAIL_CANCELLED: {
                    Operators.onDiscard(value, this.currentContext());
                    return;
                }
                case FAIL_TERMINATED: {
                    Operators.onNextDropped(value, this.currentContext());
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
    
    default void emitComplete(final Sinks.EmitFailureHandler failureHandler) {
        while (true) {
            final Sinks.EmitResult emitResult = this.tryEmitComplete();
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
