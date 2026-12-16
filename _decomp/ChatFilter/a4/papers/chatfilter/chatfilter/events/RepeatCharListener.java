// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.events;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.event.EventException;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.Event;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;

public class RepeatCharListener implements EventExecutor, Listener
{
    ChatFilter chatFilter;
    
    public RepeatCharListener(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public void execute(final Listener listener, final Event event) throws EventException {
        this.onPlayerCarSpam((AsyncPlayerChatEvent)event);
    }
    
    public void onPlayerCarSpam(final AsyncPlayerChatEvent event) {
        final String msg = event.getMessage();
        if (this.chatFilter.antiSpamEnabled) {
            if (event.getPlayer().hasPermission("chatfilter.bypass") || event.getPlayer().hasPermission("chatfilter.bypass.characters")) {
                return;
            }
            if (this.isURL(msg)) {
                return;
            }
            event.setMessage(this.chatFilter.antiSpamPattern.matcher(msg).replaceAll(new String(new char[this.chatFilter.antiSpamReplaceAmount]).replace("\u0000", "$1")));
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
