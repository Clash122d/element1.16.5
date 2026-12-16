// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Objects;

public final class AnnotationInstanceEquivalenceProxy
{
    private final AnnotationInstance annotation;
    
    AnnotationInstanceEquivalenceProxy(final AnnotationInstance annotation) {
        this.annotation = Objects.requireNonNull(annotation);
    }
    
    public AnnotationInstance get() {
        return this.annotation;
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.annotation.equivalentTo(((AnnotationInstanceEquivalenceProxy)o).annotation));
    }
    
    @Override
    public int hashCode() {
        return this.annotation.equivalenceHashCode();
    }
}
