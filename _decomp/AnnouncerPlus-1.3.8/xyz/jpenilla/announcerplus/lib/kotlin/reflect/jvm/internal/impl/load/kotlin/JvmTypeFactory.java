// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import org.jetbrains.annotations.NotNull;

public interface JvmTypeFactory<T>
{
    @NotNull
    T boxType(@NotNull final T p0);
    
    @NotNull
    T createFromString(@NotNull final String p0);
    
    @NotNull
    T createPrimitiveType(@NotNull final PrimitiveType p0);
    
    @NotNull
    T createObjectType(@NotNull final String p0);
    
    @NotNull
    String toString(@NotNull final T p0);
    
    @NotNull
    T getJavaLangClassType();
}
