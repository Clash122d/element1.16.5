// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.kotlin;

import java.lang.reflect.Method;
import java.lang.reflect.Member;
import java.lang.reflect.Executable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KFunction;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.ReflectJvmMapping;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import java.lang.reflect.AnnotatedElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KAnnotatedElement;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.FieldDiscoverer;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.ObjectMapper;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 1 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t\u001a\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\u0006\b\u0000\u0010\f\u0018\u0001H\u0086\b\u001a\u0006\u0010\r\u001a\u00020\u0001\u001a\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\f0\u000f\"\u0006\b\u0000\u0010\f\u0018\u0001H\u0081\b\u001a\"\u0010\u0010\u001a\u00020\u0011\"\u0006\b\u0000\u0010\f\u0018\u0001*\u0002H\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0086\b¢\u0006\u0002\u0010\u0014\"\u0016\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015" }, d2 = { "dataClassMapperFactory", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/ObjectMapper$Factory;", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "javaElement", "Ljava/lang/reflect/AnnotatedElement;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KAnnotatedElement;", "getJavaElement", "(Lkotlin/reflect/KAnnotatedElement;)Ljava/lang/reflect/AnnotatedElement;", "dataClassFieldDiscoverer", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/FieldDiscoverer;", "objectMapper", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/ObjectMapper;", "T", "objectMapperFactory", "typeTokenOf", "Lxyz/jpenilla/announcerplus/lib/io/leangen/geantyref/TypeToken;", "toNode", "", "target", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;", "(Ljava/lang/Object;Lorg/spongepowered/configurate/ConfigurationNode;)V", "extra-kotlin" })
public final class ObjectMappingKt
{
    private static final ObjectMapper.Factory dataClassMapperFactory;
    
    @NotNull
    public static final ObjectMapper.Factory objectMapperFactory() {
        final ObjectMapper.Factory dataClassMapperFactory = ObjectMappingKt.dataClassMapperFactory;
        Intrinsics.checkNotNullExpressionValue(dataClassMapperFactory, "dataClassMapperFactory");
        return dataClassMapperFactory;
    }
    
    @NotNull
    public static final FieldDiscoverer<?> dataClassFieldDiscoverer() {
        return DataClassFieldDiscoverer.INSTANCE;
    }
    
    private static final AnnotatedElement getJavaElement(final KAnnotatedElement $this$javaElement) {
        if ($this$javaElement instanceof KProperty) {
            Member member;
            if ((member = ReflectJvmMapping.getJavaField((KProperty<?>)$this$javaElement)) == null) {
                member = ReflectJvmMapping.getJavaGetter((KProperty<?>)$this$javaElement);
            }
            final Object javaType = member;
            if (javaType != null) {
                return (AnnotatedElement)javaType;
            }
        }
        else if ($this$javaElement instanceof KFunction) {
            final Method javaMethod = ReflectJvmMapping.getJavaMethod((KFunction<?>)$this$javaElement);
            final Executable javaType2 = (javaMethod != null) ? javaMethod : ((Executable)ReflectJvmMapping.getJavaConstructor((KFunction<?>)$this$javaElement));
            if (javaType2 != null) {
                return javaType2;
            }
        }
        return new WrappedElement($this$javaElement);
    }
    
    static {
        dataClassMapperFactory = ObjectMapper.factoryBuilder().addDiscoverer(DataClassFieldDiscoverer.INSTANCE).build();
    }
}
