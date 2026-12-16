// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.modules;

import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.JvmField;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KClass;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u00ee\u0001\u0012\u0016\u0010\u0002\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012*\u0010\u0006\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00030\u0003\u0012.\u0010\b\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000b0\nj\u0006\u0012\u0002\b\u0003`\t0\u0003\u0012&\u0010\f\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00030\u0003\u0012A\u0010\u000e\u001a=\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012/\u0012-\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00130\nj\u0006\u0012\u0002\b\u0003`\u000f0\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u001a\u001a\n\u0012\u0004\u0012\u0002H\u001b\u0018\u00010\u000b\"\b\b\u0000\u0010\u001b*\u00020\u001c2\u000e\u0010\u001d\u001a\n\u0012\u0006\b\u0000\u0012\u0002H\u001b0\u00042\u0006\u0010\u001e\u001a\u0002H\u001bH\u0016¢\u0006\u0002\u0010\u001fJ4\u0010\u001a\u001a\n\u0012\u0004\u0012\u0002H\u001b\u0018\u00010\u0013\"\b\b\u0000\u0010\u001b*\u00020\u001c2\u000e\u0010\u001d\u001a\n\u0012\u0006\b\u0000\u0012\u0002H\u001b0\u00042\b\u0010 \u001a\u0004\u0018\u00010\rH\u0016J:\u0010!\u001a\n\u0012\u0004\u0012\u0002H\u001b\u0018\u00010\u0007\"\b\b\u0000\u0010\u001b*\u00020\u001c2\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u00042\u0010\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070$H\u0016J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016R\u001e\u0010\u0002\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u0006\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00030\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R6\u0010\b\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000b0\nj\u0006\u0012\u0002\b\u0003`\t0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\f\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RI\u0010\u000e\u001a=\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012/\u0012-\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00130\nj\u0006\u0012\u0002\b\u0003`\u000f0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u0015X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006)" }, d2 = { "Lkotlinx/serialization/modules/SerialModuleImpl;", "Lkotlinx/serialization/modules/SerializersModule;", "class2ContextualFactory", "", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/modules/ContextualProvider;", "polyBase2Serializers", "Lkotlinx/serialization/KSerializer;", "polyBase2DefaultSerializerProvider", "Lkotlinx/serialization/modules/PolymorphicSerializerProvider;", "Lkotlin/Function1;", "Lkotlinx/serialization/SerializationStrategy;", "polyBase2NamedSerializers", "", "polyBase2DefaultDeserializerProvider", "Lkotlinx/serialization/modules/PolymorphicDeserializerProvider;", "Lkotlin/ParameterName;", "name", "className", "Lkotlinx/serialization/DeserializationStrategy;", "hasInterfaceContextualSerializers", "", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Z)V", "getHasInterfaceContextualSerializers$kotlinx_serialization_core", "()Z", "getPolymorphic", "T", "", "baseClass", "value", "(Lkotlin/reflect/KClass;Ljava/lang/Object;)Lkotlinx/serialization/SerializationStrategy;", "serializedClassName", "getContextual", "kClass", "typeArgumentsSerializers", "", "dumpTo", "", "collector", "Lkotlinx/serialization/modules/SerializersModuleCollector;", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nSerializersModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersModule.kt\nkotlinx/serialization/modules/SerialModuleImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,245:1\n216#2,2:246\n216#2:248\n216#2:249\n217#2:251\n217#2:252\n216#2,2:253\n216#2,2:255\n78#3:250\n*S KotlinDebug\n*F\n+ 1 SerializersModule.kt\nkotlinx/serialization/modules/SerialModuleImpl\n*L\n186#1:246,2\n196#1:248\n197#1:249\n197#1:251\n196#1:252\n206#1:253,2\n210#1:255,2\n201#1:250\n*E\n" })
public final class SerialModuleImpl extends SerializersModule
{
    @NotNull
    private final Map<KClass<?>, ContextualProvider> class2ContextualFactory;
    @JvmField
    @NotNull
    public final Map<KClass<?>, Map<KClass<?>, KSerializer<?>>> polyBase2Serializers;
    @NotNull
    private final Map<KClass<?>, Function1<?, SerializationStrategy<?>>> polyBase2DefaultSerializerProvider;
    @NotNull
    private final Map<KClass<?>, Map<String, KSerializer<?>>> polyBase2NamedSerializers;
    @NotNull
    private final Map<KClass<?>, Function1<String, DeserializationStrategy<?>>> polyBase2DefaultDeserializerProvider;
    private final boolean hasInterfaceContextualSerializers;
    
    public SerialModuleImpl(@NotNull final Map<KClass<?>, ? extends ContextualProvider> class2ContextualFactory, @NotNull final Map<KClass<?>, ? extends Map<KClass<?>, ? extends KSerializer<?>>> polyBase2Serializers, @NotNull final Map<KClass<?>, ? extends Function1<?, ? extends SerializationStrategy<?>>> polyBase2DefaultSerializerProvider, @NotNull final Map<KClass<?>, ? extends Map<String, ? extends KSerializer<?>>> polyBase2NamedSerializers, @NotNull final Map<KClass<?>, ? extends Function1<? super String, ? extends DeserializationStrategy<?>>> polyBase2DefaultDeserializerProvider, final boolean hasInterfaceContextualSerializers) {
        Intrinsics.checkNotNullParameter(class2ContextualFactory, "class2ContextualFactory");
        Intrinsics.checkNotNullParameter(polyBase2Serializers, "polyBase2Serializers");
        Intrinsics.checkNotNullParameter(polyBase2DefaultSerializerProvider, "polyBase2DefaultSerializerProvider");
        Intrinsics.checkNotNullParameter(polyBase2NamedSerializers, "polyBase2NamedSerializers");
        Intrinsics.checkNotNullParameter(polyBase2DefaultDeserializerProvider, "polyBase2DefaultDeserializerProvider");
        super(null);
        this.class2ContextualFactory = (Map<KClass<?>, ContextualProvider>)class2ContextualFactory;
        this.polyBase2Serializers = (Map<KClass<?>, Map<KClass<?>, KSerializer<?>>>)polyBase2Serializers;
        this.polyBase2DefaultSerializerProvider = (Map<KClass<?>, Function1<?, SerializationStrategy<?>>>)polyBase2DefaultSerializerProvider;
        this.polyBase2NamedSerializers = (Map<KClass<?>, Map<String, KSerializer<?>>>)polyBase2NamedSerializers;
        this.polyBase2DefaultDeserializerProvider = (Map<KClass<?>, Function1<String, DeserializationStrategy<?>>>)polyBase2DefaultDeserializerProvider;
        this.hasInterfaceContextualSerializers = hasInterfaceContextualSerializers;
    }
    
    @Override
    public boolean getHasInterfaceContextualSerializers$kotlinx_serialization_core() {
        return this.hasInterfaceContextualSerializers;
    }
    
    @Nullable
    @Override
    public <T> SerializationStrategy<T> getPolymorphic(@NotNull final KClass<? super T> baseClass, @NotNull final T value) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!baseClass.isInstance(value)) {
            return null;
        }
        final Map map = this.polyBase2Serializers.get(baseClass);
        final KSerializer kSerializer = (map != null) ? ((KSerializer)map.get(Reflection.getOrCreateKotlinClass(value.getClass()))) : null;
        final SerializationStrategy serializationStrategy;
        final SerializationStrategy registered = serializationStrategy = ((kSerializer instanceof SerializationStrategy) ? kSerializer : null);
        if (serializationStrategy != null) {
            return serializationStrategy;
        }
        final Function1<?, SerializationStrategy<?>> value2 = this.polyBase2DefaultSerializerProvider.get(baseClass);
        final Function1<?, SerializationStrategy<?>> function1 = TypeIntrinsics.isFunctionOfArity(value2, 1) ? value2 : null;
        return (function1 != null) ? ((SerializationStrategy<T>)function1.invoke(value)) : null;
    }
    
    @Nullable
    @Override
    public <T> DeserializationStrategy<T> getPolymorphic(@NotNull final KClass<? super T> baseClass, @Nullable final String serializedClassName) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        final Map map = this.polyBase2NamedSerializers.get(baseClass);
        final KSerializer kSerializer = (map != null) ? ((KSerializer)map.get(serializedClassName)) : null;
        final KSerializer kSerializer2;
        final KSerializer registered = kSerializer2 = ((kSerializer instanceof KSerializer) ? kSerializer : null);
        if (kSerializer2 != null) {
            return kSerializer2;
        }
        final Function1<String, DeserializationStrategy<?>> value = this.polyBase2DefaultDeserializerProvider.get(baseClass);
        final Function1<String, DeserializationStrategy<?>> function1 = TypeIntrinsics.isFunctionOfArity(value, 1) ? value : null;
        return (function1 != null) ? ((DeserializationStrategy<T>)function1.invoke(serializedClassName)) : null;
    }
    
    @Nullable
    @Override
    public <T> KSerializer<T> getContextual(@NotNull final KClass<T> kClass, @NotNull final List<? extends KSerializer<?>> typeArgumentsSerializers) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
        final ContextualProvider contextualProvider = this.class2ContextualFactory.get(kClass);
        final KSerializer<?> kSerializer = (contextualProvider != null) ? contextualProvider.invoke(typeArgumentsSerializers) : null;
        return (KSerializer<T>)((kSerializer instanceof KSerializer) ? kSerializer : null);
    }
    
    @Override
    public void dumpTo(@NotNull final SerializersModuleCollector collector) {
        Intrinsics.checkNotNullParameter(collector, "collector");
        Map $this$forEach$iv = this.class2ContextualFactory;
        int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n = 0;
            final KClass kclass = (KClass)entry.getKey();
            final ContextualProvider contextualProvider;
            final ContextualProvider serial = contextualProvider = (ContextualProvider)entry.getValue();
            if (contextualProvider instanceof ContextualProvider.Argless) {
                Intrinsics.checkNotNull(kclass, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                final KClass kClass = kclass;
                final KSerializer<?> serializer2 = ((ContextualProvider.Argless)serial).getSerializer();
                Intrinsics.checkNotNull(serializer2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                collector.contextual(kClass, serializer2);
            }
            else {
                if (!(contextualProvider instanceof ContextualProvider.WithTypeArguments)) {
                    throw new NoWhenBranchMatchedException();
                }
                collector.contextual((KClass<Object>)kclass, ((ContextualProvider.WithTypeArguments)serial).getProvider());
            }
        }
        $this$forEach$iv = this.polyBase2Serializers;
        $i$f$forEach = 0;
        for (final Map.Entry entry2 : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry2;
            final int n2 = 0;
            final KClass baseClass = (KClass)entry2.getKey();
            final Map $this$forEach$iv2;
            final Map classMap = $this$forEach$iv2 = (Map)entry2.getValue();
            final int $i$f$forEach2 = 0;
            for (final Map.Entry entry3 : $this$forEach$iv2.entrySet()) {
                final Map.Entry element$iv2 = entry3;
                final int n3 = 0;
                final KClass actualClass = (KClass)entry3.getKey();
                final KSerializer serializer = (KSerializer)entry3.getValue();
                Intrinsics.checkNotNull(baseClass, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                final KClass kClass2 = baseClass;
                Intrinsics.checkNotNull(actualClass, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                final KClass kClass3 = actualClass;
                final KSerializer $this$cast$iv = serializer;
                final int $i$f$cast = 0;
                Intrinsics.checkNotNull($this$cast$iv, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                collector.polymorphic((KClass<Object>)kClass2, kClass3, (KSerializer<Object>)$this$cast$iv);
            }
        }
        $this$forEach$iv = this.polyBase2DefaultSerializerProvider;
        $i$f$forEach = 0;
        for (final Map.Entry entry4 : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry4;
            final int n4 = 0;
            final KClass baseClass = (KClass)entry4.getKey();
            final Function1 provider = (Function1)entry4.getValue();
            Intrinsics.checkNotNull(baseClass, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            final KClass kClass4 = baseClass;
            Intrinsics.checkNotNull(provider, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"value\")] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>");
            collector.polymorphicDefaultSerializer((KClass<Object>)kClass4, (Function1<? super Object, ? extends SerializationStrategy<? super Object>>)TypeIntrinsics.beforeCheckcastToFunctionOfArity(provider, 1));
        }
        $this$forEach$iv = this.polyBase2DefaultDeserializerProvider;
        $i$f$forEach = 0;
        for (final Map.Entry entry5 : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry5;
            final int n5 = 0;
            final KClass baseClass = (KClass)entry5.getKey();
            final Function1 provider = (Function1)entry5.getValue();
            Intrinsics.checkNotNull(baseClass, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            final KClass kClass5 = baseClass;
            Intrinsics.checkNotNull(provider, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"className\")] kotlin.String?, kotlinx.serialization.DeserializationStrategy<kotlin.Any>?>");
            collector.polymorphicDefaultDeserializer((KClass<Object>)kClass5, (Function1<? super String, ? extends DeserializationStrategy<?>>)TypeIntrinsics.beforeCheckcastToFunctionOfArity(provider, 1));
        }
    }
}
