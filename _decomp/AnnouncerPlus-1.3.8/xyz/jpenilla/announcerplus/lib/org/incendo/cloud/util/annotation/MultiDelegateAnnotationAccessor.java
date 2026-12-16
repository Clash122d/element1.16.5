// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.annotation;

import java.util.List;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Collection;
import java.lang.annotation.Annotation;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
final class MultiDelegateAnnotationAccessor implements AnnotationAccessor
{
    private final AnnotationAccessor[] accessors;
    
    MultiDelegateAnnotationAccessor(final AnnotationAccessor... accessors) {
        this.accessors = accessors;
    }
    
    @Override
    public <A extends Annotation> A annotation(final Class<A> clazz) {
        A instance = null;
        for (final AnnotationAccessor annotationAccessor : this.accessors) {
            instance = annotationAccessor.annotation(clazz);
            if (instance != null) {
                break;
            }
        }
        return instance;
    }
    
    @Override
    public Collection<Annotation> annotations() {
        final List<Annotation> annotationList = new LinkedList<Annotation>();
        for (final AnnotationAccessor annotationAccessor : this.accessors) {
            annotationList.addAll(annotationAccessor.annotations());
        }
        return Collections.unmodifiableCollection((Collection<? extends Annotation>)annotationList);
    }
}
