// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.components.nbt;

import java.util.List;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import java.util.Objects;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import com.viaversion.viaversion.libs.mcstructs.text.components.NbtComponent;

public class StorageNbtComponent extends NbtComponent
{
    private Identifier id;
    
    public StorageNbtComponent(final String component, final boolean resolve, final Identifier id) {
        super(component, resolve);
        this.id = id;
    }
    
    public StorageNbtComponent(final String component, final boolean resolve, final ATextComponent separator, final Identifier id) {
        super(component, resolve, separator);
        this.id = id;
    }
    
    public Identifier getId() {
        return this.id;
    }
    
    public StorageNbtComponent setId(final Identifier id) {
        this.id = id;
        return this;
    }
    
    @Override
    public ATextComponent copy() {
        return this.putMetaCopy(this.shallowCopy());
    }
    
    @Override
    public ATextComponent shallowCopy() {
        if (this.getSeparator() == null) {
            return new StorageNbtComponent(this.getComponent(), this.isResolve(), null, this.id).setStyle(this.getStyle().copy());
        }
        return new StorageNbtComponent(this.getComponent(), this.isResolve(), this.getSeparator(), this.id).setStyle(this.getStyle().copy());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StorageNbtComponent that = (StorageNbtComponent)o;
        return Objects.equals(this.getSiblings(), that.getSiblings()) && Objects.equals(this.getStyle(), that.getStyle()) && Objects.equals(this.id, that.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getSiblings(), this.getStyle(), this.id);
    }
    
    @Override
    public String toString() {
        return ToString.of(this).add("siblings", this.getSiblings(), siblings -> !siblings.isEmpty()).add("style", this.getStyle(), style -> !style.isEmpty()).add("id", this.id).toString();
    }
}
