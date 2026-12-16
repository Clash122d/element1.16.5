// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.injection;

import com.google.inject.ConfigurationException;
import com.google.inject.BindingAnnotation;
import java.lang.annotation.Annotation;
import com.google.inject.Key;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.annotation.AnnotationAccessor;
import com.google.inject.Injector;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class GuiceInjectionService<C> implements InjectionService<C>
{
    private final Injector injector;
    
    private static <T> Key<T> createKey(final Class<T> clazz, final AnnotationAccessor annotationAccessor) {
        final Annotation bindingAnnotation = annotationAccessor.annotations().stream().filter(annotation -> annotation.annotationType().isAnnotationPresent((Class<? extends Annotation>)BindingAnnotation.class)).findFirst().orElse(null);
        if (bindingAnnotation == null) {
            return (Key<T>)Key.get((Class)clazz);
        }
        return (Key<T>)Key.get((Class)clazz, bindingAnnotation);
    }
    
    private GuiceInjectionService(final Injector injector) {
        this.injector = injector;
    }
    
    public static <C> GuiceInjectionService<C> create(final Injector injector) {
        return new GuiceInjectionService<C>(injector);
    }
    
    @Override
    public Object handle(final InjectionRequest<C> request) {
        try {
            return this.injector.getInstance((Key)createKey(request.injectedClass(), request.annotationAccessor()));
        }
        catch (final ConfigurationException ignored) {
            return null;
        }
    }
}
