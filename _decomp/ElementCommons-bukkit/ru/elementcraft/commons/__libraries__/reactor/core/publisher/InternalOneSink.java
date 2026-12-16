// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;

interface InternalOneSink<T> extends Sinks.One<T>, InternalEmptySink<T>
{
    default void emitValue(@Nullable final T value, final Sinks.EmitFailureHandler failureHandler) {
        if (value == null) {
            this.emitEmpty(failureHandler);
            return;
        }
        while (true) {
            final Sinks.EmitResult emitResult = this.tryEmitValue(value);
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
                    this.emitError(Exceptions.failWithOverflow("Backpressure overflow during Sinks.One#emitValue"), failureHandler);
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
}
