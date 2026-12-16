// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.resource;

import org.jetbrains.annotations.Contract;
import com.extendedclip.deluxemenus.libs.adventure.adventure.builder.AbstractBuilder;
import org.jetbrains.annotations.Nullable;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;
import java.net.URI;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;
import com.extendedclip.deluxemenus.libs.adventure.examination.Examinable;

public interface ResourcePackRequest extends Examinable, ResourcePackRequestLike
{
    @NotNull
    default ResourcePackRequest resourcePackRequest(@NotNull final UUID id, @NotNull final URI uri, @NotNull final String hash, final boolean required) {
        return resourcePackRequest(id, uri, hash, required, null);
    }
    
    @NotNull
    default ResourcePackRequest resourcePackRequest(@NotNull final UUID id, @NotNull final URI uri, @NotNull final String hash, final boolean required, @Nullable final Component prompt) {
        return new ResourcePackRequestImpl(id, uri, hash, required, prompt);
    }
    
    @NotNull
    default Builder resourcePackRequest() {
        return new ResourcePackRequestImpl.BuilderImpl();
    }
    
    @NotNull
    UUID id();
    
    @NotNull
    URI uri();
    
    @NotNull
    String hash();
    
    boolean required();
    
    @Nullable
    Component prompt();
    
    @NotNull
    default ResourcePackRequest asResourcePackRequest() {
        return this;
    }
    
    public interface Builder extends AbstractBuilder<ResourcePackRequest>, ResourcePackRequestLike
    {
        @Contract("_ -> this")
        @NotNull
        Builder id(@NotNull final UUID id);
        
        @Contract("_ -> this")
        @NotNull
        Builder uri(@NotNull final URI uri);
        
        @Contract("_ -> this")
        @NotNull
        Builder hash(@NotNull final String hash);
        
        @Contract("_ -> this")
        @NotNull
        Builder required(final boolean required);
        
        @Contract("_ -> this")
        @NotNull
        Builder prompt(@Nullable final Component prompt);
        
        @NotNull
        ResourcePackRequest build();
        
        @NotNull
        default ResourcePackRequest asResourcePackRequest() {
            return this.build();
        }
    }
}
