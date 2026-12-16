// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

public interface CustomTypeParameter
{
    boolean isTypeParameter();
    
    @NotNull
    KotlinType substitutionResult(@NotNull final KotlinType p0);
}
