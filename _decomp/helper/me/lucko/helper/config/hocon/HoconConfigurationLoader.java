// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.hocon;

import java.io.File;
import java.nio.file.Path;
import java.net.URL;
import java.io.BufferedWriter;
import java.util.concurrent.Callable;
import me.lucko.helper.config.loader.HeaderMode;
import java.util.function.UnaryOperator;
import me.lucko.helper.external.hocon.ConfigOriginFactory;
import java.util.Set;
import com.google.common.collect.ImmutableSet;
import me.lucko.helper.config.ConfigurationOptions;
import java.lang.reflect.InvocationTargetException;
import me.lucko.helper.external.hocon.ConfigValueFactory;
import java.util.ArrayList;
import java.io.Writer;
import me.lucko.helper.config.ConfigurationNode;
import java.util.List;
import me.lucko.helper.external.hocon.ConfigList;
import java.util.Collections;
import me.lucko.helper.external.hocon.ConfigObject;
import com.google.common.base.Joiner;
import java.io.IOException;
import java.util.Iterator;
import me.lucko.helper.external.hocon.Config;
import java.util.Map;
import java.io.Reader;
import me.lucko.helper.external.hocon.ConfigFactory;
import java.io.BufferedReader;
import me.lucko.helper.config.loader.CommentHandlers;
import me.lucko.helper.config.loader.CommentHandler;
import me.lucko.helper.external.hocon.ConfigValue;
import java.lang.reflect.Constructor;
import me.lucko.helper.external.hocon.ConfigParseOptions;
import me.lucko.helper.external.hocon.ConfigOrigin;
import me.lucko.helper.external.hocon.ConfigRenderOptions;
import java.util.regex.Pattern;
import me.lucko.helper.config.commented.CommentedConfigurationNode;
import me.lucko.helper.config.loader.AbstractConfigurationLoader;

public class HoconConfigurationLoader extends AbstractConfigurationLoader<CommentedConfigurationNode>
{
    public static final Pattern CRLF_MATCH;
    private static final ConfigRenderOptions DEFAULT_RENDER_OPTIONS;
    private static final ConfigOrigin CONFIGURATE_ORIGIN;
    private final ConfigRenderOptions render;
    private final ConfigParseOptions parse;
    private static final Constructor<? extends ConfigValue> CONFIG_OBJECT_CONSTRUCTOR;
    private static final Constructor<? extends ConfigValue> CONFIG_LIST_CONSTRUCTOR;
    
    public static ConfigRenderOptions defaultRenderOptions() {
        return HoconConfigurationLoader.DEFAULT_RENDER_OPTIONS;
    }
    
