// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.event;

import com.sk89q.worldedit.util.formatting.text.util.NameMap;
import java.util.Map;
import com.sk89q.worldedit.util.formatting.text.util.ShadyPines;
import java.util.Objects;
import com.sk89q.worldedit.util.formatting.text.Component;

public final class HoverEvent
{
    private final Action action;
    private final Component value;
    
    public static HoverEvent of(final Action action, final Component value) {
        return new HoverEvent(action, value);
    }
    
    public static HoverEvent showText(final Component text) {
        return of(Action.SHOW_TEXT, text);
    }
    
    public static HoverEvent showItem(final Component item) {
        return of(Action.SHOW_ITEM, item);
    }
    
    public static HoverEvent showEntity(final Component entity) {
        return of(Action.SHOW_ENTITY, entity);
    }
    
    private HoverEvent(final Action action, final Component value) {
        this.action = Objects.requireNonNull(action, "action");
        this.value = Objects.requireNonNull(value, "value");
    }
    
    public Action action() {
        return this.action;
    }
    
    public Component value() {
        return this.value;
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
        return this.action == that.action && this.value.equals(that.value);
    }
    
    @Override
    public int hashCode() {
        int result = this.action.hashCode();
        result = 31 * result + this.value.hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return ShadyPines.toString(this, map -> {
            map.put("action", this.action);
            map.put("value", this.value);
        });
    }
    
    public enum Action
    {
        SHOW_TEXT("show_text", true), 
        SHOW_ITEM("show_item", true), 
        SHOW_ENTITY("show_entity", true);
        
        public static final NameMap<Action> NAMES;
        private final String name;
        private final boolean readable;
        
        private Action(final String name, final boolean readable) {
            this.name = name;
            this.readable = readable;
        }
        
        public boolean readable() {
            return this.readable;
        }
        
        @Override
        public String toString() {
            return this.name;
        }
        
        static {
            NAMES = NameMap.create(Action.class, constant -> constant.name);
        }
    }
}
