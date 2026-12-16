// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.injection;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.annotation.AnnotationAccessor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;

@FunctionalInterface
@API(status = API.Status.STABLE)
public interface ParameterInjector<C, T>
{
    @API(status = API.Status.STABLE)
    default <C, T> ParameterInjector<C, T> constantInjector(final T value) {
        return new ConstantInjector<C, T>((Object)value);
    }
    
    T create(final CommandContext<C> context, final AnnotationAccessor annotationAccessor);
    
    public static final class ConstantInjector<C, T> implements ParameterInjector<C, T>
    {
        private final T value;
        
        private ConstantInjector(final T value) {
            this.value = value;
        }
        
        @Override
        public T create(final CommandContext<C> context, final AnnotationAccessor annotationAccessor) {
            return this.value;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final ConstantInjector<?, ?> that = (ConstantInjector<?, ?>)o;
            return Objects.equals(this.value, that.value);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.value);
        }
        
        @Override
        public String toString() {
            return "ConstantInjector{value=" + this.value + '}';
        }
    }
}
