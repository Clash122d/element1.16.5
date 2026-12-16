// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.Map;
import java.util.Objects;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import java.util.List;

final class KeybindComponentImpl extends AbstractComponent implements KeybindComponent
{
    private final String keybind;
    
    KeybindComponentImpl(final List<Component> children, final Style style, final String keybind) {
        super(children, style);
        this.keybind = keybind;
    }
    
    @Override
    public String keybind() {
        return this.keybind;
    }
    
    @Override
    public KeybindComponent keybind(final String keybind) {
        if (Objects.equals(this.keybind, keybind)) {
            return this;
        }
        return new KeybindComponentImpl(this.children, this.style, Objects.requireNonNull(keybind, "keybind"));
    }
    
    @Override
    public KeybindComponent children(final List<Component> children) {
        return new KeybindComponentImpl(children, this.style, this.keybind);
    }
    
    @Override
    public KeybindComponent style(final Style style) {
        if (Objects.equals(this.style, style)) {
            return this;
        }
        return new KeybindComponentImpl(this.children, style, this.keybind);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeybindComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final KeybindComponent that = (KeybindComponent)other;
        return Objects.equals(this.keybind, that.keybind());
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.keybind.hashCode();
        return result;
    }
    
    @Override
    protected void populateToString(final Map<String, Object> builder) {
        builder.put("keybind", this.keybind);
    }
    
    @Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static final class BuilderImpl extends AbstractComponentBuilder<KeybindComponent, Builder> implements Builder
    {
        private String keybind;
        
        BuilderImpl() {
        }
        
        BuilderImpl(final KeybindComponent component) {
            super(component);
            this.keybind = component.keybind();
        }
        
        @Override
        public Builder keybind(final String keybind) {
            this.keybind = keybind;
            return this;
        }
        
        @Override
        public KeybindComponent build() {
            if (this.keybind == null) {
                throw new IllegalStateException("keybind must be set");
            }
            return new KeybindComponentImpl(this.children, this.buildStyle(), this.keybind);
        }
    }
}
