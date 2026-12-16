// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.KSerializer;

@InternalSerializationApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J\u0017\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0004H&¢\u0006\u0002\u0010\u0005J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0004H\u0016¢\u0006\u0002\u0010\u0005¨\u0006\u0007" }, d2 = { "Lkotlinx/serialization/internal/GeneratedSerializer;", "T", "Lkotlinx/serialization/KSerializer;", "childSerializers", "", "()[Lkotlinx/serialization/KSerializer;", "typeParametersSerializers", "kotlinx-serialization-core" })
public interface GeneratedSerializer<T> extends KSerializer<T>
{
    @NotNull
    KSerializer<?>[] childSerializers();
    
    @NotNull
    KSerializer<?>[] typeParametersSerializers();
    
    @Metadata(mv = { 2, 0, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
        @NotNull
        public static <T> KSerializer<?>[] typeParametersSerializers(@NotNull final GeneratedSerializer<T> $this) {
            return PluginHelperInterfacesKt.EMPTY_SERIALIZER_ARRAY;
        }
    }
}
