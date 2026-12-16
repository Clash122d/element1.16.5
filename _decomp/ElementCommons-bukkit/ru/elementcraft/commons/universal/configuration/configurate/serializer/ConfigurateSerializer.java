// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.configuration.configurate.serializer;

import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.TypeSerializer;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000 
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u0006\u0010	R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000b¨\u0006\f""" }, d2 = { "Lru/elementcraft/commons/universal/configuration/configurate/serializer/ConfigurateSerializer;", "T", "", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/TypeSerializer;", "clazz", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;)V", "getClazz", "()Ljava/lang/Class;", "universal" })
public abstract class ConfigurateSerializer<T> implements TypeSerializer<T>
{
    @NotNull
    private final Class<T> clazz;
    
    public ConfigurateSerializer(@NotNull final Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.clazz = clazz;
    }
    
    @NotNull
    public final Class<T> getClazz() {
        return this.clazz;
    }
    
    public ConfigurateSerializer(@NotNull final KClass<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this(JvmClassMappingKt.getJavaClass(clazz));
    }
}
