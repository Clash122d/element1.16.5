// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.event;

import com.google.common.base.Enums;
import com.google.gson.annotations.SerializedName;
import com.google.common.base.Objects;
import me.lucko.helper.text.Component;

public final class HoverEvent
{
    private final Action action;
    private final Component value;
    
    public HoverEvent(final Action action, final Component value) {
        this.action = action;
        this.value = value;
    }
    
    public Action action() {
        return this.action;
    }
    
    public Component value() {
        return this.value;
    }
    
    public HoverEvent copy() {
        return new HoverEvent(this.action, this.value.copy());
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final HoverEvent that = (HoverEvent)other;
        return this.action == that.action && Objects.equal((Object)this.value, (Object)that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { this.action, this.value });
    }
    
    @Override
    public String toString() {
        return Objects.toStringHelper((Object)this).add("action", (Object)this.action).add("value", (Object)this.value).toString();
    }
    
    public enum Action
    {
        @SerializedName("show_text")
        SHOW_TEXT(true), 
        @SerializedName("show_item")
        SHOW_ITEM(true), 
        @SerializedName("show_entity")
        SHOW_ENTITY(true);
        
        private final String toString;
        private final boolean readable;
        
        private Action(final boolean readable) {
            this.toString = Enums.getField((Enum)this).getAnnotation(SerializedName.class).value();
            this.readable = readable;
        }
        
        public boolean readable() {
            return this.readable;
        }
        
        @Deprecated
        public boolean isReadable() {
            return this.readable;
        }
        
        @Override
        public String toString() {
            return this.toString;
        }
    }
}
