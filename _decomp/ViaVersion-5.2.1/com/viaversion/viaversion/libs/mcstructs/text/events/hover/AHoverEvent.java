// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.events.hover;

import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.TextHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.snbt.SNbtSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.TextComponentSerializer;

public abstract class AHoverEvent
{
    protected HoverEventAction action;
    
    public AHoverEvent(final HoverEventAction action) {
        this.action = action;
    }
    
    public HoverEventAction getAction() {
        return this.action;
    }
    
    public abstract TextHoverEvent toLegacy(final TextComponentSerializer p0, final SNbtSerializer<?> p1);
    
    @Override
    public abstract boolean equals(final Object p0);
    
    @Override
    public abstract int hashCode();
    
    @Override
    public abstract String toString();
}
