// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.events;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import a4.papers.chatfilter.chatfilter.shared.lang.EnumStrings;
import java.math.BigDecimal;
import a4.papers.chatfilter.chatfilter.shared.StringSimilarity;
import org.bukkit.event.EventException;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.Event;
import java.util.HashMap;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import a4.papers.chatfilter.chatfilter.shared.ChatData;
import java.util.UUID;
import java.util.Map;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;

public class ChatDelayListener implements EventExecutor, Listener
{
    public Map<UUID, ChatData> chatmsgs;
    ChatFilter chatFilter;
    private HashMap<UUID, String> chatMSG;
    private HashMap<UUID, Long> cooldown;
    
    public ChatDelayListener(final ChatFilter instance) {
        this.chatmsgs = new HashMap<UUID, ChatData>();
        this.chatMSG = new HashMap<UUID, String>();
        this.cooldown = new HashMap<UUID, Long>();
        this.chatFilter = instance;
    }
    
    public void execute(final Listener listener, final Event event) throws EventException {
        this.onPlayerSpam((AsyncPlayerChatEvent)event);
    }
    
    @EventHandler
    public void onPlayerSpam(final AsyncPlayerChatEvent e) {
        if (!this.chatFilter.antiRepeatEnabled) {
            return;
        }
        if (e.getPlayer().hasPermission("chatfilter.bypass") || e.getPlayer().hasPermission("chatfilter.bypass.repeat")) {
            return;
        }
        final Player p = e.getPlayer();
        final UUID playerUUID = p.getUniqueId();
        final String msg = e.getMessage();
        this.chatmsgs.containsKey(playerUUID);
        final long configtime = this.chatFilter.repeatDelay * 1000L;
        if (!p.hasPermission("chatfilter.bypass") || (!e.getPlayer().hasPermission("chatfilter.bypass.repeat") && this.chatFilter.antiRepeatEnabled)) {
            if (this.chatmsgs.containsKey(playerUUID)) {
                final long time = this.chatmsgs.get(playerUUID).getLong();
                final double sim = StringSimilarity.similarity(msg, this.chatmsgs.get(playerUUID).getString());
                final BigDecimal d = new BigDecimal(this.chatFilter.percentage.trim().replace("%", "")).divide(BigDecimal.valueOf(100L));
                if (sim > d.doubleValue()) {
                    if (time > System.currentTimeMillis()) {
                        e.setCancelled(true);
                        final int remainingTime = Math.round((float)((this.chatmsgs.get(playerUUID).getLong() - System.currentTimeMillis()) / 1000L * 10L)) / 10;
                        String timeString = "";
                        if (remainingTime >= 2) {
                            timeString = remainingTime + " seconds";
                        }
                        else {
                            timeString = "1 second";
                        }
                        p.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.chatRepeatMessage.s).replace("%time%", timeString)));
                    }
                    else {
                        this.chatmsgs.put(playerUUID, new ChatData(msg, System.currentTimeMillis() + configtime));
                    }
                }
                else {
                    this.chatmsgs.remove(playerUUID);
                }
            }
            else {
                this.chatmsgs.put(playerUUID, new ChatData(msg, System.currentTimeMillis() + configtime));
            }
        }
    }
}
