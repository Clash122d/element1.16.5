// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.components;

import java.util.List;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import java.util.Objects;
import javax.annotation.Nullable;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;

public class SelectorComponent extends ATextComponent
{
    private String selector;
    @Nullable
    private ATextComponent separator;
    
    public SelectorComponent(final String selector) {
        this(selector, null);
    }
    
    public SelectorComponent(final String selector, @Nullable final ATextComponent separator) {
        this.selector = selector;
        this.separator = separator;
    }
    
    public String getSelector() {
        return this.selector;
    }
    
    public SelectorComponent setSelector(final String selector) {
        this.selector = selector;
        return this;
    }
    
    @Nullable
    public ATextComponent getSeparator() {
        return this.separator;
    }
    
    public SelectorComponent setSeparator(@Nullable final ATextComponent separator) {
        this.separator = separator;
        return this;
    }
    
    @Override
    public String asSingleString() {
        return this.selector;
    }
    
    @Override
    public ATextComponent copy() {
        return this.putMetaCopy(this.shallowCopy());
    }
    
    @Override
    public ATextComponent shallowCopy() {
        if (this.separator == null) {
            return new SelectorComponent(this.selector, null).setStyle(this.getStyle().copy());
        }
        return new SelectorComponent(this.selector, this.separator.copy()).setStyle(this.getStyle().copy());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SelectorComponent that = (SelectorComponent)o;
        return Objects.equals(this.getSiblings(), that.getSiblings()) && Objects.equals(this.getStyle(), that.getStyle()) && Objects.equals(this.selector, that.selector) && Objects.equals(this.separator, that.separator);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getSiblings(), this.getStyle(), this.selector, this.separator);
    }
    
    @Override
    public String toString() {
        return ToString.of(this).add("siblings", this.getSiblings(), siblings -> !siblings.isEmpty()).add("style", this.getStyle(), style -> !style.isEmpty()).add("selector", this.selector).add("separator", this.separator, Objects::nonNull).toString();
    }
}
