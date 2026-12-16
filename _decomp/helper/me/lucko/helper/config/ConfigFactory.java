// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config;

import me.lucko.helper.config.typeserializers.Text3TypeSerializer;
import me.lucko.helper.config.typeserializers.TextTypeSerializer;
import me.lucko.helper.text.Component;
import me.lucko.helper.config.typeserializers.ColoredStringTypeSerializer;
import me.lucko.helper.config.typeserializers.JsonTreeTypeSerializer;
import me.lucko.helper.datatree.DataTree;
import me.lucko.helper.config.typeserializers.BukkitTypeSerializer;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import me.lucko.helper.config.typeserializers.HelperTypeSerializer;
import me.lucko.helper.gson.GsonSerializable;
import me.lucko.helper.config.objectmapping.serialize.TypeSerializer;
import me.lucko.helper.config.typeserializers.GsonTypeSerializer;
import com.google.common.reflect.TypeToken;
import com.google.gson.JsonElement;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.OpenOption;
import java.nio.charset.StandardCharsets;
import org.yaml.snakeyaml.DumperOptions;
import java.io.File;
import me.lucko.helper.config.objectmapping.ObjectMapper;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.io.IOException;
import java.nio.file.Path;
import javax.annotation.Nonnull;
import me.lucko.helper.config.objectmapping.serialize.TypeSerializerCollection;
import me.lucko.helper.config.hocon.HoconConfigurationLoader;
import me.lucko.helper.config.commented.CommentedConfigurationNode;
import me.lucko.helper.config.gson.GsonConfigurationLoader;
import me.lucko.helper.config.yaml.YAMLConfigurationLoader;
import me.lucko.helper.config.loader.ConfigurationLoader;

public abstract class ConfigFactory<N extends ConfigurationNode, L extends ConfigurationLoader<N>>
{
    private static final ConfigFactory<ConfigurationNode, YAMLConfigurationLoader> YAML;
    private static final ConfigFactory<ConfigurationNode, GsonConfigurationLoader> GSON;
    private static final ConfigFactory<CommentedConfigurationNode, HoconConfigurationLoader> HOCON;
    private static final TypeSerializerCollection TYPE_SERIALIZERS;
    
    @Nonnull
    public static TypeSerializerCollection typeSerializers() {
        return ConfigFactory.TYPE_SERIALIZERS;
    }
    
    @Nonnull
    public static ConfigFactory<ConfigurationNode, YAMLConfigurationLoader> yaml() {
        return ConfigFactory.YAML;
    }
    
    @Nonnull
    public static ConfigFactory<ConfigurationNode, GsonConfigurationLoader> gson() {
        return ConfigFactory.GSON;
    }
    
    @Nonnull
    public static ConfigFactory<CommentedConfigurationNode, HoconConfigurationLoader> hocon() {
        return ConfigFactory.HOCON;
    }
    
    private ConfigFactory() {
    }
    
    @Nonnull
    public abstract L loader(@Nonnull final Path p0);
    
