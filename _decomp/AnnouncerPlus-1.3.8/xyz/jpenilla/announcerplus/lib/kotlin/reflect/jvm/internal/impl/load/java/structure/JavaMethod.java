// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public interface JavaMethod extends JavaMember, JavaTypeParameterListOwner
{
    @NotNull
    List<JavaValueParameter> getValueParameters();
    
    @NotNull
    JavaType getReturnType();
    
    @Nullable
    JavaAnnotationArgument getAnnotationParameterDefaultValue();
    
    boolean getHasAnnotationParameterDefaultValue();
}
