// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.annotation;

import java.util.Collections;
import java.util.Collection;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface AnnotationAccessor
{
    @API(status = API.Status.STABLE)
    default AnnotationAccessor empty() {
        return new NullAnnotationAccessor();
    }
    
    default AnnotationAccessor of(final AnnotatedElement element) {
        return new AnnotatedElementAccessor(element);
    }
    
    @API(status = API.Status.STABLE)
    default AnnotationAccessor of(final AnnotationAccessor... accessors) {
        return new MultiDelegateAnnotationAccessor(accessors);
    }
    
     <A extends Annotation> A annotation(final Class<A> clazz);
    
    Collection<Annotation> annotations();
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public static final class NullAnnotationAccessor implements AnnotationAccessor
    {
        @Override
        public <A extends Annotation> A annotation(final Class<A> clazz) {
            return null;
        }
        
        @Override
        public Collection<Annotation> annotations() {
            return (Collection<Annotation>)Collections.emptyList();
        }
    }
}
