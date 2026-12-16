// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;

public interface TypeProjection extends TypeArgumentMarker
{
    @NotNull
    Variance getProjectionKind();
    
    @NotNull
    KotlinType getType();
    
    boolean isStarProjection();
    
    @NotNull
    TypeProjection refine(@NotNull final KotlinTypeRefiner p0);
}
