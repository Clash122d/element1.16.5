// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.Map;
import java.util.Objects;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import java.util.List;

final class EntityNbtComponentImpl extends NbtComponentImpl<EntityNbtComponent, Builder> implements EntityNbtComponent
{
    private final String selector;
    
    EntityNbtComponentImpl(final List<Component> children, final Style style, final String nbtPath, final boolean interpret, final String selector) {
        super(children, style, nbtPath, interpret);
        this.selector = selector;
    }
    
    @Override
    public EntityNbtComponent nbtPath(final String nbtPath) {
        if (Objects.equals(this.nbtPath, nbtPath)) {
            return this;
        }
        return new EntityNbtComponentImpl(this.children, this.style, nbtPath, this.interpret, this.selector);
    }
    
    @Override
    public EntityNbtComponent interpret(final boolean interpret) {
        if (this.interpret == interpret) {
            return this;
        }
        return new EntityNbtComponentImpl(this.children, this.style, this.nbtPath, interpret, this.selector);
    }
    
    @Override
    public String selector() {
        return this.selector;
    }
    
    @Override
    public EntityNbtComponent selector(final String selector) {
        if (Objects.equals(this.selector, selector)) {
            return this;
        }
        return new EntityNbtComponentImpl(this.children, this.style, this.nbtPath, this.interpret, selector);
    }
    
    @Override
    public EntityNbtComponent children(final List<Component> children) {
        return new EntityNbtComponentImpl(children, this.style, this.nbtPath, this.interpret, this.selector);
    }
    
    @Override
    public EntityNbtComponent style(final Style style) {
        if (Objects.equals(this.style, style)) {
            return this;
        }
        return new EntityNbtComponentImpl(this.children, style, this.nbtPath, this.interpret, this.selector);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityNbtComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final EntityNbtComponentImpl that = (EntityNbtComponentImpl)other;
        return Objects.equals(this.selector, that.selector());
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.selector.hashCode();
        return result;
    }
    
    @Override
    protected void populateToString(final Map<String, Object> builder) {
        super.populateToString(builder);
        builder.put("selector", this.selector);
    }
    
    @Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static final class BuilderImpl extends NbtComponentImpl.BuilderImpl<EntityNbtComponent, Builder> implements Builder
    {
        private String selector;
        
        BuilderImpl() {
        }
        
        BuilderImpl(final EntityNbtComponent component) {
            super(component);
            this.selector = component.selector();
        }
        
        @Override
        public Builder selector(final String selector) {
            this.selector = selector;
            return this;
        }
        
        @Override
        public EntityNbtComponent build() {
            if (this.nbtPath == null) {
                throw new IllegalStateException("nbt path must be set");
            }
            if (this.selector == null) {
                throw new IllegalStateException("selector must be set");
            }
            return new EntityNbtComponentImpl(this.children, this.buildStyle(), this.nbtPath, this.interpret, this.selector);
        }
    }
}
