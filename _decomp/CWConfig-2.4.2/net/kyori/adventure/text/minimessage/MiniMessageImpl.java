// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage;

import net.kyori.adventure.text.minimessage.transformation.Transformation;
import net.kyori.adventure.text.minimessage.transformation.TransformationType;
import java.io.PrintStream;
import java.util.Objects;
import net.kyori.adventure.util.Buildable;
import java.util.ArrayList;
import java.util.Map;
import net.kyori.adventure.text.minimessage.markdown.MiniMarkdownParser;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.transformation.TransformationRegistry;
import net.kyori.adventure.text.minimessage.markdown.MarkdownFlavor;
import java.util.List;
import java.util.function.Consumer;
import net.kyori.adventure.text.ComponentLike;
import java.util.function.Function;

public class MiniMessageImpl implements MiniMessage
{
    static final Function<String, ComponentLike> DEFAULT_PLACEHOLDER_RESOLVER;
    static final Consumer<List<String>> DEFAULT_ERROR_CONSUMER;
    static final MiniMessage INSTANCE;
    static final MiniMessage MARKDOWN;
    private final boolean markdown;
    private final MarkdownFlavor markdownFlavor;
    private final MiniMessageParser parser;
    private final boolean strict;
    private final Consumer<List<String>> parsingErrorMessageConsumer;
    
    MiniMessageImpl(final boolean markdown, final MarkdownFlavor markdownFlavor, final TransformationRegistry registry, final Function<String, ComponentLike> placeholderResolver, final boolean strict, final Consumer<List<String>> parsingErrorMessageConsumer) {
        this.markdown = markdown;
        this.markdownFlavor = markdownFlavor;
        this.parser = new MiniMessageParser(registry, placeholderResolver);
        this.strict = strict;
        this.parsingErrorMessageConsumer = parsingErrorMessageConsumer;
    }
    
    @Override
    public Component deserialize(String input) {
        if (this.markdown) {
            input = MiniMarkdownParser.parse(input, this.markdownFlavor);
        }
        return this.parser.parseFormat(input, Context.of(this.strict, input, this));
    }
    
    @Override
    public String serialize(final Component component) {
        return MiniMessageSerializer.serialize(component);
    }
    
    @Override
    public Component parse(String input, final String... placeholders) {
        if (this.markdown) {
            input = MiniMarkdownParser.parse(input, this.markdownFlavor);
        }
        return this.parser.parseFormat(input, Context.of(this.strict, input, this), placeholders);
    }
    
    @Override
    public Component parse(String input, final Map<String, String> placeholders) {
        if (this.markdown) {
            input = MiniMarkdownParser.parse(input, this.markdownFlavor);
        }
        return this.parser.parseFormat(input, placeholders, Context.of(this.strict, input, this));
    }
    
    @Override
    public Component parse(final String input, final Object... placeholders) {
        final List<Template> templates = new ArrayList<Template>();
        String key = null;
        for (int i = 0; i < placeholders.length; ++i) {
            final Object object = placeholders[i];
            if (object instanceof Template) {
                templates.add((Template)object);
            }
            else if (key == null) {
                if (!(object instanceof String)) {
                    throw new IllegalArgumentException("Argument " + i + " in placeholders is key, must be String, was " + object.getClass().getName());
                }
                key = (String)object;
            }
            else if (object instanceof ComponentLike) {
                templates.add(Template.of(key, ((ComponentLike)object).asComponent()));
                key = null;
            }
            else {
                if (!(object instanceof String)) {
                    throw new IllegalArgumentException("Argument " + i + " in placeholders is a value, must be Component or String, was " + object.getClass().getName());
                }
                templates.add(Template.of(key, (String)object));
                key = null;
            }
        }
        if (key != null) {
            throw new IllegalArgumentException("Found a key in placeholders that wasn't followed by a value: " + key);
        }
        return this.parse(input, templates);
    }
    
    @Override
    public Component parse(String input, final Template... placeholders) {
        if (this.markdown) {
            input = MiniMarkdownParser.parse(input, this.markdownFlavor);
        }
        return this.parser.parseFormat(input, Context.of(this.strict, input, this, placeholders), placeholders);
    }
    
    @Override
    public Component parse(String input, final List<Template> placeholders) {
        if (this.markdown) {
            input = MiniMarkdownParser.parse(input, this.markdownFlavor);
        }
        return this.parser.parseFormat(input, placeholders, Context.of(this.strict, input, this));
    }
    
