// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.kotlin.extensions;

import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ScopedConfigurationNode;
import java.util.List;
import java.util.function.Supplier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.NodePath;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 1 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000F\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\u0002\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0005H\u0086\u0002¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0007H\u0086\u0002\u001a\u001c\u0010\b\u001a\u0004\u0018\u0001H\t\"\u0006\b\u0000\u0010\t\u0018\u0001*\u00020\u0002H\u0086\b¢\u0006\u0002\u0010\n\u001a-\u0010\b\u001a\u0002H\t\"\u0006\b\u0000\u0010\t\u0018\u0001*\u00020\u00022\u000e\b\b\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\t0\fH\u0086\b\u00f8\u0001\u0000¢\u0006\u0002\u0010\r\u001a\"\u0010\b\u001a\u0002H\t\"\u0006\b\u0000\u0010\t\u0018\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u0002H\tH\u0086\b¢\u0006\u0002\u0010\u000e\u001a)\u0010\b\u001a\u0004\u0018\u0001H\u000f\"\b\b\u0000\u0010\u000f*\u00020\u0004*\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0011¢\u0006\u0002\u0010\u0012\u001a5\u0010\b\u001a\u0002H\u000f\"\b\b\u0000\u0010\u000f*\u00020\u0004*\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u000f0\f¢\u0006\u0002\u0010\u0013\u001a/\u0010\b\u001a\u0002H\u000f\"\b\b\u0000\u0010\u000f*\u00020\u0004*\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00112\u0006\u0010\u000b\u001a\u0002H\u000f¢\u0006\u0002\u0010\u0014\u001a*\u0010\u0015\u001a\n\u0012\u0004\u0012\u0002H\u000f\u0018\u00010\u0016\"\b\b\u0000\u0010\u000f*\u00020\u0004*\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0011\u001a6\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0016\"\b\b\u0000\u0010\u000f*\u00020\u0004*\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0016\u001aA\u0010\u0017\u001a\u0002H\u0018\"\b\b\u0000\u0010\u000f*\u00020\u0004\"\u000e\b\u0001\u0010\u0018*\b\u0012\u0004\u0012\u0002H\u00180\u0019*\u0002H\u00182\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00112\b\u0010\u001a\u001a\u0004\u0018\u0001H\u000f¢\u0006\u0002\u0010\u001b\u001a1\u0010\u0017\u001a\u00020\u0002\"\b\b\u0000\u0010\u000f*\u00020\u0004*\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00112\b\u0010\u001a\u001a\u0004\u0018\u0001H\u000f¢\u0006\u0002\u0010\u001c\u001a$\u0010\u001d\u001a\u00020\u001e\"\u0006\b\u0000\u0010\t\u0018\u0001*\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u0001H\tH\u0086\b¢\u0006\u0002\u0010\u001f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 " }, d2 = { "contains", "", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;", "path", "", "", "(Lorg/spongepowered/configurate/ConfigurationNode;[Ljava/lang/Object;)Z", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/NodePath;", "get", "V", "(Lorg/spongepowered/configurate/ConfigurationNode;)Ljava/lang/Object;", "default", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "(Lorg/spongepowered/configurate/ConfigurationNode;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "(Lorg/spongepowered/configurate/ConfigurationNode;Ljava/lang/Object;)Ljava/lang/Object;", "T", "type", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "(Lorg/spongepowered/configurate/ConfigurationNode;Lkotlin/reflect/KClass;)Ljava/lang/Object;", "(Lorg/spongepowered/configurate/ConfigurationNode;Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "(Lorg/spongepowered/configurate/ConfigurationNode;Lkotlin/reflect/KClass;Ljava/lang/Object;)Ljava/lang/Object;", "getList", "", "set", "N", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ScopedConfigurationNode;", "value", "(Lorg/spongepowered/configurate/ScopedConfigurationNode;Lkotlin/reflect/KClass;Ljava/lang/Object;)Lorg/spongepowered/configurate/ScopedConfigurationNode;", "(Lorg/spongepowered/configurate/ConfigurationNode;Lkotlin/reflect/KClass;Ljava/lang/Object;)Lorg/spongepowered/configurate/ConfigurationNode;", "typedSet", "", "(Lorg/spongepowered/configurate/ConfigurationNode;Ljava/lang/Object;)V", "extra-kotlin" })
public final class ConfigurationNodeExtensionsKt
{
    public static final boolean contains(@NotNull final ConfigurationNode $this$contains, @NotNull final Object[] path) {
        Intrinsics.checkNotNullParameter($this$contains, "$this$contains");
        Intrinsics.checkNotNullParameter(path, "path");
        return $this$contains.hasChild(path);
    }
    
    public static final boolean contains(@NotNull final ConfigurationNode $this$contains, @NotNull final NodePath path) {
        Intrinsics.checkNotNullParameter($this$contains, "$this$contains");
        Intrinsics.checkNotNullParameter(path, "path");
        return $this$contains.hasChild(path);
    }
    
    public static final boolean contains(@NotNull final ConfigurationNode $this$contains, @NotNull final Object path) {
        Intrinsics.checkNotNullParameter($this$contains, "$this$contains");
        Intrinsics.checkNotNullParameter(path, "path");
        return $this$contains.hasChild(path);
    }
    
    @Nullable
    public static final <T> T get(@NotNull final ConfigurationNode $this$get, @NotNull final KClass<T> type) {
        Intrinsics.checkNotNullParameter($this$get, "$this$get");
        Intrinsics.checkNotNullParameter(type, "type");
        return $this$get.get((Class<T>)JvmClassMappingKt.getJavaClass((KClass<V>)type));
    }
    
    @NotNull
    public static final <T> T get(@NotNull final ConfigurationNode $this$get, @NotNull final KClass<T> type, @NotNull final T default) {
        Intrinsics.checkNotNullParameter($this$get, "$this$get");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(default, "default");
        final T value = $this$get.get((Class<T>)JvmClassMappingKt.getJavaClass((KClass<V>)type), default);
        Intrinsics.checkNotNullExpressionValue(value, "get(type.java, default)");
        return value;
    }
    
    @NotNull
    public static final <T> T get(@NotNull final ConfigurationNode $this$get, @NotNull final KClass<T> type, @NotNull final Function0<? extends T> default) {
        Intrinsics.checkNotNullParameter($this$get, "$this$get");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(default, "default");
        final T value = $this$get.get(JvmClassMappingKt.getJavaClass(type), new ConfigurationNodeExtensionsKt$sam$java_util_function_Supplier$0(default));
        Intrinsics.checkNotNullExpressionValue(value, "get(type.java, default)");
        return value;
    }
    
    @Nullable
    public static final <T> List<T> getList(@NotNull final ConfigurationNode $this$getList, @NotNull final KClass<T> type) {
        Intrinsics.checkNotNullParameter($this$getList, "$this$getList");
        Intrinsics.checkNotNullParameter(type, "type");
        return $this$getList.getList((Class<T>)JvmClassMappingKt.getJavaClass((KClass<V>)type));
    }
    
    @NotNull
    public static final <T> List<T> getList(@NotNull final ConfigurationNode $this$getList, @NotNull final KClass<T> type, @NotNull final List<? extends T> default) {
        Intrinsics.checkNotNullParameter($this$getList, "$this$getList");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(default, "default");
        final List<Object> list = (List<Object>)$this$getList.getList((Class<T>)JvmClassMappingKt.getJavaClass((KClass<V>)type), (List<T>)default);
        Intrinsics.checkNotNullExpressionValue(list, "getList(type.java, default)");
        return (List<T>)list;
    }
    
    @NotNull
    public static final <T> ConfigurationNode set(@NotNull final ConfigurationNode $this$set, @NotNull final KClass<T> type, @Nullable final T value) {
        Intrinsics.checkNotNullParameter($this$set, "$this$set");
        Intrinsics.checkNotNullParameter(type, "type");
        final ConfigurationNode set = $this$set.set((Class<T>)JvmClassMappingKt.getJavaClass((KClass<V>)type), value);
        Intrinsics.checkNotNullExpressionValue(set, "set(type.java, value)");
        return set;
    }
    
    @NotNull
    public static final <T, N extends ScopedConfigurationNode<N>> N set(@NotNull final N $this$set, @NotNull final KClass<T> type, @Nullable final T value) {
        Intrinsics.checkNotNullParameter($this$set, "$this$set");
        Intrinsics.checkNotNullParameter(type, "type");
        final ScopedConfigurationNode set = $this$set.set((Class<T>)JvmClassMappingKt.getJavaClass((KClass<V>)type), value);
        Intrinsics.checkNotNullExpressionValue(set, "set(type.java, value)");
        return (N)set;
    }
}
