// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.task;

import java.util.Iterator;
import io.github.gonalez.znpcs.npc.conversation.ConversationModel;
import io.github.gonalez.znpcs.npc.FunctionFactory;
import io.github.gonalez.znpcs.configuration.ConfigurationConstants;
import io.github.gonalez.znpcs.user.ZUser;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import io.github.gonalez.znpcs.npc.NPC;
import org.bukkit.plugin.Plugin;
import io.github.gonalez.znpcs.ServersNPC;
import org.bukkit.scheduler.BukkitRunnable;

public class NPCManagerTask extends BukkitRunnable
{
    public NPCManagerTask(final ServersNPC serversNPC) {
        this.runTaskTimerAsynchronously((Plugin)serversNPC, 60L, 1L);
    }
    
    public void run() {
        for (final NPC npc : NPC.all()) {
            final boolean hasPath = npc.getNpcPath() != null;
            if (hasPath) {
                npc.getNpcPath().handle();
            }
            for (final Player player : Bukkit.getOnlinePlayers()) {
                final ZUser zUser = ZUser.find(player);
                final boolean canSeeNPC = player.getWorld() == npc.getLocation().getWorld() && player.getLocation().distance(npc.getLocation()) <= ConfigurationConstants.VIEW_DISTANCE;
                if (npc.getViewers().contains(zUser) && !canSeeNPC) {
                    npc.delete(zUser);
                }
                else {
                    if (!canSeeNPC) {
                        continue;
                    }
                    if (!npc.getViewers().contains(zUser)) {
                        npc.spawn(zUser);
                    }
                    if (FunctionFactory.isTrue(npc, "look") && !hasPath) {
                        npc.lookAt(zUser, player.getLocation(), false);
                    }
                    npc.getHologram().updateNames(zUser);
                    final ConversationModel conversationStorage = npc.getNpcPojo().getConversation();
                    if (conversationStorage == null || conversationStorage.getConversationType() != ConversationModel.ConversationType.RADIUS) {
                        continue;
                    }
                    npc.tryStartConversation(player);
                }
            }
        }
    }
}