    @Override
    public String escapeTokens(final String input) {
        return this.parser.escapeTokens(input);
    }
    
    @Override
    public String stripTokens(String input) {
        if (this.markdown) {
            input = MiniMarkdownParser.stripMarkdown(input, this.markdownFlavor);
        }
        return this.parser.stripTokens(input);
    }
    
    public Consumer<List<String>> parsingErrorMessageConsumer() {
        return this.parsingErrorMessageConsumer;
    }
    
    @Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static {
        DEFAULT_PLACEHOLDER_RESOLVER = (s -> null);
        DEFAULT_ERROR_CONSUMER = (message -> {
            final PrintStream out = System.out;
            Objects.requireNonNull(out);
            message.forEach(out::println);
            return;
        });
        INSTANCE = new MiniMessageImpl(false, MarkdownFlavor.defaultFlavor(), new TransformationRegistry(), MiniMessageImpl.DEFAULT_PLACEHOLDER_RESOLVER, false, MiniMessageImpl.DEFAULT_ERROR_CONSUMER);
        MARKDOWN = new MiniMessageImpl(true, MarkdownFlavor.defaultFlavor(), new TransformationRegistry(), MiniMessageImpl.DEFAULT_PLACEHOLDER_RESOLVER, false, MiniMessageImpl.DEFAULT_ERROR_CONSUMER);
    }
    
    static final class BuilderImpl implements Builder
    {
        private boolean markdown;
        private MarkdownFlavor markdownFlavor;
        private final TransformationRegistry registry;
        private Function<String, ComponentLike> placeholderResolver;
        private boolean strict;
        private Consumer<List<String>> parsingErrorMessageConsumer;
        
        BuilderImpl() {
            this.markdown = false;
            this.markdownFlavor = MarkdownFlavor.defaultFlavor();
            this.registry = new TransformationRegistry();
            this.placeholderResolver = MiniMessageImpl.DEFAULT_PLACEHOLDER_RESOLVER;
            this.strict = false;
            this.parsingErrorMessageConsumer = MiniMessageImpl.DEFAULT_ERROR_CONSUMER;
        }
        
        BuilderImpl(final MiniMessageImpl serializer) {
            this.markdown = false;
            this.markdownFlavor = MarkdownFlavor.defaultFlavor();
            this.registry = new TransformationRegistry();
            this.placeholderResolver = MiniMessageImpl.DEFAULT_PLACEHOLDER_RESOLVER;
            this.strict = false;
            this.parsingErrorMessageConsumer = MiniMessageImpl.DEFAULT_ERROR_CONSUMER;
            this.markdown = serializer.markdown;
        }
        
        @Override
        public Builder markdown() {
            this.markdown = true;
            return this;
        }
        
        @Override
        public Builder removeDefaultTransformations() {
            this.registry.clear();
            return this;
        }
        
        @Override
        public Builder transformation(final TransformationType<? extends Transformation> type) {
            this.registry.register(type);
            return this;
        }
        
        @SafeVarargs
        @Override
        public final Builder transformations(final TransformationType<? extends Transformation>... types) {
            for (final TransformationType<? extends Transformation> type : types) {
                this.registry.register(type);
            }
            return this;
        }
        
        @Override
        public Builder markdownFlavor(final MarkdownFlavor markdownFlavor) {
            this.markdownFlavor = markdownFlavor;
            return this;
        }
        
        @Override
        public Builder placeholderResolver(final Function<String, ComponentLike> placeholderResolver) {
            this.placeholderResolver = placeholderResolver;
            return this;
        }
        
        @Override
        public Builder strict(final boolean strict) {
            this.strict = strict;
            return this;
        }
        
        @Override
        public Builder parsingErrorMessageConsumer(final Consumer<List<String>> consumer) {
            this.parsingErrorMessageConsumer = consumer;
            return this;
        }
        
        @Override
        public MiniMessage build() {
            if (this.markdown) {
                return new MiniMessageImpl(true, this.markdownFlavor, this.registry, this.placeholderResolver, this.strict, this.parsingErrorMessageConsumer);
            }
            return new MiniMessageImpl(false, MarkdownFlavor.defaultFlavor(), this.registry, this.placeholderResolver, this.strict, this.parsingErrorMessageConsumer);
        }
    }
}
