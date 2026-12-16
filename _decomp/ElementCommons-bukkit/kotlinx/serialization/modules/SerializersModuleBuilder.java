// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.modules;

import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import java.util.Iterator;
import kotlin.jvm.JvmName;
import kotlinx.serialization.internal.PlatformKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.PublishedApi;
import java.util.HashMap;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KClass;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0018\u001a\u00020\u0019\"\b\b\u0000\u0010\u001a*\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u001a0\tH\u0016JQ\u0010\u0018\u001a\u00020\u0019\"\b\b\u0000\u0010\u001a*\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u00062/\u0010\u001e\u001a+\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u001f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b( \u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\fH\u0016JF\u0010!\u001a\u00020\u0019\"\b\b\u0000\u0010\"*\u00020\u001b\"\b\b\u0001\u0010#*\u0002H\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\"0\u00062\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H#0\u00062\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H#0\tH\u0016JK\u0010'\u001a\u00020\u0019\"\b\b\u0000\u0010\"*\u00020\u001b2\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\"0\u00062)\u0010(\u001a%\u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b()\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\"\u0018\u00010\r0\fH\u0016JM\u0010*\u001a\u00020\u0019\"\b\b\u0000\u0010\"*\u00020\u001b2\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\"0\u00062+\u0010+\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\"\u0018\u00010\u00150\fH\u0016J\u000e\u0010,\u001a\u00020\u00192\u0006\u0010-\u001a\u00020.J2\u0010/\u001a\u00020\u0019\"\b\b\u0000\u0010\u001a*\u00020\u001b2\f\u00100\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u00062\u0006\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u00101\u001a\u00020\u0017H\u0001JS\u00102\u001a\u00020\u0019\"\b\b\u0000\u0010\"*\u00020\u001b2\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\"0\u00062)\u0010(\u001a%\u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b()\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\"\u0018\u00010\r0\f2\u0006\u00101\u001a\u00020\u0017H\u0001JU\u00103\u001a\u00020\u0019\"\b\b\u0000\u0010\"*\u00020\u001b2\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\"0\u00062+\u0010+\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\"\u0018\u00010\u00150\f2\u0006\u00101\u001a\u00020\u0017H\u0001JP\u00104\u001a\u00020\u0019\"\b\b\u0000\u0010\"*\u00020\u001b\"\b\b\u0001\u0010#*\u0002H\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\"0\u00062\f\u00105\u001a\b\u0012\u0004\u0012\u0002H#0\u00062\f\u00106\u001a\b\u0012\u0004\u0012\u0002H#0\t2\b\b\u0002\u00101\u001a\u00020\u0017H\u0001J\b\u00107\u001a\u00020.H\u0001R\u001e\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\b\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\n\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\r0\fj\u0006\u0012\u0002\b\u0003`\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\u000e\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000RI\u0010\u0010\u001a=\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012/\u0012-\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00150\fj\u0006\u0012\u0002\b\u0003`\u00110\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068" }, d2 = { "Lkotlinx/serialization/modules/SerializersModuleBuilder;", "Lkotlinx/serialization/modules/SerializersModuleCollector;", "<init>", "()V", "class2ContextualProvider", "", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/modules/ContextualProvider;", "polyBase2Serializers", "Lkotlinx/serialization/KSerializer;", "polyBase2DefaultSerializerProvider", "Lkotlinx/serialization/modules/PolymorphicSerializerProvider;", "Lkotlin/Function1;", "Lkotlinx/serialization/SerializationStrategy;", "polyBase2NamedSerializers", "", "polyBase2DefaultDeserializerProvider", "Lkotlinx/serialization/modules/PolymorphicDeserializerProvider;", "Lkotlin/ParameterName;", "name", "className", "Lkotlinx/serialization/DeserializationStrategy;", "hasInterfaceContextualSerializers", "", "contextual", "", "T", "", "kClass", "serializer", "provider", "", "typeArgumentsSerializers", "polymorphic", "Base", "Sub", "baseClass", "actualClass", "actualSerializer", "polymorphicDefaultSerializer", "defaultSerializerProvider", "value", "polymorphicDefaultDeserializer", "defaultDeserializerProvider", "include", "module", "Lkotlinx/serialization/modules/SerializersModule;", "registerSerializer", "forClass", "allowOverwrite", "registerDefaultPolymorphicSerializer", "registerDefaultPolymorphicDeserializer", "registerPolymorphicSerializer", "concreteClass", "concreteSerializer", "build", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nSerializersModuleBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuilder\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n381#2,7:273\n381#2,7:280\n1#3:287\n*S KotlinDebug\n*F\n+ 1 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuilder\n*L\n197#1:273,7\n199#1:280,7\n*E\n" })
public final class SerializersModuleBuilder implements SerializersModuleCollector
{
    @NotNull
    private final Map<KClass<?>, ContextualProvider> class2ContextualProvider;
    @NotNull
    private final Map<KClass<?>, Map<KClass<?>, KSerializer<?>>> polyBase2Serializers;
    @NotNull
    private final Map<KClass<?>, Function1<?, SerializationStrategy<?>>> polyBase2DefaultSerializerProvider;
    @NotNull
    private final Map<KClass<?>, Map<String, KSerializer<?>>> polyBase2NamedSerializers;
    @NotNull
    private final Map<KClass<?>, Function1<String, DeserializationStrategy<?>>> polyBase2DefaultDeserializerProvider;
    private boolean hasInterfaceContextualSerializers;
    
