// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.handling;

import java.util.function.Predicate;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class ExceptionHandlerRegistration<C, T extends Throwable>
{
    private final TypeToken<T> exceptionType;
    private final ExceptionHandler<C, ? extends T> exceptionHandler;
    private final Predicate<T> exceptionFilter;
    
    public static <C, T extends Throwable> ExceptionHandlerRegistration<C, ? extends T> of(final TypeToken<T> exceptionType, final ExceptionHandler<C, ? extends T> exceptionHandler) {
        return builder(exceptionType).exceptionHandler(exceptionHandler).build();
    }
    
    public static <C, T extends Throwable> ExceptionControllerBuilder<C, T> builder(final TypeToken<T> exceptionType) {
        return new ExceptionControllerBuilder<C, T>((TypeToken)exceptionType);
    }
    
    private ExceptionHandlerRegistration(final TypeToken<T> exceptionType, final ExceptionHandler<C, ? extends T> exceptionHandler, final Predicate<T> exceptionFilter) {
        this.exceptionType = exceptionType;
        this.exceptionHandler = exceptionHandler;
        this.exceptionFilter = exceptionFilter;
    }
    
    public TypeToken<T> exceptionType() {
        return this.exceptionType;
    }
    
    public ExceptionHandler<C, ? extends T> exceptionHandler() {
        return this.exceptionHandler;
    }
    
    public Predicate<T> exceptionFilter() {
        return this.exceptionFilter;
    }
    
    @API(status = API.Status.STABLE)
    public static final class ExceptionControllerBuilder<C, T extends Throwable>
    {
        private final TypeToken<T> exceptionType;
        private final ExceptionHandler<C, ? extends T> exceptionHandler;
        private final Predicate<T> exceptionFilter;
        
        private ExceptionControllerBuilder(final TypeToken<T> exceptionType, final ExceptionHandler<C, ? extends T> exceptionHandler, final Predicate<T> exceptionFilter) {
            this.exceptionType = exceptionType;
            this.exceptionHandler = exceptionHandler;
            this.exceptionFilter = exceptionFilter;
        }
        
        private ExceptionControllerBuilder(final TypeToken<T> exceptionType) {
            this((TypeToken<Throwable>)exceptionType, ExceptionHandler.noopHandler(), exception -> true);
        }
        
        public ExceptionControllerBuilder<C, T> exceptionHandler(final ExceptionHandler<C, ? extends T> exceptionHandler) {
            return new ExceptionControllerBuilder<C, T>(this.exceptionType, exceptionHandler, this.exceptionFilter);
        }
        
        public ExceptionControllerBuilder<C, T> exceptionFilter(final Predicate<T> exceptionFilter) {
            return new ExceptionControllerBuilder<C, T>(this.exceptionType, this.exceptionHandler, exceptionFilter);
        }
        
        public ExceptionHandlerRegistration<C, ? extends T> build() {
            return (ExceptionHandlerRegistration<C, ? extends T>)new ExceptionHandlerRegistration<C, T>(this.exceptionType, this.exceptionHandler, this.exceptionFilter, null);
        }
    }
    
    @FunctionalInterface
    @API(status = API.Status.STABLE)
    public interface BuilderDecorator<C, T extends Throwable>
    {
        ExceptionControllerBuilder<C, T> decorate(final ExceptionControllerBuilder<C, T> builder);
    }
}
