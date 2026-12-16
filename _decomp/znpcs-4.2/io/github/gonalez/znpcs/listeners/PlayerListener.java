// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.listeners;

import io.github.gonalez.znpcs.npc.conversation.ConversationModel;
import io.github.gonalez.znpcs.npc.event.NPCInteractEvent;
import org.bukkit.event.Event;
import io.github.gonalez.znpcs.user.EventService;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import io.github.gonalez.znpcs.user.ZUser;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.Plugin;
import io.github.gonalez.znpcs.ServersNPC;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    public PlayerListener(final ServersNPC serversNPC) {
        serversNPC.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)serversNPC);
    }
    
    @EventHandler
    public void onJoin(final PlayerJoinEvent event) {
        ZUser.find(event.getPlayer());
    }
    
    @EventHandler
    public void onQuit(final PlayerQuitEvent event) {
        ZUser.unregister(event.getPlayer());
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onTalk(final AsyncPlayerChatEvent event) {
        final ZUser zUser = ZUser.find(event.getPlayer());
        if (EventService.hasService(zUser, (Class<? extends Event>)AsyncPlayerChatEvent.class)) {
            event.setCancelled(true);
            final EventService<AsyncPlayerChatEvent> eventService = EventService.findService(zUser, AsyncPlayerChatEvent.class);
            eventService.runAll(event);
            zUser.getEventServices().remove(eventService);
        }
    }
    
    @EventHandler
    public void onConversation(final NPCInteractEvent event) {
        final ConversationModel conversationStorage = event.getNpc().getNpcPojo().getConversation();
        if (conversationStorage == null || conversationStorage.getConversationType() != ConversationModel.ConversationType.CLICK) {
            return;
        }
        event.getNpc().tryStartConversation(event.getPlayer());
    }
}
