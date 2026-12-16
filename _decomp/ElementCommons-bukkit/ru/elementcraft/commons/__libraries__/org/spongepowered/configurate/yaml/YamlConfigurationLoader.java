// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.yaml;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.UnmodifiableCollections;
import java.sql.Timestamp;
import java.util.Date;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.loader.ParsingException;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ScopedConfigurationNode;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationOptions;
import java.io.Writer;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import java.io.Reader;
import java.io.BufferedReader;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.DumperOptions;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.loader.CommentHandlers;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.loader.CommentHandler;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.CommentedConfigurationNode;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.loader.AbstractConfigurationLoader;

public final class YamlConfigurationLoader extends AbstractConfigurationLoader<CommentedConfigurationNode>
{
    private static final Set<Class<?>> NATIVE_TYPES;
    private final ThreadLocal<ConfigurateYaml> yaml;
    
    public static Builder builder() {
        return new Builder();
    }
    
    private YamlConfigurationLoader(final Builder builder) {
        super(builder, new CommentHandler[] { CommentHandlers.HASH });
        final DumperOptions opts = builder.options;
        opts.setDefaultFlowStyle(NodeStyle.asSnakeYaml(builder.style));
        this.yaml = ThreadLocal.withInitial(() -> new ConfigurateYaml(opts));
    }
    
    @Override
    protected void loadInternal(final CommentedConfigurationNode node, final BufferedReader reader) {
        node.raw(this.yaml.get().loadConfigurate(reader));
    }
    
    @Override
    protected void saveInternal(final ConfigurationNode node, final Writer writer) {
        this.yaml.get().dump(node.raw(), writer);
    }
    
    @Override
    public CommentedConfigurationNode createNode(final ConfigurationOptions options) {
        return CommentedConfigurationNode.root(options);
    }
    
    static {
        NATIVE_TYPES = UnmodifiableCollections.toSet(Boolean.class, Integer.class, Long.class, BigInteger.class, Double.class, byte[].class, String.class, Date.class, java.sql.Date.class, Timestamp.class);
    }
    
    public static final class Builder extends AbstractConfigurationLoader.Builder<Builder, YamlConfigurationLoader>
    {
        private final DumperOptions options;
        private NodeStyle style;
        
        Builder() {
            this.options = new DumperOptions();
            this.indent(4);
            this.defaultOptions(o -> o.nativeTypes(YamlConfigurationLoader.NATIVE_TYPES));
        }
        
        public Builder indent(final int indent) {
            this.options.setIndent(indent);
            return this;
        }
        
        public int indent() {
            return this.options.getIndent();
        }
        
        public Builder nodeStyle(final NodeStyle style) {
            this.style = style;
            return this;
        }
        
        public NodeStyle nodeStyle() {
            return this.style;
        }
        
        @Override
        public YamlConfigurationLoader build() {
            return new YamlConfigurationLoader(this, null);
        }
    }
}
