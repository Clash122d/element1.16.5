// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;

public interface JavaAnnotationOwner extends JavaElement
{
    @NotNull
    Collection<JavaAnnotation> getAnnotations();
    
    boolean isDeprecatedInJavaDoc();
    
    @Nullable
    JavaAnnotation findAnnotation(@NotNull final FqName p0);
}
