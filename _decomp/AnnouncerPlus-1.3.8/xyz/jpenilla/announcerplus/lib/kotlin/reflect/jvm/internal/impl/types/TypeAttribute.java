// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class TypeAttribute<T extends TypeAttribute<? extends T>>
{
    @Nullable
    public abstract T intersect(@Nullable final T p0);
    
    @NotNull
    public abstract T add(@Nullable final T p0);
    
    @NotNull
    public abstract KClass<? extends T> getKey();
}
