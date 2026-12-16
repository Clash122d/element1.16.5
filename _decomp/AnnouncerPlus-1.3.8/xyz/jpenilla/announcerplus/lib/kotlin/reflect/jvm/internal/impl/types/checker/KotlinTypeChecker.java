// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;

public interface KotlinTypeChecker
{
    public static final KotlinTypeChecker DEFAULT = NewKotlinTypeChecker.Companion.getDefault();
    
    boolean isSubtypeOf(@NotNull final KotlinType p0, @NotNull final KotlinType p1);
    
    boolean equalTypes(@NotNull final KotlinType p0, @NotNull final KotlinType p1);
    
    public interface TypeConstructorEquality
    {
        boolean equals(@NotNull final TypeConstructor p0, @NotNull final TypeConstructor p1);
    }
}
