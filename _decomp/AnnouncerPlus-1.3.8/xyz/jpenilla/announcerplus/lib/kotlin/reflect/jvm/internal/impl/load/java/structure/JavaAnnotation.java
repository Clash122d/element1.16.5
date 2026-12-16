// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;

public interface JavaAnnotation extends JavaElement
{
    @NotNull
    Collection<JavaAnnotationArgument> getArguments();
    
    @Nullable
    ClassId getClassId();
    
    boolean isIdeExternalAnnotation();
    
    boolean isFreshlySupportedTypeUseAnnotation();
    
    @Nullable
    JavaClass resolve();
}
