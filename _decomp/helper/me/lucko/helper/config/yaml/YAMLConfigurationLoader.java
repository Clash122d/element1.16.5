// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.yaml;

import java.io.File;
import java.nio.file.Path;
import java.net.URL;
import java.io.BufferedWriter;
import java.util.concurrent.Callable;
import me.lucko.helper.config.loader.HeaderMode;
import java.util.function.UnaryOperator;
import me.lucko.helper.config.ConfigurationOptions;
import java.io.Writer;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import org.yaml.snakeyaml.DumperOptions;
import me.lucko.helper.config.loader.CommentHandlers;
import me.lucko.helper.config.loader.CommentHandler;
import org.yaml.snakeyaml.Yaml;
import me.lucko.helper.config.ConfigurationNode;
import me.lucko.helper.config.loader.AbstractConfigurationLoader;

public class YAMLConfigurationLoader extends AbstractConfigurationLoader<ConfigurationNode>
{
    private final ThreadLocal<Yaml> yaml;
    
    public static Builder builder() {
        return new Builder();
    }
    
    private YAMLConfigurationLoader(final Builder builder) {
        super(builder, new CommentHandler[] { CommentHandlers.HASH });
        final DumperOptions opts = builder.options;
        this.yaml = ThreadLocal.withInitial(() -> new Yaml(opts));
    }
    
    @Override
    protected void loadInternal(final ConfigurationNode node, final BufferedReader reader) throws IOException {
        node.setValue(this.yaml.get().load((Reader)reader));
    }
    
    @Override
    protected void saveInternal(final ConfigurationNode node, final Writer writer) throws IOException {
        this.yaml.get().dump(node.getValue(), writer);
    }
    
    @Override
    public ConfigurationNode createEmptyNode(final ConfigurationOptions options) {
        return ConfigurationNode.root(options);
    }
    
    public static class Builder extends AbstractConfigurationLoader.Builder<Builder>
    {
        private final DumperOptions options;
        
        protected Builder() {
            this.options = new DumperOptions();
            this.setIndent(4);
        }
        
        public Builder setIndent(final int indent) {
            this.options.setIndent(indent);
            return this;
        }
        
        public int getIndent() {
            return this.options.getIndent();
        }
        
        public Builder setFlowStyle(final DumperOptions.FlowStyle style) {
            this.options.setDefaultFlowStyle(style);
            return this;
        }
        
        public DumperOptions.FlowStyle getFlowSyle() {
            return this.options.getDefaultFlowStyle();
        }
        
        @Override
        public YAMLConfigurationLoader build() {
            return new YAMLConfigurationLoader(this, null);
        }
    }
}
