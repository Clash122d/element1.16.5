// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

public interface AnnotationSource
{
    AnnotationList getDeclaredAnnotations();
    
    public enum Empty implements AnnotationSource
    {
        INSTANCE;
        
        public AnnotationList getDeclaredAnnotations() {
            return new AnnotationList.Empty();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Explicit implements AnnotationSource
    {
        private final List<? extends AnnotationDescription> annotations;
        
        public Explicit(final AnnotationDescription... annotation) {
            this(Arrays.asList(annotation));
        }
        
        public Explicit(final List<? extends AnnotationDescription> annotations) {
            this.annotations = annotations;
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return new AnnotationList.Explicit(this.annotations);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.annotations.equals(((Explicit)o).annotations));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.annotations.hashCode();
        }
    }
}
