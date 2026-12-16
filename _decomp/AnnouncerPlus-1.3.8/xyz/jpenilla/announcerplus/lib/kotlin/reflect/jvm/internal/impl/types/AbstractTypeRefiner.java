// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

public abstract class AbstractTypeRefiner
{
    @NotNull
    public abstract KotlinTypeMarker refineType(@NotNull final KotlinTypeMarker p0);
}
