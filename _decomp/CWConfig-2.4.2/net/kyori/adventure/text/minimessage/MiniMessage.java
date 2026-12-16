// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage;

import java.util.function.Consumer;
import net.kyori.adventure.text.ComponentLike;
import java.util.function.Function;
import java.util.List;
import java.util.Map;
import net.kyori.adventure.text.minimessage.transformation.Transformation;
import net.kyori.adventure.text.minimessage.transformation.TransformationType;
import net.kyori.adventure.text.minimessage.transformation.TransformationRegistry;
import net.kyori.adventure.text.minimessage.markdown.MarkdownFlavor;
import net.kyori.adventure.util.Buildable;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.ComponentSerializer;

public interface MiniMessage extends ComponentSerializer<Component, Component, String>, Buildable<MiniMessage, Builder>
{
    default MiniMessage get() {
        return MiniMessageImpl.INSTANCE;
    }
    
    default MiniMessage markdown() {
        return MiniMessageImpl.MARKDOWN;
    }
    
    default MiniMessage withMarkdownFlavor(final MarkdownFlavor markdownFlavor) {
        return new MiniMessageImpl(true, markdownFlavor, new TransformationRegistry(), MiniMessageImpl.DEFAULT_PLACEHOLDER_RESOLVER, false, MiniMessageImpl.DEFAULT_ERROR_CONSUMER);
    }
    
    @SafeVarargs
    default MiniMessage withTransformations(final TransformationType<? extends Transformation>... types) {
        return new MiniMessageImpl(false, MarkdownFlavor.defaultFlavor(), new TransformationRegistry(types), MiniMessageImpl.DEFAULT_PLACEHOLDER_RESOLVER, false, MiniMessageImpl.DEFAULT_ERROR_CONSUMER);
    }
    
    @SafeVarargs
    default MiniMessage markdownWithTransformations(final TransformationType<? extends Transformation>... types) {
        return new MiniMessageImpl(true, MarkdownFlavor.defaultFlavor(), new TransformationRegistry(types), MiniMessageImpl.DEFAULT_PLACEHOLDER_RESOLVER, false, MiniMessageImpl.DEFAULT_ERROR_CONSUMER);
    }
    
    @SafeVarargs
    default MiniMessage markdownWithTransformations(final MarkdownFlavor markdownFlavor, final TransformationType<? extends Transformation>... types) {
        return new MiniMessageImpl(true, markdownFlavor, new TransformationRegistry(types), MiniMessageImpl.DEFAULT_PLACEHOLDER_RESOLVER, false, MiniMessageImpl.DEFAULT_ERROR_CONSUMER);
    }
    
    String escapeTokens(final String input);
    
    String stripTokens(final String input);
    
    default Component parse(final String input) {
        return ((ComponentSerializer<I, Component, String>)this).deserialize(input);
    }
    
    Component parse(final String input, final String... placeholders);
    
    Component parse(final String input, final Map<String, String> placeholders);
    
    Component parse(final String input, final Object... placeholders);
    
    Component parse(final String input, final Template... placeholders);
    
    Component parse(final String input, final List<Template> placeholders);
    
    default Builder builder() {
        return new MiniMessageImpl.BuilderImpl();
    }
    
    public interface Builder extends Buildable.Builder<MiniMessage>
    {
        Builder markdown();
        
        Builder removeDefaultTransformations();
        
        Builder transformation(final TransformationType<? extends Transformation> type);
        
        Builder transformations(final TransformationType<? extends Transformation>... types);
        
        Builder markdownFlavor(final MarkdownFlavor markdownFlavor);
        
        Builder placeholderResolver(final Function<String, ComponentLike> placeholderResolver);
        
        Builder strict(final boolean strict);
        
        Builder parsingErrorMessageConsumer(final Consumer<List<String>> consumer);
        
        MiniMessage build();
    }
}
