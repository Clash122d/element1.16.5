// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.messageannouncer;

import java.util.List;
import org.bukkit.plugin.Plugin;
import java.util.Random;

public class IntervalTask implements Runnable
{
    private MessageAnnouncer plugin;
    
    public IntervalTask(final MessageAnnouncer instance) {
        this.plugin = instance;
    }
    
    @Override
    public void run() {
        final List<String> active = Announcements.getIntervalAnnouncements();
        if (active == null || active.isEmpty()) {
            return;
        }
        String id = null;
        if (MessageAnnouncer.random) {
            int s = new Random().nextInt(active.size());
            if (MessageAnnouncer.last == s) {
                s = new Random().nextInt(active.size());
            }
            MessageAnnouncer.last = s;
            id = active.get(s);
        }
        else if (MessageAnnouncer.last < active.size()) {
            ++MessageAnnouncer.last;
            id = active.get(MessageAnnouncer.last - 1);
        }
        else {
            MessageAnnouncer.last = 1;
            id = active.get(0);
        }
        if (id == null) {
            return;
        }
        final List<String> send = Announcements.getAnnouncement(id);
        if (send != null && !send.isEmpty()) {
            this.plugin.getServer().getScheduler().runTask((Plugin)this.plugin, (Runnable)new AnnounceTask(send));
        }
    }
}
