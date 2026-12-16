// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.descriptors.SerialDescriptor;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\t\u001a\u00020\n\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0006\u0010\f\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\b2\u0006\u0010\u000e\u001a\u0002H\u000bH\u0086\u0002¢\u0006\u0002\u0010\u000fJ9\u0010\u0010\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0006\u0010\f\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0012¢\u0006\u0002\u0010\u0013J0\u0010\u0014\u001a\u0004\u0018\u0001H\u000b\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0006\u0010\f\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\bH\u0086\u0002¢\u0006\u0002\u0010\u0015R6\u0010\u0004\u001a*\u0012\u0004\u0012\u00020\u0006\u0012 \u0012\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b\u0012\u0004\u0012\u00020\u00010\u0005j\b\u0012\u0004\u0012\u00020\u0001`\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017" }, d2 = { "Lkotlinx/serialization/json/internal/DescriptorSchemaCache;", "", "<init>", "()V", "map", "", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/json/internal/DescriptorData;", "Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;", "set", "", "T", "descriptor", "key", "value", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;Ljava/lang/Object;)V", "getOrPut", "defaultValue", "Lkotlin/Function0;", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "get", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;)Ljava/lang/Object;", "Key", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nSchemaCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchemaCache.kt\nkotlinx/serialization/json/internal/DescriptorSchemaCache\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n381#2,7:54\n1#3:61\n*S KotlinDebug\n*F\n+ 1 SchemaCache.kt\nkotlinx/serialization/json/internal/DescriptorSchemaCache\n*L\n25#1:54,7\n*E\n" })
public final class DescriptorSchemaCache
{
    @NotNull
    private final Map<SerialDescriptor, Map<Key<Object>, Object>> map;
    
    public DescriptorSchemaCache() {
        this.map = CreateMapForCacheKt.createMapForCache(16);
    }
    
    public final <T> void set(@NotNull final SerialDescriptor descriptor, @NotNull final Key<T> key, @NotNull final T value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        final Map $this$getOrPut$iv = this.map;
        final int $i$f$getOrPut = 0;
        final Object value$iv = $this$getOrPut$iv.get(descriptor);
        Object o;
        if (value$iv == null) {
            final int n = 0;
            final Object answer$iv = CreateMapForCacheKt.createMapForCache(2);
            $this$getOrPut$iv.put(descriptor, answer$iv);
            o = answer$iv;
        }
        else {
            o = value$iv;
        }
        ((Map<Key<T>, T>)o).put(key, value);
    }
    
    @NotNull
    public final <T> T getOrPut(@NotNull final SerialDescriptor descriptor, @NotNull final Key<T> key, @NotNull final Function0<? extends T> defaultValue) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        final T value2 = this.get(descriptor, key);
        if (value2 != null) {
            final Object it = value2;
            final int n = 0;
            return (T)it;
        }
        final Object value = defaultValue.invoke();
        this.set(descriptor, (Key<Object>)key, value);
        return (T)value;
    }
    
    @Nullable
    public final <T> T get(@NotNull final SerialDescriptor descriptor, @NotNull final Key<T> key) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(key, "key");
        final Map map = this.map.get(descriptor);
        Object o = (map != null) ? map.get(key) : null;
        if (o == null) {
            o = null;
        }
        return (T)o;
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005" }, d2 = { "Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;", "T", "", "<init>", "()V", "kotlinx-serialization-json" })
    public static final class Key<T>
    {
    }
}
