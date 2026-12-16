// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.reflect.KType;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.KSerializer;
import kotlin.reflect.KClass;
import kotlin.jvm.functions.Function1;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u00004\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a4\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u00042\u001e\u0010\u0005\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\b0\u0006H\u0000\u001aB\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00040\n\"\u0004\b\u0000\u0010\u00042,\u0010\u0005\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\b0\u000bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f" }, d2 = { "useClassValue", "", "createCache", "Lkotlinx/serialization/internal/SerializerCache;", "T", "factory", "Lkotlin/Function1;", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/KSerializer;", "createParametrizedCache", "Lkotlinx/serialization/internal/ParametrizedSerializerCache;", "Lkotlin/Function2;", "", "", "Lkotlin/reflect/KType;", "kotlinx-serialization-core" })
public final class CachingKt
{
    private static final boolean useClassValue;
    
    @NotNull
    public static final <T> SerializerCache<T> createCache(@NotNull final Function1<? super KClass<?>, ? extends KSerializer<T>> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return CachingKt.useClassValue ? new ClassValueCache<T>(factory) : ((SerializerCache)new ConcurrentHashMapCache<T>(factory));
    }
    
    @NotNull
    public static final <T> ParametrizedSerializerCache<T> createParametrizedCache(@NotNull final Function2<? super KClass<Object>, ? super List<? extends KType>, ? extends KSerializer<T>> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return CachingKt.useClassValue ? new ClassValueParametrizedCache<T>(factory) : ((ParametrizedSerializerCache)new ConcurrentHashMapParametrizedCache<T>(factory));
    }
    
    static {
        boolean useClassValue2;
        try {
            Class.forName("java.lang.ClassValue");
            useClassValue2 = true;
        }
        catch (final Throwable t) {
            useClassValue2 = false;
        }
        useClassValue = useClassValue2;
    }
}
