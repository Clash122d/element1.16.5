// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.components.nbt;

import java.util.List;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import java.util.Objects;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.NbtComponent;

public class EntityNbtComponent extends NbtComponent
{
    private String selector;
    
    public EntityNbtComponent(final String component, final boolean resolve, final String selector) {
        super(component, resolve);
        this.selector = selector;
    }
    
    public EntityNbtComponent(final String component, final boolean resolve, final ATextComponent separator, final String selector) {
        super(component, resolve, separator);
        this.selector = selector;
    }
    
    public String getSelector() {
        return this.selector;
    }
    
    public EntityNbtComponent setSelector(final String selector) {
        this.selector = selector;
        return this;
    }
    
    @Override
    public ATextComponent copy() {
        return this.putMetaCopy(this.shallowCopy());
    }
    
    @Override
    public ATextComponent shallowCopy() {
        if (this.getSeparator() == null) {
            return new EntityNbtComponent(this.getComponent(), this.isResolve(), null, this.selector).setStyle(this.getStyle().copy());
        }
        return new EntityNbtComponent(this.getComponent(), this.isResolve(), this.getSeparator(), this.selector).setStyle(this.getStyle().copy());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final EntityNbtComponent that = (EntityNbtComponent)o;
        return Objects.equals(this.getSiblings(), that.getSiblings()) && Objects.equals(this.getStyle(), that.getStyle()) && Objects.equals(this.selector, that.selector);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getSiblings(), this.getStyle(), this.selector);
    }
    
    @Override
    public String toString() {
        return ToString.of(this).add("siblings", this.getSiblings(), siblings -> !siblings.isEmpty()).add("style", this.getStyle(), style -> !style.isEmpty()).add("selector", this.selector).toString();
    }
}
