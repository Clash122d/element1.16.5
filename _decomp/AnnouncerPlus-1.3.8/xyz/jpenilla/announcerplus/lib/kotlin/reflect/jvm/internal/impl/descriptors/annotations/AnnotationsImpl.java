// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public final class AnnotationsImpl implements Annotations
{
    @NotNull
    private final List<AnnotationDescriptor> annotations;
    
    public AnnotationsImpl(@NotNull final List<? extends AnnotationDescriptor> annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        this.annotations = (List<AnnotationDescriptor>)annotations;
    }
    
    @Override
    public boolean isEmpty() {
        return this.annotations.isEmpty();
    }
    
    @NotNull
    @Override
    public Iterator<AnnotationDescriptor> iterator() {
        return this.annotations.iterator();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.annotations.toString();
    }
    
    @Nullable
    @Override
    public AnnotationDescriptor findAnnotation(@NotNull final FqName fqName) {
        return DefaultImpls.findAnnotation(this, fqName);
    }
    
    @Override
    public boolean hasAnnotation(@NotNull final FqName fqName) {
        return DefaultImpls.hasAnnotation(this, fqName);
    }
}
