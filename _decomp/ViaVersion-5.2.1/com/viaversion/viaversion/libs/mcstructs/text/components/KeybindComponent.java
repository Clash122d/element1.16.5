// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.components;

import java.util.List;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import java.util.function.Function;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;

public class KeybindComponent extends ATextComponent
{
    private static final Function<String, String> DEFAULT_TRANSLATOR;
    private String keybind;
    private Function<String, String> translator;
    
    public KeybindComponent(final String keybind) {
        this.translator = KeybindComponent.DEFAULT_TRANSLATOR;
        this.keybind = keybind;
    }
    
    public KeybindComponent(final String keybind, @Nonnull final Function<String, String> translator) {
        this.translator = KeybindComponent.DEFAULT_TRANSLATOR;
        this.keybind = keybind;
        this.translator = translator;
    }
    
    public String getKeybind() {
        return this.keybind;
    }
    
    public KeybindComponent setKeybind(final String keybind) {
        this.keybind = keybind;
        return this;
    }
    
    public KeybindComponent setTranslator(@Nullable final Function<String, String> translator) {
        if (translator == null) {
            this.translator = KeybindComponent.DEFAULT_TRANSLATOR;
        }
        else {
            this.translator = translator;
        }
        return this;
    }
    
    @Override
    public String asSingleString() {
        return this.translator.apply(this.keybind);
    }
    
    @Override
    public ATextComponent copy() {
        return this.putMetaCopy(this.shallowCopy());
    }
    
    @Override
    public ATextComponent shallowCopy() {
        final KeybindComponent copy = new KeybindComponent(this.keybind);
        copy.translator = this.translator;
        return copy.setStyle(this.getStyle().copy());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final KeybindComponent that = (KeybindComponent)o;
        return Objects.equals(this.getSiblings(), that.getSiblings()) && Objects.equals(this.getStyle(), that.getStyle()) && Objects.equals(this.keybind, that.keybind) && Objects.equals(this.translator, that.translator);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getSiblings(), this.getStyle(), this.keybind, this.translator);
    }
    
    @Override
    public String toString() {
        return ToString.of(this).add("siblings", this.getSiblings(), siblings -> !siblings.isEmpty()).add("style", this.getStyle(), style -> !style.isEmpty()).add("keybind", this.keybind).add("translator", this.translator, translator -> translator != KeybindComponent.DEFAULT_TRANSLATOR).toString();
    }
    
    static {
        DEFAULT_TRANSLATOR = (s -> s);
    }
}
