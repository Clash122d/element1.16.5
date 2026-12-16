// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.resource;

import com.extendedclip.deluxemenus.libs.adventure.examination.Examinable;
import com.extendedclip.deluxemenus.libs.adventure.adventure.internal.Internals;
import com.extendedclip.deluxemenus.libs.adventure.examination.ExaminableProperty;
import java.util.stream.Stream;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;
import java.net.URI;
import java.util.UUID;

final class ResourcePackRequestImpl implements ResourcePackRequest
{
    private final UUID id;
    private final URI uri;
    private final String hash;
    private final boolean required;
    private final Component prompt;
    
    ResourcePackRequestImpl(@NotNull final UUID id, @NotNull final URI uri, @NotNull final String hash, final boolean required, @Nullable final Component prompt) {
        this.id = Objects.requireNonNull(id, "id");
        this.uri = Objects.requireNonNull(uri, "uri");
        this.hash = Objects.requireNonNull(hash, "hash");
        this.required = required;
        this.prompt = prompt;
    }
    
    @NotNull
    @Override
    public UUID id() {
        return this.id;
    }
    
    @NotNull
    @Override
    public URI uri() {
        return this.uri;
    }
    
    @NotNull
    @Override
    public String hash() {
        return this.hash;
    }
    
    @Override
    public boolean required() {
        return this.required;
    }
    
    @Nullable
    @Override
    public Component prompt() {
        return this.prompt;
    }
    
    @NotNull
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("id", this.id), ExaminableProperty.of("uri", this.uri), ExaminableProperty.of("hash", this.hash), ExaminableProperty.of("required", this.required), ExaminableProperty.of("prompt", this.prompt) });
    }
    
    @Override
    public String toString() {
        return Internals.toString(this);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourcePackRequestImpl)) {
            return false;
        }
        final ResourcePackRequestImpl that = (ResourcePackRequestImpl)other;
        return this.id.equals(that.id) && this.uri.equals(that.uri) && this.hash.equals(that.hash) && this.required == that.required && Objects.equals(this.prompt, that.prompt);
    }
    
    @Override
    public int hashCode() {
        int result = this.id.hashCode();
        result = 31 * result + this.uri.hashCode();
        result = 31 * result + this.hash.hashCode();
        result = 31 * result + (this.required ? 1 : 0);
        result = 31 * result + ((this.prompt != null) ? this.prompt.hashCode() : 0);
        return result;
    }
    
    static final class BuilderImpl implements Builder
    {
        private UUID id;
        private URI uri;
        private String hash;
        private boolean required;
        private Component prompt;
        
        @NotNull
        @Override
        public Builder id(@NotNull final UUID id) {
            this.id = Objects.requireNonNull(id, "id");
            return this;
        }
        
        @NotNull
        @Override
        public Builder uri(@NotNull final URI uri) {
            this.uri = Objects.requireNonNull(uri, "uri");
            return this;
        }
        
        @NotNull
        @Override
        public Builder hash(@NotNull final String hash) {
            this.hash = Objects.requireNonNull(hash, "hash");
            return this;
        }
        
        @NotNull
        @Override
        public Builder required(final boolean required) {
            this.required = required;
            return this;
        }
        
        @NotNull
        @Override
        public Builder prompt(@Nullable final Component prompt) {
            this.prompt = prompt;
            return this;
        }
        
        @NotNull
        @Override
        public ResourcePackRequest build() {
            return new ResourcePackRequestImpl(this.id, this.uri, this.hash, this.required, this.prompt);
        }
    }
}
