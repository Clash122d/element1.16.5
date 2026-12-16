// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import net.diecode.killermoney.events.KMMoneyProcessorEvent;
import java.util.ArrayList;
import org.bukkit.entity.LivingEntity;
import java.util.List;
import org.bukkit.event.Listener;

public class KMBlacklist implements Listener
{
    private static List<LivingEntity> blacklist;
    
    public KMBlacklist() {
        KMBlacklist.blacklist = new ArrayList<LivingEntity>();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onMoneyProcess(final KMMoneyProcessorEvent event) {
        if (KMBlacklist.blacklist.contains(event.getVictim())) {
            event.setCancelled(true);
        }
    }
    
    public static void add(final LivingEntity entity) {
        KMBlacklist.blacklist.add(entity);
    }
    
    public static void remove(final LivingEntity entity) {
        KMBlacklist.blacklist.remove(entity);
    }
}
