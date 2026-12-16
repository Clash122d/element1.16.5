// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.listeners;

import com.gmail.nossr50.events.skills.abilities.McMMOPlayerAbilityDeactivateEvent;
import org.bukkit.event.EventHandler;
import com.gmail.nossr50.events.skills.abilities.McMMOPlayerAbilityActivateEvent;
import org.bukkit.entity.Player;
import main.java.me.dniym.IllegalStack;
import java.util.UUID;
import java.util.HashSet;
import org.bukkit.event.Listener;

public class mcMMOListener implements Listener
{
    private static final HashSet<UUID> mcMMOactive;
    private final IllegalStack plugin;
    
    public mcMMOListener(final IllegalStack illegalStack) {
        this.plugin = illegalStack;
    }
    
    public static boolean ismcMMOActive(final Player player) {
        return mcMMOListener.mcMMOactive != null && mcMMOListener.mcMMOactive.contains(player.getUniqueId());
    }
    
    @EventHandler
    public void onAbilActivate(final McMMOPlayerAbilityActivateEvent e) {
        mcMMOListener.mcMMOactive.add(e.getPlayer().getUniqueId());
    }
    
    @EventHandler
    public void onAbilDeactivate(final McMMOPlayerAbilityDeactivateEvent e) {
        mcMMOListener.mcMMOactive.remove(e.getPlayer().getUniqueId());
    }
    
    static {
        mcMMOactive = new HashSet<UUID>();
    }
}
