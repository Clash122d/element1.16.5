// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.Map;
import java.util.Objects;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import java.util.List;

abstract class NbtComponentImpl<C extends NbtComponent<C, B>, B extends NbtComponentBuilder<C, B>> extends AbstractComponent implements NbtComponent<C, B>
{
    final String nbtPath;
    final boolean interpret;
    
    NbtComponentImpl(final List<Component> children, final Style style, final String nbtPath, final boolean interpret) {
        super(children, style);
        this.nbtPath = nbtPath;
        this.interpret = interpret;
    }
    
    @Override
    public String nbtPath() {
        return this.nbtPath;
    }
    
    @Override
    public boolean interpret() {
        return this.interpret;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NbtComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final NbtComponent<?, ?> that = (NbtComponent<?, ?>)other;
        return Objects.equals(this.nbtPath, that.nbtPath()) && this.interpret == that.interpret();
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.nbtPath.hashCode();
        result = 31 * result + Boolean.hashCode(this.interpret);
        return result;
    }
    
    @Override
    protected void populateToString(final Map<String, Object> builder) {
        builder.put("nbtPath", this.nbtPath);
        builder.put("interpret", this.interpret);
    }
    
    abstract static class BuilderImpl<C extends NbtComponent<C, B>, B extends NbtComponentBuilder<C, B>> extends AbstractComponentBuilder<C, B> implements NbtComponentBuilder<C, B>
    {
        String nbtPath;
        boolean interpret;
        
        BuilderImpl() {
        }
        
        BuilderImpl(final C component) {
            super(component);
            this.nbtPath = component.nbtPath();
            this.interpret = component.interpret();
        }
        
        @Override
        public B nbtPath(final String nbtPath) {
            this.nbtPath = nbtPath;
            return (B)this;
        }
        
        @Override
        public B interpret(final boolean interpret) {
            this.interpret = interpret;
            return (B)this;
        }
    }
}
