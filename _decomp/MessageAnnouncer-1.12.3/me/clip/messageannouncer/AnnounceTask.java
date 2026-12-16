// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.messageannouncer;

import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.util.List;

public class AnnounceTask implements Runnable
{
    private final List<String> announcement;
    
    public AnnounceTask(final List<String> announcement) {
        this.announcement = announcement;
    }
    
    @Override
    public void run() {
        for (final Player p : Bukkit.getServer().getOnlinePlayers()) {
            MessageAnnouncer.sendAnnouncement(p, this.announcement);
        }
    }
}
