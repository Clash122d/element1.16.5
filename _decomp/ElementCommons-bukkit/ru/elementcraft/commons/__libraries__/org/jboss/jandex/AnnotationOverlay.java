// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.HashSet;
import java.util.Set;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Objects;
import java.util.Collection;

public interface AnnotationOverlay
{
    default Builder builder(final IndexView index, Collection<AnnotationTransformation> annotationTransformations) {
        Objects.requireNonNull(index);
        if (annotationTransformations == null) {
            annotationTransformations = (Collection<AnnotationTransformation>)Collections.emptyList();
        }
        return new Builder(index, annotationTransformations);
    }
    
    IndexView index();
    
    boolean hasAnnotation(final Declaration p0, final DotName p1);
    
    default boolean hasAnnotation(final Declaration declaration, final Class<? extends Annotation> clazz) {
        return this.hasAnnotation(declaration, DotName.createSimple(clazz.getName()));
    }
    
    boolean hasAnyAnnotation(final Declaration p0, final Set<DotName> p1);
    
    default boolean hasAnyAnnotation(final Declaration declaration, final Class<? extends Annotation>... classes) {
        final Set<DotName> names = new HashSet<DotName>(classes.length);
        for (final Class<? extends Annotation> clazz : classes) {
            names.add(DotName.createSimple(clazz.getName()));
        }
        return this.hasAnyAnnotation(declaration, names);
    }
    
    AnnotationInstance annotation(final Declaration p0, final DotName p1);
    
    default AnnotationInstance annotation(final Declaration declaration, final Class<? extends Annotation> clazz) {
        return this.annotation(declaration, DotName.createSimple(clazz.getName()));
    }
    
    Collection<AnnotationInstance> annotationsWithRepeatable(final Declaration p0, final DotName p1);
    
    default Collection<AnnotationInstance> annotationsWithRepeatable(final Declaration declaration, final Class<? extends Annotation> clazz) {
        return this.annotationsWithRepeatable(declaration, DotName.createSimple(clazz.getName()));
    }
    
    Collection<AnnotationInstance> annotations(final Declaration p0);
    
    public static final class Builder
    {
        private final IndexView index;
        private final Collection<AnnotationTransformation> annotationTransformations;
        private boolean compatibleMode;
        private boolean runtimeAnnotationsOnly;
        private boolean inheritedAnnotations;
        
        Builder(final IndexView index, final Collection<AnnotationTransformation> annotationTransformations) {
            this.index = index;
            this.annotationTransformations = annotationTransformations;
        }
        
        public Builder compatibleMode() {
            this.compatibleMode = true;
            return this;
        }
        
        public Builder runtimeAnnotationsOnly() {
            this.runtimeAnnotationsOnly = true;
            return this;
        }
        
        public Builder inheritedAnnotations() {
            this.inheritedAnnotations = true;
            return this;
        }
        
        public AnnotationOverlay build() {
            return new AnnotationOverlayImpl(this.index, this.compatibleMode, this.runtimeAnnotationsOnly, this.inheritedAnnotations, this.annotationTransformations);
        }
    }
}
