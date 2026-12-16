// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.components;

import javax.annotation.Nullable;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;

public abstract class NbtComponent extends ATextComponent
{
    private String component;
    private boolean resolve;
    private ATextComponent separator;
    
    public NbtComponent(final String component, final boolean resolve) {
        this(component, resolve, null);
    }
    
    public NbtComponent(final String component, final boolean resolve, @Nullable final ATextComponent separator) {
        this.component = component;
        this.resolve = resolve;
        this.separator = separator;
    }
    
    public String getComponent() {
        return this.component;
    }
    
    public NbtComponent setComponent(final String component) {
        this.component = component;
        return this;
    }
    
    public boolean isResolve() {
        return this.resolve;
    }
    
    public NbtComponent setResolve(final boolean resolve) {
        this.resolve = resolve;
        return this;
    }
    
    @Nullable
    public ATextComponent getSeparator() {
        return this.separator;
    }
    
    public NbtComponent setSeparator(final ATextComponent separator) {
        this.separator = separator;
        return this;
    }
    
    @Override
    public String asSingleString() {
        return "";
    }
}
