// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.annotation;

import java.util.Collections;
import java.util.Arrays;
import java.util.Collection;
import java.lang.annotation.Annotation;
import java.util.Objects;
import java.lang.reflect.AnnotatedElement;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
final class AnnotatedElementAccessor implements AnnotationAccessor
{
    private final AnnotatedElement element;
    
    AnnotatedElementAccessor(final AnnotatedElement element) {
        this.element = Objects.requireNonNull(element, "Method may not be null");
    }
    
    @Override
    public <A extends Annotation> A annotation(final Class<A> clazz) {
        return this.element.getAnnotation(clazz);
    }
    
    @Override
    public Collection<Annotation> annotations() {
        return Collections.unmodifiableCollection((Collection<? extends Annotation>)Arrays.asList(this.element.getAnnotations()));
    }
}
