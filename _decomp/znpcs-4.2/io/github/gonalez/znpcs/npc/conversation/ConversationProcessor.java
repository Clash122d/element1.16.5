// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.conversation;

import java.util.HashMap;
import io.github.gonalez.znpcs.npc.NPCAction;
import org.bukkit.Sound;
import io.github.gonalez.znpcs.configuration.ConfigurationConstants;
import io.github.gonalez.znpcs.npc.hologram.replacer.LineReplacer;
import io.github.gonalez.znpcs.user.ZUser;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;
import io.github.gonalez.znpcs.ServersNPC;
import org.bukkit.entity.Player;
import io.github.gonalez.znpcs.npc.NPC;
import java.util.UUID;
import java.util.Map;

public class ConversationProcessor
{
    private static final Map<UUID, String> RUNNING_CONVERSATIONS;
    private static final String WHITE_SPACE = " ";
    private static final int CONVERSATION_DELAY = 20;
    private final NPC npc;
    private final ConversationModel conversationModel;
    private final Player player;
    private int conversationIndex;
    private long conversationIndexDelay;
    
    public ConversationProcessor(final NPC npc, final ConversationModel conversationModel, final Player player) {
        this.conversationIndex = 0;
        this.conversationIndexDelay = System.nanoTime();
        if (conversationModel.getConversation().getTexts().isEmpty()) {
            throw new IllegalStateException("conversation should have a text.");
        }
        this.npc = npc;
        this.conversationModel = conversationModel;
        this.player = player;
        ConversationProcessor.RUNNING_CONVERSATIONS.put(player.getUniqueId(), conversationModel.getConversationName());
        this.start();
    }
    
    private void start() {
        ServersNPC.SCHEDULER.runTaskTimer(new BukkitRunnable() {
            public void run() {
                if (Bukkit.getPlayer(ConversationProcessor.this.player.getUniqueId()) == null || ConversationProcessor.this.conversationIndex > ConversationProcessor.this.conversationModel.getConversation().getTexts().size() - 1 || ConversationProcessor.this.conversationModel.canRun(ConversationProcessor.this.npc, ConversationProcessor.this.player)) {
                    ConversationProcessor.RUNNING_CONVERSATIONS.remove(ConversationProcessor.this.player.getUniqueId());
                    this.cancel();
                    return;
                }
                final ConversationKey conversationKey = ConversationProcessor.this.conversationModel.getConversation().getTexts().get(ConversationProcessor.this.conversationIndex);
                final long conversationDelayNanos = System.nanoTime() - ConversationProcessor.this.conversationIndexDelay;
                if (ConversationProcessor.this.conversationIndex != 0 && conversationDelayNanos < 1000000000L * conversationKey.getDelay()) {
                    return;
                }
                final ZUser user = ZUser.find(ConversationProcessor.this.player);
                conversationKey.getLines().forEach(s -> ConversationProcessor.this.player.sendMessage(LineReplacer.makeAll(user, s).replace(ConfigurationConstants.SPACE_SYMBOL, " ")));
                if (conversationKey.getActions().size() > 0) {
                    conversationKey.getActions().forEach(action -> action.run(user, action.getAction()));
                }
                if (conversationKey.getSoundName() != null && conversationKey.getSoundName().length() > 0) {
                    try {
                        final Sound sound = Sound.valueOf(conversationKey.getSoundName().toUpperCase());
                        ConversationProcessor.this.player.playSound(ConversationProcessor.this.player.getLocation(), sound, 0.2f, 1.0f);
                    }
                    catch (final IllegalArgumentException ex) {}
                }
                ConversationProcessor.this.conversationIndexDelay = System.nanoTime();
                final ConversationProcessor this$0 = ConversationProcessor.this;
                ++this$0.conversationIndex;
            }
        }, 5, 20);
    }
    
    public static boolean isPlayerConversing(final UUID uuid) {
        return ConversationProcessor.RUNNING_CONVERSATIONS.containsKey(uuid);
    }
    
    static {
        RUNNING_CONVERSATIONS = new HashMap<UUID, String>();
    }
}