    @Nonnull
    public N load(@Nonnull final Path path) {
        try {
            return this.loader(path).load();
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public void save(@Nonnull final Path path, @Nonnull final ConfigurationNode node) {
        try {
            this.loader(path).save(node);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public <T> void load(@Nonnull final Path path, final T object) {
        try {
            final L loader = this.loader(path);
            final ObjectMapper.BoundInstance mapper = objectMapper(object);
            if (!Files.exists(path, new LinkOption[0])) {
                final N node = loader.createEmptyNode();
                mapper.serialize(node);
                loader.save(node);
            }
            else {
                final N node = loader.load();
                mapper.populate(node);
            }
        }
        catch (final ObjectMappingException | IOException e) {
            throw new ConfigurationException(e);
        }
    }
    
    @Nonnull
    public L loader(@Nonnull final File file) {
        return this.loader(file.toPath());
    }
    
    @Nonnull
    public N load(@Nonnull final File file) {
        return this.load(file.toPath());
    }
    
    public void save(@Nonnull final File file, @Nonnull final ConfigurationNode node) {
        this.save(file.toPath(), node);
    }
    
    public <T> void load(@Nonnull final File file, final T object) {
        this.load(file.toPath(), object);
    }
    
    @Nonnull
    public static <T> ObjectMapper<T> classMapper(@Nonnull final Class<T> clazz) {
        try {
            return ObjectMapper.forClass(clazz);
        }
        catch (final ObjectMappingException e) {
            throw new ConfigurationException(e);
        }
    }
    
    @Nonnull
    public static <T> ObjectMapper.BoundInstance objectMapper(@Nonnull final T object) {
        try {
            return ObjectMapper.forObject(object);
        }
        catch (final ObjectMappingException e) {
            throw new ConfigurationException(e);
        }
    }
    
    @Nonnull
    public static <T> T generate(@Nonnull final Class<T> clazz, @Nonnull final ConfigurationNode node) {
        try {
            return classMapper(clazz).bindToNew().populate(node);
        }
        catch (final ObjectMappingException e) {
            throw new ConfigurationException(e);
        }
    }
    
    @Nonnull
    public static <T> T populate(@Nonnull final T object, @Nonnull final ConfigurationNode node) {
        try {
            return objectMapper(object).populate(node);
        }
        catch (final ObjectMappingException e) {
            throw new ConfigurationException(e);
        }
    }
    
    static {
        YAML = new ConfigFactory<ConfigurationNode, YAMLConfigurationLoader>() {
            @Nonnull
            @Override
            public YAMLConfigurationLoader loader(@Nonnull final Path path) {
                final YAMLConfigurationLoader.Builder builder = (YAMLConfigurationLoader.Builder)((YAMLConfigurationLoader.Builder)YAMLConfigurationLoader.builder().setFlowStyle(DumperOptions.FlowStyle.BLOCK).setIndent(2).setSource()).setSink();
                builder.setDefaultOptions();
                return builder.build();
            }
        };
        GSON = new ConfigFactory<ConfigurationNode, GsonConfigurationLoader>() {
            @Nonnull
            @Override
            public GsonConfigurationLoader loader(@Nonnull final Path path) {
                final GsonConfigurationLoader.Builder builder = (GsonConfigurationLoader.Builder)((GsonConfigurationLoader.Builder)GsonConfigurationLoader.builder().setIndent(2).setSource()).setSink();
                builder.setDefaultOptions();
                return builder.build();
            }
        };
        HOCON = new ConfigFactory<CommentedConfigurationNode, HoconConfigurationLoader>() {
            @Nonnull
            @Override
            public HoconConfigurationLoader loader(@Nonnull final Path path) {
                final HoconConfigurationLoader.Builder builder = (HoconConfigurationLoader.Builder)((HoconConfigurationLoader.Builder)HoconConfigurationLoader.builder().setSource()).setSink();
                builder.setDefaultOptions();
                return builder.build();
            }
        };
        final TypeSerializerCollection helperSerializers = TypeSerializerCollection.create();
        helperSerializers.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)JsonElement.class), (TypeSerializer<? super Object>)GsonTypeSerializer.INSTANCE);
        helperSerializers.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)GsonSerializable.class), (TypeSerializer<? super Object>)HelperTypeSerializer.INSTANCE);
        helperSerializers.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)ConfigurationSerializable.class), (TypeSerializer<? super Object>)BukkitTypeSerializer.INSTANCE);
        helperSerializers.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)DataTree.class), (TypeSerializer<? super Object>)JsonTreeTypeSerializer.INSTANCE);
        helperSerializers.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)String.class), (TypeSerializer<? super Object>)ColoredStringTypeSerializer.INSTANCE);
        helperSerializers.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)Component.class), (TypeSerializer<? super Object>)TextTypeSerializer.INSTANCE);
        helperSerializers.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)me.lucko.helper.text3.Component.class), (TypeSerializer<? super Object>)Text3TypeSerializer.INSTANCE);
        TYPE_SERIALIZERS = helperSerializers.newChild();
    }
}
