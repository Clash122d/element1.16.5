// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.conversation;

import java.util.ArrayList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.StreamSupport;
import io.github.gonalez.znpcs.npc.NPCAction;
import java.util.List;
import com.google.common.base.Splitter;

public class ConversationKey
{
    private static final Splitter SPACE_SPLITTER;
    private final List<String> lines;
    private final List<NPCAction> actions;
    private int delay;
    private String soundName;
    
    public ConversationKey(final String line) {
        this(ConversationKey.SPACE_SPLITTER.split((CharSequence)line));
    }
    
    public ConversationKey(final Iterable<String> line) {
        this.delay = 1;
        this.lines = StreamSupport.stream(line.spliterator(), false).map((Function<? super String, ?>)String::toString).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        this.actions = new ArrayList<NPCAction>();
    }
    
    public List<String> getLines() {
        return this.lines;
    }
    
    public int getDelay() {
        return this.delay;
    }
    
    public String getSoundName() {
        return this.soundName;
    }
    
    public List<NPCAction> getActions() {
        return this.actions;
    }
    
    public void setDelay(final int delay) {
        this.delay = delay;
    }
    
    public void setSoundName(final String soundName) {
        this.soundName = soundName;
    }
    
    public String getTextFormatted() {
        if (this.lines.isEmpty()) {
            return "";
        }
        final String text = this.lines.iterator().next();
        final int fixedLength = Math.min(text.length(), 28);
        return text.substring(0, fixedLength);
    }
    
    static {
        SPACE_SPLITTER = Splitter.on(" ");
    }
}
