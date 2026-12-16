// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.event;

import com.sk89q.worldedit.util.formatting.text.util.NameMap;
import java.util.Map;
import com.sk89q.worldedit.util.formatting.text.util.ShadyPines;
import java.util.Objects;

public final class ClickEvent
{
    private final Action action;
    private final String value;
    
    public static ClickEvent of(final Action action, final String value) {
        return new ClickEvent(action, value);
    }
    
    public static ClickEvent openUrl(final String url) {
        return of(Action.OPEN_URL, url);
    }
    
    public static ClickEvent openFile(final String file) {
        return of(Action.OPEN_FILE, file);
    }
    
    public static ClickEvent runCommand(final String command) {
        return of(Action.RUN_COMMAND, command);
    }
    
    public static ClickEvent suggestCommand(final String command) {
        return of(Action.SUGGEST_COMMAND, command);
    }
    
    public static ClickEvent changePage(final String page) {
        return of(Action.CHANGE_PAGE, page);
    }
    
    public static ClickEvent changePage(final int page) {
        return changePage(String.valueOf(page));
    }
    
    public static ClickEvent copyToClipboard(final String text) {
        return of(Action.COPY_TO_CLIPBOARD, text);
    }
    
    private ClickEvent(final Action action, final String value) {
        this.action = Objects.requireNonNull(action, "action");
        this.value = Objects.requireNonNull(value, "value");
    }
    
    public Action action() {
        return this.action;
    }
    
    public String value() {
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
        final ClickEvent that = (ClickEvent)other;
        return this.action == that.action && Objects.equals(this.value, that.value);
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
        OPEN_URL("open_url", true), 
        OPEN_FILE("open_file", false), 
        RUN_COMMAND("run_command", true), 
        SUGGEST_COMMAND("suggest_command", true), 
        CHANGE_PAGE("change_page", true), 
        COPY_TO_CLIPBOARD("copy_to_clipboard", true);
        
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
