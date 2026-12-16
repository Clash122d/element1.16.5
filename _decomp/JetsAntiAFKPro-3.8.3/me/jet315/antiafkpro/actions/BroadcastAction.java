// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.actions;

import java.util.Iterator;
import org.bukkit.entity.Player;
import me.clip.placeholderapi.PlaceholderAPI;
import me.jet315.antiafkpro.manager.AFKPlayer;
import org.bukkit.Bukkit;

public class BroadcastAction extends Action
{
    private boolean registerPlaceHolderAPI;
    
    public BroadcastAction(final ActionType actionType, final String s) {
        super(actionType, s);
        this.registerPlaceHolderAPI = false;
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            this.registerPlaceHolderAPI = true;
        }
    }
    
    @Override
    public boolean execute(final AFKPlayer afkPlayer) {
        final Player player = afkPlayer.getPlayer();
        String s = this.getActionArgument(afkPlayer).replaceAll("%PLAYER%", player.getName());
        if (this.registerPlaceHolderAPI) {
            s = PlaceholderAPI.setPlaceholders(player, s);
        }
        final Iterator iterator = Bukkit.getOnlinePlayers().iterator();
        while (iterator.hasNext()) {
            ((Player)iterator.next()).sendMessage(s);
        }
        Bukkit.getConsoleSender().sendMessage(s);
        return true;
    }
}
