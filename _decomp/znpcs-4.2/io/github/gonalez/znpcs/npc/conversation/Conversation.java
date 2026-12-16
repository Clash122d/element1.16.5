// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.conversation;

import io.github.gonalez.znpcs.configuration.ConfigurationConstants;
import java.util.ArrayList;
import java.util.List;

public class Conversation
{
    private final String name;
    private final List<ConversationKey> texts;
    private int radius;
    private int delay;
    
    public Conversation(final String name) {
        this(name, new ArrayList<ConversationKey>());
    }
    
    protected Conversation(final String name, final List<ConversationKey> text) {
        this.radius = 5;
        this.delay = 10;
        this.name = name;
        this.texts = text;
    }
    
    public String getName() {
        return this.name;
    }
    
    public List<ConversationKey> getTexts() {
        return this.texts;
    }
    
    public int getDelay() {
        return this.delay;
    }
    
    public int getRadius() {
        return this.radius;
    }
    
    public void setDelay(final int delay) {
        this.delay = delay;
    }
    
    public void setRadius(final int radius) {
        this.radius = radius;
    }
    
    public static Conversation forName(final String name) {
        return ConfigurationConstants.NPC_CONVERSATIONS.stream().filter(conversation -> conversation.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
    
    public static boolean exists(final String name) {
        return ConfigurationConstants.NPC_CONVERSATIONS.stream().anyMatch(conversation -> conversation.getName().equalsIgnoreCase(name));
    }
}
