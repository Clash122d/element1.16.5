// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.handling;

import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.Consumer;
import org.apiguardian.api.API;

@FunctionalInterface
@API(status = API.Status.STABLE)
public interface ExceptionHandler<C, T extends Throwable>
{
    default <C, T extends Throwable> ExceptionHandler<C, T> noopHandler() {
        return ctx -> {};
    }
    
    default <C, T extends Throwable> ExceptionHandler<C, T> passThroughHandler() {
        return ctx -> {
            throw ctx.exception();
        };
    }
    
    default <C, T extends Throwable> ExceptionHandler<C, T> passThroughHandler(final Consumer<ExceptionContext<C, T>> consumer) {
        return ctx -> {
            consumer.accept(ctx);
            throw ctx.exception();
        };
    }
    
    default <C, T extends Throwable> ExceptionHandler<C, T> unwrappingHandler(final Predicate<Throwable> predicate) {
        return ctx -> {
            final Throwable cause = ctx.exception().getCause();
            if (cause != null && predicate.test(cause)) {
                throw cause;
            }
            else {
                throw ctx.exception();
            }
        };
    }
    
    default <C, T extends Throwable> ExceptionHandler<C, T> unwrappingHandler(final Class<? extends Throwable> causeClass) {
        Objects.requireNonNull(causeClass);
        return unwrappingHandler(causeClass::isInstance);
    }
    
    default <C, T extends Throwable> ExceptionHandler<C, T> unwrappingHandler() {
        return unwrappingHandler(throwable -> true);
    }
    
    void handle(final ExceptionContext<C, T> context) throws Throwable;
}
