// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.minimessage;

import net.skinsrestorer.shadow.jbannotations.ApiStatus;
import net.skinsrestorer.shadow.kyori.adventure.util.PlatformAPI;
import java.util.function.UnaryOperator;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.function.Consumer;
import net.skinsrestorer.shadow.kyori.adventure.builder.AbstractBuilder;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tree.Node;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.kyori.adventure.text.Component;
import net.skinsrestorer.shadow.kyori.adventure.text.serializer.ComponentSerializer;

public interface MiniMessage extends ComponentSerializer<Component, Component, String>
{
    @NotNull
    default MiniMessage miniMessage() {
        return MiniMessageImpl.Instances.INSTANCE;
    }
    
    @NotNull
    String escapeTags(@NotNull final String input);
    
    @NotNull
    String escapeTags(@NotNull final String input, @NotNull final TagResolver tagResolver);
    
    @NotNull
    default String escapeTags(@NotNull final String input, @NotNull final TagResolver... tagResolvers) {
        return this.escapeTags(input, TagResolver.resolver(tagResolvers));
    }
    
    @NotNull
    String stripTags(@NotNull final String input);
    
    @NotNull
    String stripTags(@NotNull final String input, @NotNull final TagResolver tagResolver);
    
    @NotNull
    default String stripTags(@NotNull final String input, @NotNull final TagResolver... tagResolvers) {
        return this.stripTags(input, TagResolver.resolver(tagResolvers));
    }
    
    @NotNull
    Component deserialize(@NotNull final String input, @NotNull final TagResolver tagResolver);
    
    @NotNull
    default Component deserialize(@NotNull final String input, @NotNull final TagResolver... tagResolvers) {
        return this.deserialize(input, TagResolver.resolver(tagResolvers));
    }
    
    Node.Root deserializeToTree(@NotNull final String input);
    
    Node.Root deserializeToTree(@NotNull final String input, @NotNull final TagResolver tagResolver);
    
    default Node.Root deserializeToTree(@NotNull final String input, @NotNull final TagResolver... tagResolvers) {
        return this.deserializeToTree(input, TagResolver.resolver(tagResolvers));
    }
    
    boolean strict();
    
    @NotNull
    TagResolver tags();
    
    default Builder builder() {
        return new MiniMessageImpl.BuilderImpl();
    }
    
    public interface Builder extends AbstractBuilder<MiniMessage>
    {
        @NotNull
        Builder tags(@NotNull final TagResolver tags);
        
        @NotNull
        Builder editTags(@NotNull final Consumer<TagResolver.Builder> adder);
        
        @NotNull
        Builder strict(final boolean strict);
        
        @NotNull
        Builder debug(@Nullable final Consumer<String> debugOutput);
        
        @NotNull
        Builder postProcessor(@NotNull final UnaryOperator<Component> postProcessor);
        
        @NotNull
        Builder preProcessor(@NotNull final UnaryOperator<String> preProcessor);
        
        @NotNull
        MiniMessage build();
    }
    
    @PlatformAPI
    @ApiStatus.Internal
    public interface Provider
    {
        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        MiniMessage miniMessage();
        
        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        Consumer<Builder> builder();
    }
}
