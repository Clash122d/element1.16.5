// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.event;

import net.kyori.adventure.util.Index;
import net.kyori.examination.Examiner;
import net.kyori.examination.string.StringExaminer;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.adventure.text.format.Style;
import java.util.Objects;
import java.net.URL;
import net.kyori.adventure.text.format.StyleBuilderApplicable;
import net.kyori.examination.Examinable;

public final class ClickEvent implements Examinable, StyleBuilderApplicable
{
    private final Action action;
    private final String value;
    
    public static ClickEvent openUrl(final String url) {
        return new ClickEvent(Action.OPEN_URL, url);
    }
    
    public static ClickEvent openUrl(final URL url) {
        return openUrl(url.toExternalForm());
    }
    
    public static ClickEvent openFile(final String file) {
        return new ClickEvent(Action.OPEN_FILE, file);
    }
    
    public static ClickEvent runCommand(final String command) {
        return new ClickEvent(Action.RUN_COMMAND, command);
    }
    
    public static ClickEvent suggestCommand(final String command) {
        return new ClickEvent(Action.SUGGEST_COMMAND, command);
    }
    
    public static ClickEvent changePage(final String page) {
        return new ClickEvent(Action.CHANGE_PAGE, page);
    }
    
    public static ClickEvent changePage(final int page) {
        return changePage(String.valueOf(page));
    }
    
    public static ClickEvent copyToClipboard(final String text) {
        return new ClickEvent(Action.COPY_TO_CLIPBOARD, text);
    }
    
    public static ClickEvent clickEvent(final Action action, final String value) {
        return new ClickEvent(action, value);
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
    public void styleApply(final Style.Builder style) {
        style.clickEvent(this);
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
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("action", this.action), ExaminableProperty.of("value", this.value) });
    }
    
    @Override
    public String toString() {
        return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
    }
    
    public enum Action
    {
        OPEN_URL("open_url", true), 
        OPEN_FILE("open_file", false), 
        RUN_COMMAND("run_command", true), 
        SUGGEST_COMMAND("suggest_command", true), 
        CHANGE_PAGE("change_page", true), 
        COPY_TO_CLIPBOARD("copy_to_clipboard", true);
        
        public static final Index<String, Action> NAMES;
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
            NAMES = Index.create(Action.class, constant -> constant.name);
        }
    }
}
