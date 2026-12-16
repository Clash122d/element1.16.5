// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.AnnotatedElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;

public interface ReflectJavaAnnotationOwner extends JavaAnnotationOwner
{
    @Nullable
    AnnotatedElement getElement();
    
    @NotNull
    List<ReflectJavaAnnotation> getAnnotations();
    
    @Nullable
    ReflectJavaAnnotation findAnnotation(@NotNull final FqName p0);
}