    public static ConfigParseOptions defaultParseOptions() {
        return ConfigParseOptions.defaults();
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    private HoconConfigurationLoader(final Builder build) {
        super(build, new CommentHandler[] { CommentHandlers.HASH, CommentHandlers.DOUBLE_SLASH });
        this.render = build.getRenderOptions();
        this.parse = build.getParseOptions();
    }
    
    public void loadInternal(final CommentedConfigurationNode node, final BufferedReader reader) throws IOException {
        Config hoconConfig = ConfigFactory.parseReader(reader, this.parse);
        hoconConfig = hoconConfig.resolve();
        for (final Map.Entry<String, ConfigValue> ent : hoconConfig.root().entrySet()) {
            readConfigValue(ent.getValue(), node.getNode(new Object[] { ent.getKey() }));
        }
    }
    
    private static void readConfigValue(final ConfigValue value, final CommentedConfigurationNode node) {
        if (!value.origin().comments().isEmpty()) {
            node.setComment(HoconConfigurationLoader.CRLF_MATCH.matcher(Joiner.on('\n').join((Iterable)value.origin().comments())).replaceAll(""));
        }
        switch (value.valueType()) {
            case OBJECT: {
                if (((ConfigObject)value).isEmpty()) {
                    node.setValue((Object)Collections.emptyMap());
                    break;
                }
                for (final Map.Entry<String, ConfigValue> ent : ((ConfigObject)value).entrySet()) {
                    readConfigValue(ent.getValue(), node.getNode(new Object[] { ent.getKey() }));
                }
                break;
            }
            case LIST: {
                final List<ConfigValue> values = (ConfigList)value;
                if (values.isEmpty()) {
                    node.setValue((Object)Collections.emptyList());
                    break;
                }
                for (int i = 0; i < values.size(); ++i) {
                    readConfigValue(values.get(i), node.getNode(new Object[] { i }));
                }
                break;
            }
            case NULL: {
                return;
            }
            default: {
                node.setValue(value.unwrapped());
                break;
            }
        }
    }
    
    @Override
    protected void saveInternal(final ConfigurationNode node, final Writer writer) throws IOException {
        if (node.isMap()) {
            final ConfigValue value = fromValue(node);
            final String renderedValue = value.render(this.render);
            writer.write(renderedValue);
            return;
        }
        if (node.getValue() == null) {
            writer.write(HoconConfigurationLoader.SYSTEM_LINE_SEPARATOR);
            return;
        }
        throw new IOException("HOCON cannot write nodes not in map format!");
    }
    
    private static ConfigValue fromValue(final ConfigurationNode node) {
        ConfigValue ret;
        if (node.isMap()) {
            final Map<String, ConfigValue> children = (Map<String, ConfigValue>)node.getOptions().getMapFactory().create();
            for (final Map.Entry<Object, ? extends ConfigurationNode> ent : node.getChildrenMap().entrySet()) {
                children.put(String.valueOf(ent.getKey()), fromValue((ConfigurationNode)ent.getValue()));
            }
            ret = newConfigObject(children);
        }
        else if (node.isList()) {
            final List<ConfigValue> children2 = new ArrayList<ConfigValue>();
            for (final ConfigurationNode ent2 : node.getChildrenList()) {
                children2.add(fromValue(ent2));
            }
            ret = newConfigList(children2);
        }
        else {
            ret = ConfigValueFactory.fromAnyRef(node.getValue(), HoconConfigurationLoader.CONFIGURATE_ORIGIN.description());
        }
        if (node instanceof CommentedConfigurationNode) {
            final CommentedConfigurationNode commentedNode = (CommentedConfigurationNode)node;
            final ConfigValue finalRet = ret;
            ret = commentedNode.getComment().map(comment -> finalRet.withOrigin(finalRet.origin().withComments(HoconConfigurationLoader.LINE_SPLITTER.splitToList((CharSequence)comment)))).orElse(ret);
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
    public CommentedConfigurationNode createEmptyNode(ConfigurationOptions options) {
        options = options.withNativeTypes((Set<Class<?>>)ImmutableSet.of((Object)Map.class, (Object)List.class, (Object)Double.class, (Object)Long.class, (Object)Integer.class, (Object)Boolean.class, (Object[])new Class[] { String.class, Number.class }));
        return CommentedConfigurationNode.root(options);
    }
    
    static {
        CRLF_MATCH = Pattern.compile("\r?");
        DEFAULT_RENDER_OPTIONS = ConfigRenderOptions.defaults().setOriginComments(false).setJson(false);
        CONFIGURATE_ORIGIN = ConfigOriginFactory.newSimple("configurate-hocon");
        Class<? extends ConfigValue> objectClass;
        Class<? extends ConfigValue> listClass;
        try {
            objectClass = Class.forName("me.lucko.helper.external.hocon.impl.SimpleConfigObject").asSubclass(ConfigValue.class);
            listClass = Class.forName("me.lucko.helper.external.hocon.impl.SimpleConfigList").asSubclass(ConfigValue.class);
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
    
    public static class Builder extends AbstractConfigurationLoader.Builder<Builder>
    {
        private ConfigRenderOptions render;
        private ConfigParseOptions parse;
        
        protected Builder() {
            this.render = HoconConfigurationLoader.defaultRenderOptions();
            this.parse = HoconConfigurationLoader.defaultParseOptions();
        }
        
        public Builder setRenderOptions(final ConfigRenderOptions options) {
            this.render = options;
            return this;
        }
        
        public ConfigRenderOptions getRenderOptions() {
            return this.render;
        }
        
        public Builder setParseOptions(final ConfigParseOptions options) {
            this.parse = options;
            return this;
        }
        
        public ConfigParseOptions getParseOptions() {
            return this.parse;
        }
        
        @Override
        public HoconConfigurationLoader build() {
            return new HoconConfigurationLoader(this, null);
        }
    }
}
