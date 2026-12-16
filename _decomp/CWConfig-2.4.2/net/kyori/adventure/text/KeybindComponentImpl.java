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

final class KeybindComponentImpl extends AbstractComponent implements KeybindComponent
{
    private final String keybind;
    
    KeybindComponentImpl(final List<? extends ComponentLike> children, final Style style, final String keybind) {
        super(children, style);
        this.keybind = Objects.requireNonNull(keybind, "keybind");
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
    public KeybindComponent children(final List<? extends ComponentLike> children) {
        return new KeybindComponentImpl(children, this.style, this.keybind);
    }
    
    @Override
    public KeybindComponent style(final Style style) {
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
    protected Stream<? extends ExaminableProperty> examinablePropertiesWithoutChildren() {
        return Stream.concat((Stream<? extends ExaminableProperty>)Stream.of(ExaminableProperty.of("keybind", this.keybind)), super.examinablePropertiesWithoutChildren());
    }
    
    @Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static final class BuilderImpl extends AbstractComponentBuilder<KeybindComponent, KeybindComponent.Builder> implements KeybindComponent.Builder
    {
        private String keybind;
        
        BuilderImpl() {
        }
        
        BuilderImpl(final KeybindComponent component) {
            super(component);
            this.keybind = component.keybind();
        }
        
        @Override
        public KeybindComponent.Builder keybind(final String keybind) {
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