    @PublishedApi
    public SerializersModuleBuilder() {
        this.class2ContextualProvider = new HashMap<KClass<?>, ContextualProvider>();
        this.polyBase2Serializers = new HashMap<KClass<?>, Map<KClass<?>, KSerializer<?>>>();
        this.polyBase2DefaultSerializerProvider = new HashMap<KClass<?>, Function1<?, SerializationStrategy<?>>>();
        this.polyBase2NamedSerializers = new HashMap<KClass<?>, Map<String, KSerializer<?>>>();
        this.polyBase2DefaultDeserializerProvider = new HashMap<KClass<?>, Function1<String, DeserializationStrategy<?>>>();
    }
    
    @Override
    public <T> void contextual(@NotNull final KClass<T> kClass, @NotNull final KSerializer<T> serializer) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        registerSerializer$default(this, kClass, new ContextualProvider.Argless(serializer), false, 4, null);
    }
    
    @Override
    public <T> void contextual(@NotNull final KClass<T> kClass, @NotNull final Function1<? super List<? extends KSerializer<?>>, ? extends KSerializer<?>> provider) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(provider, "provider");
        registerSerializer$default(this, kClass, new ContextualProvider.WithTypeArguments(provider), false, 4, null);
    }
    
    @Override
    public <Base, Sub extends Base> void polymorphic(@NotNull final KClass<Base> baseClass, @NotNull final KClass<Sub> actualClass, @NotNull final KSerializer<Sub> actualSerializer) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(actualClass, "actualClass");
        Intrinsics.checkNotNullParameter(actualSerializer, "actualSerializer");
        registerPolymorphicSerializer$default(this, baseClass, actualClass, actualSerializer, false, 8, null);
    }
    
    @Override
    public <Base> void polymorphicDefaultSerializer(@NotNull final KClass<Base> baseClass, @NotNull final Function1<? super Base, ? extends SerializationStrategy<? super Base>> defaultSerializerProvider) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultSerializerProvider, "defaultSerializerProvider");
        this.registerDefaultPolymorphicSerializer(baseClass, defaultSerializerProvider, false);
    }
    
    @Override
    public <Base> void polymorphicDefaultDeserializer(@NotNull final KClass<Base> baseClass, @NotNull final Function1<? super String, ? extends DeserializationStrategy<? extends Base>> defaultDeserializerProvider) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultDeserializerProvider, "defaultDeserializerProvider");
        this.registerDefaultPolymorphicDeserializer(baseClass, defaultDeserializerProvider, false);
    }
    
    public final void include(@NotNull final SerializersModule module) {
        Intrinsics.checkNotNullParameter(module, "module");
        module.dumpTo(this);
    }
    
    @JvmName(name = "registerSerializer")
    public final <T> void registerSerializer(@NotNull final KClass<T> forClass, @NotNull final ContextualProvider provider, final boolean allowOverwrite) {
        Intrinsics.checkNotNullParameter(forClass, "forClass");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (!allowOverwrite) {
            final ContextualProvider previous = this.class2ContextualProvider.get(forClass);
            if (previous != null && !Intrinsics.areEqual(previous, provider)) {
                throw new SerializerAlreadyRegisteredException("Contextual serializer or serializer provider for " + forClass + " already registered in this module");
            }
        }
        this.class2ContextualProvider.put(forClass, provider);
        if (PlatformKt.isInterface(forClass)) {
            this.hasInterfaceContextualSerializers = true;
        }
    }
    
    public static /* synthetic */ void registerSerializer$default(final SerializersModuleBuilder serializersModuleBuilder, final KClass forClass, final ContextualProvider provider, boolean allowOverwrite, final int n, final Object o) {
        if ((n & 0x4) != 0x0) {
            allowOverwrite = false;
        }
        serializersModuleBuilder.registerSerializer((KClass<Object>)forClass, provider, allowOverwrite);
    }
    
    @JvmName(name = "registerDefaultPolymorphicSerializer")
    public final <Base> void registerDefaultPolymorphicSerializer(@NotNull final KClass<Base> baseClass, @NotNull final Function1<? super Base, ? extends SerializationStrategy<? super Base>> defaultSerializerProvider, final boolean allowOverwrite) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultSerializerProvider, "defaultSerializerProvider");
        final Function1 previous = this.polyBase2DefaultSerializerProvider.get(baseClass);
        if (previous != null && !Intrinsics.areEqual(previous, defaultSerializerProvider) && !allowOverwrite) {
            throw new IllegalArgumentException("Default serializers provider for " + baseClass + " is already registered: " + previous);
        }
        this.polyBase2DefaultSerializerProvider.put(baseClass, (Function1<?, SerializationStrategy<?>>)defaultSerializerProvider);
    }
    
    @JvmName(name = "registerDefaultPolymorphicDeserializer")
    public final <Base> void registerDefaultPolymorphicDeserializer(@NotNull final KClass<Base> baseClass, @NotNull final Function1<? super String, ? extends DeserializationStrategy<? extends Base>> defaultDeserializerProvider, final boolean allowOverwrite) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultDeserializerProvider, "defaultDeserializerProvider");
        final Function1 previous = this.polyBase2DefaultDeserializerProvider.get(baseClass);
        if (previous != null && !Intrinsics.areEqual(previous, defaultDeserializerProvider) && !allowOverwrite) {
            throw new IllegalArgumentException("Default deserializers provider for " + baseClass + " is already registered: " + previous);
        }
        this.polyBase2DefaultDeserializerProvider.put(baseClass, (Function1<String, DeserializationStrategy<?>>)defaultDeserializerProvider);
    }
    
    @JvmName(name = "registerPolymorphicSerializer")
    public final <Base, Sub extends Base> void registerPolymorphicSerializer(@NotNull final KClass<Base> baseClass, @NotNull final KClass<Sub> concreteClass, @NotNull final KSerializer<Sub> concreteSerializer, final boolean allowOverwrite) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(concreteClass, "concreteClass");
        Intrinsics.checkNotNullParameter(concreteSerializer, "concreteSerializer");
        final String name = concreteSerializer.getDescriptor().getSerialName();
        final Map $this$getOrPut$iv = this.polyBase2Serializers;
        final int $i$f$getOrPut = 0;
        final Object value$iv = $this$getOrPut$iv.get(baseClass);
        Object o;
        if (value$iv == null) {
            final int n = 0;
            final Object answer$iv = new HashMap();
            $this$getOrPut$iv.put(baseClass, answer$iv);
            o = answer$iv;
        }
        else {
            o = value$iv;
        }
        final Map baseClassSerializers = (Map)o;
        final KSerializer previousSerializer = baseClassSerializers.get(concreteClass);
        final Map $this$getOrPut$iv2 = this.polyBase2NamedSerializers;
        final int $i$f$getOrPut2 = 0;
        final Object value$iv2 = $this$getOrPut$iv2.get(baseClass);
        Object o2;
        if (value$iv2 == null) {
            final int n2 = 0;
            final Object answer$iv2 = new HashMap();
            $this$getOrPut$iv2.put(baseClass, answer$iv2);
            o2 = answer$iv2;
        }
        else {
            o2 = value$iv2;
        }
        final Map names = (Map)o2;
        if (allowOverwrite) {
            if (previousSerializer != null) {
                names.remove(previousSerializer.getDescriptor().getSerialName());
            }
            baseClassSerializers.put(concreteClass, concreteSerializer);
            names.put(name, concreteSerializer);
            return;
        }
        if (previousSerializer != null) {
            if (!Intrinsics.areEqual(previousSerializer, concreteSerializer)) {
                throw new SerializerAlreadyRegisteredException(baseClass, concreteClass);
            }
            final KSerializer kSerializer = names.remove(previousSerializer.getDescriptor().getSerialName());
        }
        final KSerializer previousByName = names.get(name);
        if (previousByName != null) {
            final Map<KClass<?>, KSerializer<?>> value = this.polyBase2Serializers.get(baseClass);
            Intrinsics.checkNotNull(value);
            while (true) {
                for (final Map.Entry next : MapsKt___MapsKt.asSequence((Map<?, ?>)value)) {
                    final Map.Entry it = next;
                    final int n3 = 0;
                    if (it.getValue() == previousByName) {
                        final Map.Entry entry = next;
                        final Map.Entry conflictingClass = entry;
                        throw new IllegalArgumentException("Multiple polymorphic serializers for base class '" + baseClass + "' have the same serial name '" + name + "': '" + concreteClass + "' and '" + conflictingClass + '\'');
                    }
                }
                final Map.Entry entry = null;
                continue;
            }
        }
        baseClassSerializers.put(concreteClass, concreteSerializer);
        names.put(name, concreteSerializer);
    }
    
    public static /* synthetic */ void registerPolymorphicSerializer$default(final SerializersModuleBuilder serializersModuleBuilder, final KClass baseClass, final KClass concreteClass, final KSerializer concreteSerializer, boolean allowOverwrite, final int n, final Object o) {
        if ((n & 0x8) != 0x0) {
            allowOverwrite = false;
        }
        serializersModuleBuilder.registerPolymorphicSerializer((KClass<Object>)baseClass, concreteClass, (KSerializer<Object>)concreteSerializer, allowOverwrite);
    }
    
    @PublishedApi
    @NotNull
    public final SerializersModule build() {
        return new SerialModuleImpl(this.class2ContextualProvider, this.polyBase2Serializers, this.polyBase2DefaultSerializerProvider, this.polyBase2NamedSerializers, this.polyBase2DefaultDeserializerProvider, this.hasInterfaceContextualSerializers);
    }
    
    @Deprecated(message = "Deprecated in favor of function with more precise name: polymorphicDefaultDeserializer", replaceWith = @ReplaceWith(expression = "polymorphicDefaultDeserializer(baseClass, defaultDeserializerProvider)", imports = {}), level = DeprecationLevel.WARNING)
    @Override
    @java.lang.Deprecated
    public <Base> void polymorphicDefault(@NotNull final KClass<Base> baseClass, @NotNull final Function1<? super String, ? extends DeserializationStrategy<? extends Base>> defaultDeserializerProvider) {
        DefaultImpls.polymorphicDefault(this, baseClass, defaultDeserializerProvider);
    }
}
