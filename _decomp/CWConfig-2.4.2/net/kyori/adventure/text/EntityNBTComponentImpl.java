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

final class EntityNBTComponentImpl extends NBTComponentImpl<EntityNBTComponent, EntityNBTComponent.Builder> implements EntityNBTComponent
{
    private final String selector;
    
    EntityNBTComponentImpl(final List<? extends ComponentLike> children, final Style style, final String nbtPath, final boolean interpret, final String selector) {
        super(children, style, nbtPath, interpret);
        this.selector = selector;
    }
    
    @Override
    public EntityNBTComponent nbtPath(final String nbtPath) {
        if (Objects.equals(this.nbtPath, nbtPath)) {
            return this;
        }
        return new EntityNBTComponentImpl(this.children, this.style, nbtPath, this.interpret, this.selector);
    }
    
    @Override
    public EntityNBTComponent interpret(final boolean interpret) {
        if (this.interpret == interpret) {
            return this;
        }
        return new EntityNBTComponentImpl(this.children, this.style, this.nbtPath, interpret, this.selector);
    }
    
    @Override
    public String selector() {
        return this.selector;
    }
    
    @Override
    public EntityNBTComponent selector(final String selector) {
        if (Objects.equals(this.selector, selector)) {
            return this;
        }
        return new EntityNBTComponentImpl(this.children, this.style, this.nbtPath, this.interpret, selector);
    }
    
    @Override
    public EntityNBTComponent children(final List<? extends ComponentLike> children) {
        return new EntityNBTComponentImpl(children, this.style, this.nbtPath, this.interpret, this.selector);
    }
    
    @Override
    public EntityNBTComponent style(final Style style) {
        return new EntityNBTComponentImpl(this.children, style, this.nbtPath, this.interpret, this.selector);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityNBTComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final EntityNBTComponentImpl that = (EntityNBTComponentImpl)other;
        return Objects.equals(this.selector, that.selector());
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.selector.hashCode();
        return result;
    }
    
    @Override
    protected Stream<? extends ExaminableProperty> examinablePropertiesWithoutChildren() {
        return Stream.concat((Stream<? extends ExaminableProperty>)Stream.of(ExaminableProperty.of("selector", this.selector)), super.examinablePropertiesWithoutChildren());
    }
    
    @Override
    public EntityNBTComponent.Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static final class BuilderImpl extends NBTComponentImpl.BuilderImpl<EntityNBTComponent, EntityNBTComponent.Builder> implements EntityNBTComponent.Builder
    {
        private String selector;
        
        BuilderImpl() {
        }
        
        BuilderImpl(final EntityNBTComponent component) {
            super(component);
            this.selector = component.selector();
        }
        
        @Override
        public EntityNBTComponent.Builder selector(final String selector) {
            this.selector = selector;
            return this;
        }
        
        @Override
        public EntityNBTComponent build() {
            if (this.nbtPath == null) {
                throw new IllegalStateException("nbt path must be set");
            }
            if (this.selector == null) {
                throw new IllegalStateException("selector must be set");
            }
            return new EntityNBTComponentImpl(this.children, this.buildStyle(), this.nbtPath, this.interpret, this.selector);
        }
    }
}
