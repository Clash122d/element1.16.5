// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.injection;

import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.annotation.AnnotationAccessor;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface InjectionRequest<C>
{
    default <C> InjectionRequest<C> of(final CommandContext<C> context, final TypeToken<?> injectedType, final AnnotationAccessor annotationAccessor) {
        return InjectionRequestImpl.of(context, injectedType, annotationAccessor);
    }
    
    default <C> InjectionRequest<C> of(final CommandContext<C> context, final TypeToken<?> injectedType) {
        return InjectionRequestImpl.of(context, injectedType, AnnotationAccessor.empty());
    }
    
    CommandContext<C> commandContext();
    
    TypeToken<?> injectedType();
    
    @Value.Derived
    default Class<?> injectedClass() {
        return GenericTypeReflector.erase(this.injectedType().getType());
    }
    
    AnnotationAccessor annotationAccessor();
}
