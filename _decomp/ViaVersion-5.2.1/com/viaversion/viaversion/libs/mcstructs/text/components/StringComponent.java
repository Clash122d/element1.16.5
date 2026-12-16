// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.components;

import java.util.List;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import java.util.Objects;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;

public class StringComponent extends ATextComponent
{
    private String text;
    
    public StringComponent() {
        this("");
    }
    
    public StringComponent(final String text) {
        this.text = text;
    }
    
    public String getText() {
        return this.text;
    }
    
    public StringComponent setText(final String text) {
        this.text = text;
        return this;
    }
    
    @Override
    public String asSingleString() {
        return this.text;
    }
    
    @Override
    public ATextComponent copy() {
        return this.putMetaCopy(this.shallowCopy());
    }
    
    @Override
    public ATextComponent shallowCopy() {
        return new StringComponent(this.text).setStyle(this.getStyle().copy());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StringComponent that = (StringComponent)o;
        return Objects.equals(this.getSiblings(), that.getSiblings()) && Objects.equals(this.getStyle(), that.getStyle()) && Objects.equals(this.text, that.text);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getSiblings(), this.getStyle(), this.text);
    }
    
    @Override
    public String toString() {
        return ToString.of(this).add("siblings", this.getSiblings(), siblings -> !siblings.isEmpty()).add("style", this.getStyle(), style -> !style.isEmpty()).add("text", this.text).toString();
    }
}
