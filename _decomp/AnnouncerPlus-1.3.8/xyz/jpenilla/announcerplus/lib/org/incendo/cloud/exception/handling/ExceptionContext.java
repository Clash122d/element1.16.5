// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.handling;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface ExceptionContext<C, T extends Throwable>
{
    T exception();
    
    CommandContext<C> context();
    
    ExceptionController<C> controller();
    
    @API(status = API.Status.INTERNAL)
    public static final class ExceptionContextImpl<C, T extends Throwable> implements ExceptionContext<C, T>
    {
        private final T exception;
        private final CommandContext<C> context;
        private final ExceptionController<C> controller;
        
        ExceptionContextImpl(final T exception, final CommandContext<C> context, final ExceptionController<C> controller) {
            this.exception = exception;
            this.context = context;
            this.controller = controller;
        }
        
        @Override
        public T exception() {
            return this.exception;
        }
        
        @Override
        public CommandContext<C> context() {
            return this.context;
        }
        
        @Override
        public ExceptionController<C> controller() {
            return this.controller;
        }
        
        @Override
        public boolean equals(final Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            final ExceptionContextImpl<?, ?> that = (ExceptionContextImpl<?, ?>)object;
            return Objects.equals(this.exception, that.exception) && Objects.equals(this.context, that.context) && Objects.equals(this.controller, that.controller);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.exception, this.context, this.controller);
        }
    }
}
