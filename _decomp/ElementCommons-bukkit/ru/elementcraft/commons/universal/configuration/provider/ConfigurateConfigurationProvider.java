// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.configuration.provider;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.loader.AbstractConfigurationLoader;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.kotlin.ObjectMappingKt;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.TypeSerializer;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.TypeSerializerCollection;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.yaml.NodeStyle;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.yaml.YamlConfigurationLoader;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.CommentedConfigurationNode;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationOptions;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.commons.universal.configuration.configurate.serializer.ConfigurateSerializer;
import java.util.Collection;
import java.nio.file.Path;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000R
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002BG\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\b\u0002\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030	0\b\u0012\u0014\b\u0002\u0010
                                                   \u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0016J#\u0010\u0017\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001aJ\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0002J0\u0010\u001e\u001a\u00020\u0016"\u0004\b\u0001\u0010\u00012\u0006\u0010\u001f\u001a\u00020 2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00042
                                                   \u0010!\u001a\u0006\u0012\u0002\b\u00030"H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0018\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030	0\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001a\u0010
                                                   \u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004
                                                   \u0002\u0010\u0012¨\u0006#""" }, d2 = { "Lru/elementcraft/commons/universal/configuration/provider/ConfigurateConfigurationProvider;", "T", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "configurationClass", "Ljava/lang/Class;", "file", "Ljava/nio/file/Path;", "serializers", "", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/ConfigurateSerializer;", "options", "Lkotlin/Function1;", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationOptions;", "<init>", "(Ljava/lang/Class;Ljava/nio/file/Path;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V", "lock", "", "loadedConfiguration", "Ljava/lang/Object;", "get", "()Ljava/lang/Object;", "reload", "", "save", "clazz", "data", "(Ljava/lang/Class;Ljava/lang/Object;)V", "createLoader", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/yaml/YamlConfigurationLoader;", "doReload", "registerSerializer", "builder", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/TypeSerializerCollection$Builder;", "serializer", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/TypeSerializer;", "universal" })
@SourceDebugExtension({ """
                        SMAP
                        ConfigurateConfigurationProvider.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ConfigurateConfigurationProvider.kt
                        ru/elementcraft/commons/universal/configuration/provider/ConfigurateConfigurationProvider
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 3 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,83:1
                        1#2:84
                        1863#3,2:85
                        *S KotlinDebug
                        *F
                        + 1 ConfigurateConfigurationProvider.kt
                        ru/elementcraft/commons/universal/configuration/provider/ConfigurateConfigurationProvider
                        *L
                        54#1:85,2
                        *E
                        """ })
public final class ConfigurateConfigurationProvider<T> implements ConfigurationProvider<T>
{
    @NotNull
    private final Class<T> configurationClass;
    @NotNull
    private final Path file;
    @NotNull
    private final Collection<ConfigurateSerializer<?>> serializers;
    @NotNull
    private final Function1<ConfigurationOptions, ConfigurationOptions> options;
    @NotNull
    private final Object lock;
    @Nullable
    private T loadedConfiguration;
    
    public ConfigurateConfigurationProvider(@NotNull final Class<T> configurationClass, @NotNull final Path file, @NotNull final Collection<? extends ConfigurateSerializer<?>> serializers, @NotNull final Function1<? super ConfigurationOptions, ? extends ConfigurationOptions> options) {
        Intrinsics.checkNotNullParameter(configurationClass, "configurationClass");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        Intrinsics.checkNotNullParameter(options, "options");
        this.configurationClass = configurationClass;
        this.file = file;
        this.serializers = (Collection<ConfigurateSerializer<?>>)serializers;
        this.options = (Function1<ConfigurationOptions, ConfigurationOptions>)options;
        this.lock = new Object();
    }
    
    @Override
    public T get() {
        synchronized (this.lock) {
            final int n = 0;
            if (this.loadedConfiguration == null) {
                this.doReload();
            }
            final T loadedConfiguration = this.loadedConfiguration;
            Intrinsics.checkNotNull(loadedConfiguration);
            return loadedConfiguration;
        }
    }
    
    @Override
    public void reload() {
        synchronized (this.lock) {
            final int n = 0;
            this.doReload();
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    @Override
    public void save(@NotNull final Class<T> clazz, final T data) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        final YamlConfigurationLoader loader = this.createLoader();
        final CommentedConfigurationNode node = loader.createNode().set(clazz, data);
        loader.save(node);
    }
    
    @Override
    public void save() {
        final YamlConfigurationLoader loader = this.createLoader();
        final T value = this.get();
        Intrinsics.checkNotNull(value);
        final Object loaded = value;
        final CommentedConfigurationNode node = loader.createNode().set((Type)loaded.getClass(), loaded);
        loader.save(node);
    }
    
    private final YamlConfigurationLoader createLoader() {
        final YamlConfigurationLoader build = ((AbstractConfigurationLoader.Builder<YamlConfigurationLoader.Builder, L>)((AbstractConfigurationLoader.Builder<YamlConfigurationLoader.Builder, L>)YamlConfigurationLoader.builder()).path(this.file).nodeStyle(NodeStyle.BLOCK).indent(2)).defaultOptions(ConfigurateConfigurationProvider::createLoader$lambda$5).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }
    
    private final void doReload() {
        final YamlConfigurationLoader loader = this.createLoader();
        final CommentedConfigurationNode node = loader.load();
        this.loadedConfiguration = node.get(this.configurationClass);
        loader.save(node);
    }
    
    private final <T> void registerSerializer(final TypeSerializerCollection.Builder builder, final Class<T> clazz, final TypeSerializer<?> serializer) {
        Intrinsics.checkNotNull(serializer, "null cannot be cast to non-null type org.spongepowered.configurate.serialize.TypeSerializer<T of ru.elementcraft.commons.universal.configuration.provider.ConfigurateConfigurationProvider.registerSerializer>");
        builder.register(clazz, (TypeSerializer<? super T>)serializer);
    }
    
    private static final ConfigurationOptions _init_$lambda$0(final ConfigurationOptions it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }
    
    private static final void createLoader$lambda$5$lambda$4(final ConfigurateConfigurationProvider this$0, final TypeSerializerCollection.Builder builder) {
        final Iterable $this$forEach$iv = this$0.serializers;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final ConfigurateSerializer serializer = (ConfigurateSerializer)element$iv;
            final int n = 0;
            Intrinsics.checkNotNull(builder);
            this$0.registerSerializer(builder, serializer.getClazz(), serializer);
        }
        builder.registerAnnotatedObjects(ObjectMappingKt.objectMapperFactory());
    }
    
    private static final ConfigurationOptions createLoader$lambda$5(final ConfigurateConfigurationProvider this$0, final ConfigurationOptions it) {
        final Function1<ConfigurationOptions, ConfigurationOptions> options = this$0.options;
        final ConfigurationOptions serializers = it.shouldCopyDefaults(true).serializers(ConfigurateConfigurationProvider::createLoader$lambda$5$lambda$4);
        Intrinsics.checkNotNullExpressionValue(serializers, "serializers(...)");
        return options.invoke(serializers);
    }
}
