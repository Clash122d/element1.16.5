// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.gson;

import java.io.File;
import java.nio.file.Path;
import java.net.URL;
import java.io.BufferedWriter;
import java.util.concurrent.Callable;
import me.lucko.helper.config.loader.HeaderMode;
import java.util.function.UnaryOperator;
import java.util.Set;
import com.google.common.collect.ImmutableSet;
import java.util.List;
import java.util.Map;
import me.lucko.helper.config.ConfigurationOptions;
import me.lucko.helper.config.ConfigurationVisitor;
import com.google.gson.stream.JsonWriter;
import java.io.Writer;
import com.google.gson.JsonParseException;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import com.google.gson.stream.JsonReader;
import java.io.BufferedReader;
import com.google.common.base.Strings;
import me.lucko.helper.config.loader.CommentHandlers;
import me.lucko.helper.config.loader.CommentHandler;
import me.lucko.helper.config.ConfigurationNode;
import me.lucko.helper.config.loader.AbstractConfigurationLoader;

public class GsonConfigurationLoader extends AbstractConfigurationLoader<ConfigurationNode>
{
    private final boolean lenient;
    private final String indent;
    
    public static Builder builder() {
        return new Builder();
    }
    
    private GsonConfigurationLoader(final Builder builder) {
        super(builder, new CommentHandler[] { CommentHandlers.DOUBLE_SLASH, CommentHandlers.SLASH_BLOCK, CommentHandlers.HASH });
        this.lenient = builder.isLenient();
        this.indent = Strings.repeat(" ", builder.getIndent());
    }
    
    @Override
    protected void loadInternal(final ConfigurationNode node, final BufferedReader reader) throws IOException {
        reader.mark(1);
        if (reader.read() == -1) {
            return;
        }
        reader.reset();
        try (final JsonReader parser = new JsonReader((Reader)reader)) {
            parser.setLenient(this.lenient);
            this.parseValue(parser, node);
        }
    }
    
    private void parseValue(final JsonReader parser, final ConfigurationNode node) throws IOException {
        final JsonToken token = parser.peek();
        switch (token) {
            case BEGIN_OBJECT: {
                this.parseObject(parser, node);
                break;
            }
            case BEGIN_ARRAY: {
                this.parseArray(parser, node);
                break;
            }
            case NUMBER: {
                node.setValue(this.readNumber(parser));
                break;
            }
            case STRING: {
                node.setValue(parser.nextString());
                break;
            }
            case BOOLEAN: {
                node.setValue(parser.nextBoolean());
                break;
            }
            case NULL: {
                parser.nextNull();
                node.setValue(null);
                break;
            }
            case NAME: {
                break;
            }
            default: {
                throw new IOException("Unsupported token type: " + token);
            }
        }
    }
    
    private Number readNumber(final JsonReader reader) throws IOException {
        final String number = reader.nextString();
        if (number.contains(".")) {
            return Double.parseDouble(number);
        }
        final long nextLong = Long.parseLong(number);
        final int nextInt = (int)nextLong;
        if (nextInt == nextLong) {
            return nextInt;
        }
        return nextLong;
    }
    
    private void parseArray(final JsonReader parser, final ConfigurationNode node) throws IOException {
        parser.beginArray();
        final boolean written = false;
        JsonToken token;
        while ((token = parser.peek()) != null) {
            switch (token) {
                case END_ARRAY: {
                    parser.endArray();
                    return;
                }
                default: {
                    this.parseValue(parser, node.appendListNode());
                    continue;
                }
            }
        }
        throw new JsonParseException("Reached end of stream with unclosed array at!");
    }
    
    private void parseObject(final JsonReader parser, final ConfigurationNode node) throws IOException {
        parser.beginObject();
        final boolean written = false;
        JsonToken token;
        while ((token = parser.peek()) != null) {
            switch (token) {
                case END_OBJECT:
                case END_DOCUMENT: {
                    parser.endObject();
                    return;
                }
                case NAME: {
                    this.parseValue(parser, node.getNode(parser.nextName()));
                    continue;
                }
                default: {
                    throw new JsonParseException("Received improper object value " + token);
                }
            }
        }
        throw new JsonParseException("Reached end of stream with unclosed object!");
    }
    
    public void saveInternal(final ConfigurationNode node, final Writer writer) throws IOException {
        if (!this.lenient && !node.isMap()) {
            throw new IOException("Non-lenient json generators must have children of map type");
        }
        try (final JsonWriter generator = new JsonWriter(writer)) {
            generator.setIndent(this.indent);
            generator.setLenient(this.lenient);
            node.visit((ConfigurationVisitor<JsonWriter, Object, Exception>)GsonVisitor.INSTANCE.get(), generator);
            writer.write(GsonConfigurationLoader.SYSTEM_LINE_SEPARATOR);
        }
    }
    
    @Override
    public ConfigurationNode createEmptyNode(ConfigurationOptions options) {
        options = options.withNativeTypes((Set<Class<?>>)ImmutableSet.of((Object)Map.class, (Object)List.class, (Object)Double.class, (Object)Float.class, (Object)Long.class, (Object)Integer.class, (Object[])new Class[] { Boolean.class, String.class }));
        return ConfigurationNode.root(options);
    }
    
    public static class Builder extends AbstractConfigurationLoader.Builder<Builder>
    {
        private boolean lenient;
        private int indent;
        
        protected Builder() {
            this.lenient = true;
            this.indent = 2;
        }
        
        public Builder setIndent(final int indent) {
            this.indent = indent;
            return this;
        }
        
        public int getIndent() {
            return this.indent;
        }
        
        public Builder setLenient(final boolean lenient) {
            this.lenient = lenient;
            return this;
        }
        
        public boolean isLenient() {
            return this.lenient;
        }
        
        @Override
        public GsonConfigurationLoader build() {
            return new GsonConfigurationLoader(this, null);
        }
    }
}
