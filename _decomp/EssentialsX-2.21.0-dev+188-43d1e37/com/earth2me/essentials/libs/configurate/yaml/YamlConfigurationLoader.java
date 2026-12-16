// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml;

import com.earth2me.essentials.libs.kyori.option.Option;
import com.earth2me.essentials.libs.kyori.option.OptionSchema;
import com.earth2me.essentials.libs.configurate.util.UnmodifiableCollections;
import java.sql.Timestamp;
import java.util.Date;
import java.math.BigInteger;
import com.earth2me.essentials.libs.configurate.loader.ParsingException;
import com.earth2me.essentials.libs.configurate.ScopedConfigurationNode;
import com.earth2me.essentials.libs.configurate.ConfigurationOptions;
import java.io.Writer;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import java.io.Reader;
import java.io.BufferedReader;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.DumperOptions;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.constructor.BaseConstructor;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.representer.Representer;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.constructor.Constructor;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.LoaderOptions;
import com.earth2me.essentials.libs.configurate.loader.CommentHandlers;
import com.earth2me.essentials.libs.configurate.loader.CommentHandler;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.Yaml;
import java.util.Set;
import com.earth2me.essentials.libs.configurate.CommentedConfigurationNode;
import com.earth2me.essentials.libs.configurate.loader.AbstractConfigurationLoader;

public final class YamlConfigurationLoader extends AbstractConfigurationLoader<CommentedConfigurationNode>
{
    private static final Set<Class<?>> NATIVE_TYPES;
    private final ThreadLocal<Yaml> yaml;
    
    public static Builder builder() {
        return new Builder();
    }
    
    private YamlConfigurationLoader(final Builder builder) {
        super(builder, new CommentHandler[] { CommentHandlers.HASH });
        final LoaderOptions loaderOpts = new LoaderOptions().setAcceptTabs(true).setProcessComments(false);
        loaderOpts.setCodePointLimit(Integer.MAX_VALUE);
        final DumperOptions opts = builder.options;
        opts.setDefaultFlowStyle(NodeStyle.asSnakeYaml(builder.optionState().value(Builder.NODE_STYLE)));
        opts.setIndent(builder.optionState().value(Builder.INDENT));
        this.yaml = ThreadLocal.withInitial(() -> {
            new Yaml(new Constructor(loaderOpts), new Representer(opts), opts, loaderOpts);
            return;
        });
    }
    
    @Override
    protected void loadInternal(final CommentedConfigurationNode node, final BufferedReader reader) {
        node.raw(this.yaml.get().load(reader));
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
        private static final OptionSchema.Mutable UNSAFE_SCHEMA;
        public static final OptionSchema SCHEMA;
        public static final Option<NodeStyle> NODE_STYLE;
        public static final Option<Integer> INDENT;
        private final DumperOptions options;
        
        Builder() {
            this.options = new DumperOptions();
            this.defaultOptions(o -> o.nativeTypes(YamlConfigurationLoader.NATIVE_TYPES));
        }
        
        @Override
        protected OptionSchema optionSchema() {
            return Builder.SCHEMA;
        }
        
        public Builder indent(final int indent) {
            this.optionStateBuilder().value(Builder.INDENT, indent);
            return this;
        }
        
        public int indent() {
            return this.optionState().value(Builder.INDENT);
        }
        
        public Builder nodeStyle(final NodeStyle style) {
            this.optionStateBuilder().value(Builder.NODE_STYLE, style);
            return this;
        }
        
        public NodeStyle nodeStyle() {
            return this.optionState().value(Builder.NODE_STYLE);
        }
        
        @Override
        public YamlConfigurationLoader build() {
            return new YamlConfigurationLoader(this, null);
        }
        
        static {
            UNSAFE_SCHEMA = OptionSchema.childSchema(AbstractConfigurationLoader.Builder.SCHEMA);
            SCHEMA = Builder.UNSAFE_SCHEMA.frozenView();
            NODE_STYLE = Builder.UNSAFE_SCHEMA.enumOption("yaml:node_style", NodeStyle.class, null);
            INDENT = Builder.UNSAFE_SCHEMA.intOption("yaml:indent", 4);
        }
    }
}
