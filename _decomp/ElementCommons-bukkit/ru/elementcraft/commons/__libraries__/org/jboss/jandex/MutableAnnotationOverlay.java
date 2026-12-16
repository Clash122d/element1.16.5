// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.List;
import java.util.function.Predicate;
import java.util.Objects;

public interface MutableAnnotationOverlay extends AnnotationOverlay
{
    default Builder builder(final IndexView index) {
        Objects.requireNonNull(index);
        return new Builder(index);
    }
    
    void addAnnotation(final Declaration p0, final AnnotationInstance p1);
    
    void removeAnnotations(final Declaration p0, final Predicate<AnnotationInstance> p1);
    
    List<AnnotationTransformation> freeze();
    
    public static final class Builder
    {
        private final IndexView index;
        private boolean compatibleMode;
        private boolean runtimeAnnotationsOnly;
        private boolean inheritedAnnotations;
        
        Builder(final IndexView index) {
            this.index = index;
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
        
        public MutableAnnotationOverlay build() {
            return new MutableAnnotationOverlayImpl(this.index, this.compatibleMode, this.runtimeAnnotationsOnly, this.inheritedAnnotations);
        }
    }
}
