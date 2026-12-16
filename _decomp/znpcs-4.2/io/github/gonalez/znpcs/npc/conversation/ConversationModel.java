// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.conversation;

import java.util.stream.Stream;
import org.bukkit.entity.Player;
import io.github.gonalez.znpcs.npc.NPC;
import java.util.HashMap;
import java.util.UUID;
import java.util.Map;

public class ConversationModel
{
    private String conversationName;
    private ConversationType conversationType;
    private final transient Map<UUID, Long> lastStarted;
    
    public ConversationModel(final String conversationName, final String conversationType) {
        this.lastStarted = new HashMap<UUID, Long>();
        this.conversationName = conversationName;
        try {
            this.conversationType = ConversationType.valueOf(conversationType.toUpperCase());
        }
        catch (final IllegalArgumentException exception) {
            throw new IllegalStateException("can't find conversation type " + conversationType);
        }
    }
    
    public String getConversationName() {
        return this.conversationName;
    }
    
    public ConversationType getConversationType() {
        return this.conversationType;
    }
    
    public Conversation getConversation() {
        return Conversation.forName(this.conversationName);
    }
    
    public void startConversation(final NPC npc, final Player player) {
        if (!Conversation.exists(this.conversationName)) {
            throw new IllegalStateException("can't find conversation " + this.conversationName);
        }
        if (ConversationProcessor.isPlayerConversing(player.getUniqueId())) {
            return;
        }
        if (this.lastStarted.containsKey(player.getUniqueId())) {
            final long lastConversationNanos = System.nanoTime() - this.lastStarted.get(player.getUniqueId());
            if (lastConversationNanos < 1000000000L * this.getConversation().getDelay()) {
                return;
            }
        }
        this.lastStarted.remove(player.getUniqueId());
        if (this.conversationType.canStart(npc, this.getConversation(), player)) {
            new ConversationProcessor(npc, this, player);
            this.lastStarted.put(player.getUniqueId(), System.nanoTime());
        }
    }
    
    public boolean canRun(final NPC npc, final Player player) {
        return Stream.of(ConversationType.values()).anyMatch(conversationType1 -> !conversationType1.canStart(npc, this.getConversation(), player));
    }
    
    private ConversationModel() {
        this.lastStarted = new HashMap<UUID, Long>();
    }
    
    public enum ConversationType permits ConversationModel$ConversationType$1, ConversationModel$ConversationType$2
    {
        RADIUS {
            public boolean canStart(final NPC npc, final Conversation conversation, final Player player) {
                return player.getWorld() == npc.getLocation().getWorld() && player.getLocation().distance(npc.getLocation()) <= conversation.getRadius();
            }
        }, 
        CLICK {
            public boolean canStart(final NPC npc, final Conversation conversation, final Player player) {
                return true;
            }
        };
        
        abstract boolean canStart(final NPC p0, final Conversation p1, final Player p2);
    }
}
