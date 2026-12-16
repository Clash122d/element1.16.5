// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.KSerializer;
import kotlin.Metadata;
import kotlin.DeprecationLevel;
import kotlin.Deprecated;

@Deprecated(message = "Inserted into generated code and should not be used directly", level = DeprecationLevel.HIDDEN)
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J-\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u001a\u0010\u0004\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u0005\"\u0006\u0012\u0002\b\u00030\u0003H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007" }, d2 = { "Lkotlinx/serialization/internal/SerializerFactory;", "", "serializer", "Lkotlinx/serialization/KSerializer;", "typeParamsSerializers", "", "([Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "kotlinx-serialization-core" })
public interface SerializerFactory
{
    @NotNull
    KSerializer<?> serializer(@NotNull final KSerializer<?>... p0);
}
