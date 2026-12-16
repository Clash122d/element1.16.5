// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import net.kyori.adventure.util.Buildable;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import java.util.Objects;
import net.kyori.adventure.text.format.Style;
import java.util.List;
import net.kyori.adventure.key.Key;

final class StorageNBTComponentImpl extends NBTComponentImpl<StorageNBTComponent, StorageNBTComponent.Builder> implements StorageNBTComponent
{
    private final Key storage;
    
    StorageNBTComponentImpl(final List<? extends ComponentLike> children, final Style style, final String nbtPath, final boolean interpret, final Key storage) {
        super(children, style, nbtPath, interpret);
        this.storage = storage;
    }
    
    @Override
    public StorageNBTComponent nbtPath(final String nbtPath) {
        if (Objects.equals(this.nbtPath, nbtPath)) {
            return this;
        }
        return new StorageNBTComponentImpl(this.children, this.style, nbtPath, this.interpret, this.storage);
    }
    
    @Override
    public StorageNBTComponent interpret(final boolean interpret) {
        if (this.interpret == interpret) {
            return this;
        }
        return new StorageNBTComponentImpl(this.children, this.style, this.nbtPath, interpret, this.storage);
    }
    
    @Override
    public Key storage() {
        return this.storage;
    }
    
    @Override
    public StorageNBTComponent storage(final Key storage) {
        if (Objects.equals(this.storage, storage)) {
            return this;
        }
        return new StorageNBTComponentImpl(this.children, this.style, this.nbtPath, this.interpret, storage);
    }
    
    @Override
    public StorageNBTComponent children(final List<? extends ComponentLike> children) {
        return new StorageNBTComponentImpl(children, this.style, this.nbtPath, this.interpret, this.storage);
    }
    
    @Override
    public StorageNBTComponent style(final Style style) {
        return new StorageNBTComponentImpl(this.children, style, this.nbtPath, this.interpret, this.storage);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StorageNBTComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final StorageNBTComponentImpl that = (StorageNBTComponentImpl)other;
        return Objects.equals(this.storage, that.storage());
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.storage.hashCode();
        return result;
    }
    
    @Override
    protected Stream<? extends ExaminableProperty> examinablePropertiesWithoutChildren() {
        return Stream.concat((Stream<? extends ExaminableProperty>)Stream.of(ExaminableProperty.of("storage", this.storage)), super.examinablePropertiesWithoutChildren());
    }
    
    @Override
    public StorageNBTComponent.Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static class BuilderImpl extends NBTComponentImpl.BuilderImpl<StorageNBTComponent, StorageNBTComponent.Builder> implements StorageNBTComponent.Builder
    {
        private Key storage;
        
        BuilderImpl() {
        }
        
        BuilderImpl(final StorageNBTComponent component) {
            super(component);
            this.storage = component.storage();
        }
        
        @Override
        public StorageNBTComponent.Builder storage(final Key storage) {
            this.storage = storage;
            return this;
        }
        
        @Override
        public StorageNBTComponent build() {
            if (this.nbtPath == null) {
                throw new IllegalStateException("nbt path must be set");
            }
            if (this.storage == null) {
                throw new IllegalStateException("storage must be set");
            }
            return new StorageNBTComponentImpl(this.children, this.buildStyle(), this.nbtPath, this.interpret, this.storage);
        }
    }
}
