// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.functions;

import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.diecode.killermoney.Utils;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import net.diecode.killermoney.objects.CExpProperties;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.ExperienceOrb;
import net.diecode.killermoney.events.KMCExpDropEvent;
import org.bukkit.event.Listener;

public class CExpHandler implements Listener
{
    @EventHandler
    public void onCExpDrop(final KMCExpDropEvent e) {
        if (e.isCancelled()) {
            return;
        }
        ((ExperienceOrb)e.getLocation().getWorld().spawn(e.getLocation(), (Class)ExperienceOrb.class)).setExperience(e.getValue());
    }
    
    public static void process(final CExpProperties cExpProperties, final Location location, final Player killer) {
        if (cExpProperties.chanceGen()) {
            final int value = Utils.randomNumber(cExpProperties.getMinAmount(), cExpProperties.getMaxAmount());
            Bukkit.getPluginManager().callEvent((Event)new KMCExpDropEvent(location, value, killer));
        }
    }
}
