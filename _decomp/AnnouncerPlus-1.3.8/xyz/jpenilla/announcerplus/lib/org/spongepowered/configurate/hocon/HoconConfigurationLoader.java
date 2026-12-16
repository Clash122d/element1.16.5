// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.hocon;

import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigOriginFactory;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.util.UnmodifiableCollections;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ScopedConfigurationNode;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationOptions;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.CommentedConfigurationNodeIntermediary;
import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigValueFactory;
import java.util.ArrayList;
import java.io.IOException;
import java.io.Writer;
import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigList;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigObject;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.com.typesafe.config.Config;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigException;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.loader.ParsingException;
import java.io.Reader;
import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigFactory;
import java.io.BufferedReader;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurateException;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.loader.CommentHandlers;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.loader.CommentHandler;
import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigValue;
import java.lang.reflect.Constructor;
import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigOrigin;
import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigRenderOptions;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.CommentedConfigurationNode;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.loader.AbstractConfigurationLoader;

public final class HoconConfigurationLoader extends AbstractConfigurationLoader<CommentedConfigurationNode>
{
    private static final Set<Class<?>> NATIVE_TYPES;
    private static final ConfigRenderOptions DEFAULT_RENDER_OPTIONS;
    private static final ConfigOrigin CONFIGURATE_ORIGIN;
    private final ConfigRenderOptions render;
    private static final Constructor<? extends ConfigValue> CONFIG_OBJECT_CONSTRUCTOR;
    private static final Constructor<? extends ConfigValue> CONFIG_LIST_CONSTRUCTOR;
    
    public static Builder builder() {
        return new Builder();
    }
    
    private HoconConfigurationLoader(final Builder build) {
        super(build, new CommentHandler[] { CommentHandlers.HASH, CommentHandlers.DOUBLE_SLASH });
        this.render = build.render;
    }
    
    @Override
    protected void checkCanWrite(final ConfigurationNode node) throws ConfigurateException {
        if (!node.isMap() && !node.virtual() && node.raw() != null) {
            throw new ConfigurateException(node, "HOCON can only write nodes that are in map format!");
        }
    }
    
    @Override
    protected void loadInternal(final CommentedConfigurationNode node, final BufferedReader reader) throws ParsingException {
        Config hoconConfig;
        try {
            hoconConfig = ConfigFactory.parseReader(reader);
            hoconConfig = hoconConfig.resolve();
        }
        catch (final ConfigException ex) {
            throw new ParsingException(node, ex.origin().lineNumber(), 0, ex.origin().description(), null, ex);
        }
        for (final Map.Entry<String, ConfigValue> ent : hoconConfig.root().entrySet()) {
            readConfigValue(ent.getValue(), node.node(new Object[] { ent.getKey() }));
        }
    }
    
    private static void readConfigValue(final ConfigValue value, final CommentedConfigurationNode node) {
        if (!value.origin().comments().isEmpty()) {
            node.comment(value.origin().comments().stream().map(input -> {
                final String lineStripped = input.replace("\r", "");
                if (!lineStripped.isEmpty() && lineStripped.charAt(0) == ' ') {
                    return lineStripped.substring(1);
                }
                else {
                    return lineStripped;
                }
            }).collect((Collector<? super Object, ?, String>)Collectors.joining("\n")));
        }
        switch (value.valueType()) {
            case OBJECT: {
                final ConfigObject object = (ConfigObject)value;
                if (object.isEmpty()) {
                    node.raw((Object)Collections.emptyMap());
                    break;
                }
                for (final Map.Entry<String, ConfigValue> ent : object.entrySet()) {
                    readConfigValue(ent.getValue(), node.node(new Object[] { ent.getKey() }));
                }
                break;
            }
            case LIST: {
                final ConfigList list = (ConfigList)value;
                if (list.isEmpty()) {
                    node.raw((Object)Collections.emptyList());
                    break;
                }
                for (int i = 0; i < list.size(); ++i) {
                    readConfigValue(list.get(i), node.node(new Object[] { i }));
                }
                break;
            }
            case NULL: {
                return;
            }
            default: {
                node.raw(value.unwrapped());
                break;
            }
        }
    }
    
    @Override
    protected void saveInternal(final ConfigurationNode node, final Writer writer) throws ConfigurateException {
        try {
            if (!node.isMap() && (node.virtual() || node.raw() == null)) {
                writer.write(HoconConfigurationLoader.SYSTEM_LINE_SEPARATOR);
                return;
            }
            final ConfigValue value = fromValue(node);
            final String renderedValue = value.render(this.render);
            writer.write(renderedValue);
        }
        catch (final IOException io) {
            throw new ConfigurateException(node, io);
        }
    }
    
