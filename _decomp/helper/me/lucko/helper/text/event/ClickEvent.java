// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.event;

import com.google.common.base.Enums;
import com.google.gson.annotations.SerializedName;
import com.google.common.base.Objects;

public final class ClickEvent
{
    private final Action action;
    private final String value;
    
    public ClickEvent(final Action action, final String value) {
        this.action = action;
        this.value = value;
    }
    
    public Action action() {
        return this.action;
    }
    
    public String value() {
        return this.value;
    }
    
    public ClickEvent copy() {
        return new ClickEvent(this.action, this.value);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final ClickEvent that = (ClickEvent)other;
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
        @SerializedName("open_url")
        OPEN_URL(true), 
        @SerializedName("open_file")
        OPEN_FILE(false), 
        @SerializedName("run_command")
        RUN_COMMAND(true), 
        @SerializedName("suggest_command")
        SUGGEST_COMMAND(true), 
        @SerializedName("change_page")
        CHANGE_PAGE(true);
        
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
