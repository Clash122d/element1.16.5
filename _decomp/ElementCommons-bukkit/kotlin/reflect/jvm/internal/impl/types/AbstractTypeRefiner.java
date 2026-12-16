// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

public abstract class AbstractTypeRefiner
{
    @NotNull
    public abstract KotlinTypeMarker refineType(@NotNull final KotlinTypeMarker p0);
}