    private static ConfigValue fromValue(final ConfigurationNode node) {
        ConfigValue ret;
        if (node.isMap()) {
            final Map<String, ConfigValue> children = node.options().mapFactory().create();
            for (final Map.Entry<Object, ? extends ConfigurationNode> ent : node.childrenMap().entrySet()) {
                children.put(String.valueOf(ent.getKey()), fromValue((ConfigurationNode)ent.getValue()));
            }
            ret = newConfigObject(children);
        }
        else if (node.isList()) {
            final List<ConfigValue> children2 = new ArrayList<ConfigValue>();
            for (final ConfigurationNode ent2 : node.childrenList()) {
                children2.add(fromValue(ent2));
            }
            ret = newConfigList(children2);
        }
        else {
            ret = ConfigValueFactory.fromAnyRef(node.rawScalar(), HoconConfigurationLoader.CONFIGURATE_ORIGIN.description());
        }
        if (node instanceof CommentedConfigurationNodeIntermediary) {
            final CommentedConfigurationNodeIntermediary<?> commentedNode = (CommentedConfigurationNodeIntermediary<?>)node;
            final String origComment = commentedNode.comment();
            if (origComment != null) {
                ret = ret.withOrigin(ret.origin().withComments(Arrays.asList(HoconConfigurationLoader.CONFIGURATE_LINE_PATTERN.split(origComment))));
            }
        }
        return ret;
    }
    
    static ConfigValue newConfigObject(final Map<String, ConfigValue> vals) {
        try {
            return (ConfigValue)HoconConfigurationLoader.CONFIG_OBJECT_CONSTRUCTOR.newInstance(HoconConfigurationLoader.CONFIGURATE_ORIGIN, vals);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
    
    static ConfigValue newConfigList(final List<ConfigValue> vals) {
        try {
            return (ConfigValue)HoconConfigurationLoader.CONFIG_LIST_CONSTRUCTOR.newInstance(HoconConfigurationLoader.CONFIGURATE_ORIGIN, vals);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public CommentedConfigurationNode createNode(final ConfigurationOptions options) {
        return CommentedConfigurationNode.root(options.nativeTypes(HoconConfigurationLoader.NATIVE_TYPES));
    }
    
    static {
        NATIVE_TYPES = UnmodifiableCollections.toSet(Double.class, Long.class, Integer.class, Boolean.class, String.class, Number.class);
        DEFAULT_RENDER_OPTIONS = ConfigRenderOptions.defaults().setOriginComments(false).setJson(false);
        CONFIGURATE_ORIGIN = ConfigOriginFactory.newSimple("configurate-hocon");
        Class<? extends ConfigValue> objectClass;
        Class<? extends ConfigValue> listClass;
        try {
            objectClass = Class.forName("xyz.jpenilla.announcerplus.lib.com.typesafe.config.impl.SimpleConfigObject").asSubclass(ConfigValue.class);
            listClass = Class.forName("xyz.jpenilla.announcerplus.lib.com.typesafe.config.impl.SimpleConfigList").asSubclass(ConfigValue.class);
        }
        catch (final ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
        try {
            (CONFIG_OBJECT_CONSTRUCTOR = objectClass.getDeclaredConstructor(ConfigOrigin.class, Map.class)).setAccessible(true);
            (CONFIG_LIST_CONSTRUCTOR = listClass.getDeclaredConstructor(ConfigOrigin.class, List.class)).setAccessible(true);
        }
        catch (final NoSuchMethodException e2) {
            throw new ExceptionInInitializerError(e2);
        }
    }
    
    public static final class Builder extends AbstractConfigurationLoader.Builder<Builder, HoconConfigurationLoader>
    {
        private ConfigRenderOptions render;
        
        Builder() {
            this.render = HoconConfigurationLoader.DEFAULT_RENDER_OPTIONS;
        }
        
        public Builder prettyPrinting(final boolean prettyPrinting) {
            this.render = this.render.setFormatted(prettyPrinting);
            return this;
        }
        
        public Builder emitComments(final boolean emitComments) {
            this.render = this.render.setComments(emitComments);
            return this;
        }
        
        public Builder emitJsonCompatible(final boolean jsonCompatible) {
            this.render = this.render.setJson(jsonCompatible);
            return this;
        }
        
        @Override
        public HoconConfigurationLoader build() {
            this.defaultOptions(o -> o.nativeTypes(HoconConfigurationLoader.NATIVE_TYPES));
            return new HoconConfigurationLoader(this, null);
        }
    }
}
