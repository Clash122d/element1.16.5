// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl;

import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import java.util.Objects;
import com.viaversion.viaversion.libs.mcstructs.snbt.SNbtSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.TextComponentSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.HoverEventAction;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;

public class TextHoverEvent extends AHoverEvent
{
    private ATextComponent text;
    
    public TextHoverEvent(final HoverEventAction action, final ATextComponent text) {
        super(action);
        this.text = text;
    }
    
    public TextHoverEvent setAction(final HoverEventAction action) {
        this.action = action;
        return this;
    }
    
    public ATextComponent getText() {
        return this.text;
    }
    
    public TextHoverEvent setText(final ATextComponent text) {
        this.text = text;
        return this;
    }
    
    @Override
    public TextHoverEvent toLegacy(final TextComponentSerializer textComponentSerializer, final SNbtSerializer<?> sNbtSerializer) {
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TextHoverEvent that = (TextHoverEvent)o;
        return Objects.equals(this.text, that.text);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.text);
    }
    
    @Override
    public String toString() {
        return ToString.of(this).add("text", this.text).toString();
    }
}
