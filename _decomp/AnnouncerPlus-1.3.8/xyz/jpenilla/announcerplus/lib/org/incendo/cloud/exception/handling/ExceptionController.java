// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.handling;

import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import java.util.Iterator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.HashMap;
import java.util.concurrent.CompletionException;
import java.util.LinkedList;
import java.lang.reflect.Type;
import java.util.Map;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class ExceptionController<C>
{
    private final ExceptionContextFactory<C> exceptionContextFactory;
    private final Map<Type, LinkedList<ExceptionHandlerRegistration<C, ?>>> registrations;
    
    public static Throwable unwrapCompletionException(final Throwable throwable) {
        if (throwable instanceof CompletionException) {
            return unwrapCompletionException(throwable.getCause());
        }
        return throwable;
    }
    
    public ExceptionController() {
        this.exceptionContextFactory = new ExceptionContextFactory<C>(this);
        this.registrations = new HashMap<Type, LinkedList<ExceptionHandlerRegistration<C, ?>>>();
    }
    
    public <T extends Throwable> void handleException(final CommandContext<C> commandContext, final T exception) throws Throwable {
        final ExceptionContext<C, T> exceptionContext = this.exceptionContextFactory.createContext(commandContext, exception);
        for (Class<?> exceptionClass = exception.getClass(); exceptionClass != Object.class; exceptionClass = exceptionClass.getSuperclass()) {
            final List<ExceptionHandlerRegistration<C, ?>> registrations = this.registrations(exceptionClass);
            for (final ExceptionHandlerRegistration<C, ?> registration : registrations) {
                if (!registration.exceptionFilter().test(exception)) {
                    continue;
                }
                try {
                    registration.exceptionHandler().handle(exceptionContext);
                }
                catch (final Throwable throwable) {
                    if (throwable.equals(exception)) {
                        continue;
                    }
                    this.handleException(commandContext, throwable);
                }
                return;
            }
        }
        throw exception;
    }
    
    public synchronized <T extends Throwable> ExceptionController<C> register(final ExceptionHandlerRegistration<C, ? extends T> registration) {
        this.registrations.computeIfAbsent(registration.exceptionType().getType(), t -> new LinkedList()).addFirst((Object)registration);
        return this;
    }
    
    public <T extends Throwable> ExceptionController<C> register(final TypeToken<T> exceptionType, final ExceptionHandlerRegistration.BuilderDecorator<C, T> decorator) {
        return this.register((ExceptionHandlerRegistration<C, ? extends Throwable>)decorator.decorate(ExceptionHandlerRegistration.builder(exceptionType)).build());
    }
    
    public <T extends Throwable> ExceptionController<C> register(final Class<T> exceptionType, final ExceptionHandlerRegistration.BuilderDecorator<C, T> decorator) {
        return this.register((ExceptionHandlerRegistration<C, ? extends Throwable>)decorator.decorate(ExceptionHandlerRegistration.builder((TypeToken<T>)TypeToken.get((Class<T>)exceptionType))).build());
    }
    
    public <T extends Throwable> ExceptionController<C> registerHandler(final TypeToken<T> exceptionType, final ExceptionHandler<C, ? extends T> exceptionHandler) {
        return this.register((ExceptionHandlerRegistration<C, ? extends Throwable>)ExceptionHandlerRegistration.of(exceptionType, exceptionHandler));
    }
    
    public <T extends Throwable> ExceptionController<C> registerHandler(final Class<T> exceptionType, final ExceptionHandler<C, ? extends T> exceptionHandler) {
        return this.register(ExceptionHandlerRegistration.of((TypeToken<Throwable>)TypeToken.get((Class<T>)exceptionType), exceptionHandler));
    }
    
    public void clearHandlers() {
        this.registrations.clear();
    }
    
    private List<ExceptionHandlerRegistration<C, ?>> registrations(final Type type) {
        return Collections.unmodifiableList((List<? extends ExceptionHandlerRegistration<C, ?>>)this.registrations.getOrDefault(type, new LinkedList<ExceptionHandlerRegistration<C, ?>>()));
    }
}
