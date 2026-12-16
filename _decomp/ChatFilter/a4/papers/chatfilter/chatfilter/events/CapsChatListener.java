// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.events;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.event.EventException;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.Event;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;

public class CapsChatListener implements EventExecutor, Listener
{
    ChatFilter chatFilter;
    
    public CapsChatListener(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public void execute(final Listener listener, final Event event) throws EventException {
        this.onPlayerCaps((AsyncPlayerChatEvent)event);
    }
    
    public void onPlayerCaps(final AsyncPlayerChatEvent event) {
        String msg = event.getMessage();
        if (this.chatFilter.deCap) {
            if (event.getPlayer().hasPermission("chatfilter.bypass") || event.getPlayer().hasPermission("chatfilter.bypass.caps")) {
                return;
            }
            if (this.isURL(msg)) {
                return;
            }
            final char[] charArray = msg.toCharArray();
            int counter = 0;
            for (final char c : charArray) {
                if (Character.isUpperCase(c)) {
                    ++counter;
                }
            }
            if (counter >= this.chatFilter.capsAmount) {
                msg = msg.charAt(0) + msg.substring(1).toLowerCase();
            }
            String newmsg = msg;
            for (final Player p : Bukkit.getOnlinePlayers()) {
                final String player = p.getName();
                if (msg.toLowerCase().contains(player.toLowerCase())) {
                    newmsg = newmsg.replace(player.toLowerCase(), player);
                }
            }
            event.setMessage(newmsg);
        }
    }
    
    public boolean isURL(final String str) {
        boolean matched = false;
        final Pattern p = Pattern.compile(this.chatFilter.URL_REGEX);
        final Matcher m = p.matcher(str);
        if (m.find()) {
            matched = true;
        }
        return matched;
    }
}
