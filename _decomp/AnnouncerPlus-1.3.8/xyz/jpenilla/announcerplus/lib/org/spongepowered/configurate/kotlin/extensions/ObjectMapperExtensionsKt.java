// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.kotlin.extensions;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializerCollection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.ObjectMapper;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 1 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u0086\b\u001a(\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0004*\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006\u001a\u001d\u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0007\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\bH\u0086\b\u001a*\u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0007\"\b\b\u0000\u0010\u0002*\u00020\u0004*\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006¨\u0006\t" }, d2 = { "get", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/ObjectMapper;", "T", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/ObjectMapper$Factory;", "", "type", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/serialize/TypeSerializer;", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/serialize/TypeSerializerCollection;", "extra-kotlin" })
public final class ObjectMapperExtensionsKt
{
    @NotNull
    public static final <T> ObjectMapper<T> get(@NotNull final ObjectMapper.Factory $this$get, @NotNull final KClass<T> type) {
        Intrinsics.checkNotNullParameter($this$get, "$this$get");
        Intrinsics.checkNotNullParameter(type, "type");
        final ObjectMapper<Object> value = (ObjectMapper<Object>)$this$get.get((Class<T>)JvmClassMappingKt.getJavaClass((KClass<V>)type));
        Intrinsics.checkNotNullExpressionValue(value, "get(type.java)");
        return (ObjectMapper<T>)value;
    }
    
    @Nullable
    public static final <T> TypeSerializer<T> get(@NotNull final TypeSerializerCollection $this$get, @NotNull final KClass<T> type) {
        Intrinsics.checkNotNullParameter($this$get, "$this$get");
        Intrinsics.checkNotNullParameter(type, "type");
        return $this$get.get((Class<T>)JvmClassMappingKt.getJavaClass((KClass<T>)type));
    }
}
