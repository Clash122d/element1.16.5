// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.Map;
import java.util.Objects;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import java.util.List;
import com.sk89q.worldedit.util.kyori.Key;

final class StorageNbtComponentImpl extends NbtComponentImpl<StorageNbtComponent, Builder> implements StorageNbtComponent
{
    private final Key storage;
    
    protected StorageNbtComponentImpl(final List<Component> children, final Style style, final String nbtPath, final boolean interpret, final Key storage) {
        super(children, style, nbtPath, interpret);
        this.storage = storage;
    }
    
    @Override
    public StorageNbtComponent nbtPath(final String nbtPath) {
        if (Objects.equals(this.nbtPath, nbtPath)) {
            return this;
        }
        return new StorageNbtComponentImpl(this.children, this.style, nbtPath, this.interpret, this.storage);
    }
    
    @Override
    public StorageNbtComponent interpret(final boolean interpret) {
        if (this.interpret == interpret) {
            return this;
        }
        return new StorageNbtComponentImpl(this.children, this.style, this.nbtPath, interpret, this.storage);
    }
    
    @Override
    public Key storage() {
        return this.storage;
    }
    
    @Override
    public StorageNbtComponent storage(final Key storage) {
        if (Objects.equals(this.storage, storage)) {
            return this;
        }
        return new StorageNbtComponentImpl(this.children, this.style, this.nbtPath, this.interpret, storage);
    }
    
    @Override
    public StorageNbtComponent children(final List<Component> children) {
        return new StorageNbtComponentImpl(children, this.style, this.nbtPath, this.interpret, this.storage);
    }
    
    @Override
    public StorageNbtComponent style(final Style style) {
        if (Objects.equals(this.style, style)) {
            return this;
        }
        return new StorageNbtComponentImpl(this.children, style, this.nbtPath, this.interpret, this.storage);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StorageNbtComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final StorageNbtComponentImpl that = (StorageNbtComponentImpl)other;
        return Objects.equals(this.storage, that.storage());
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.storage.hashCode();
        return result;
    }
    
    @Override
    protected void populateToString(final Map<String, Object> builder) {
        super.populateToString(builder);
        builder.put("storage", this.storage);
    }
    
    @Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static class BuilderImpl extends NbtComponentImpl.BuilderImpl<StorageNbtComponent, Builder> implements Builder
    {
        private Key storage;
        
        BuilderImpl() {
        }
        
        BuilderImpl(final StorageNbtComponent component) {
            super(component);
            this.storage = component.storage();
        }
        
        @Override
        public Builder storage(final Key storage) {
            this.storage = storage;
            return this;
        }
        
        @Override
        public StorageNbtComponent build() {
            if (this.nbtPath == null) {
                throw new IllegalStateException("nbt path must be set");
            }
            if (this.storage == null) {
                throw new IllegalStateException("storage must be set");
            }
            return new StorageNbtComponentImpl(this.children, this.buildStyle(), this.nbtPath, this.interpret, this.storage);
        }
    }
}
