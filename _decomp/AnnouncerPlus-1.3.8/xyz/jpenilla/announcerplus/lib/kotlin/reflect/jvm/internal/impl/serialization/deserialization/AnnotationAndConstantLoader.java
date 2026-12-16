// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;

public interface AnnotationAndConstantLoader<A, C> extends AnnotationLoader<A>
{
    @Nullable
    C loadPropertyConstant(@NotNull final ProtoContainer p0, @NotNull final ProtoBuf.Property p1, @NotNull final KotlinType p2);
    
    @Nullable
    C loadAnnotationDefaultValue(@NotNull final ProtoContainer p0, @NotNull final ProtoBuf.Property p1, @NotNull final KotlinType p2);
}
