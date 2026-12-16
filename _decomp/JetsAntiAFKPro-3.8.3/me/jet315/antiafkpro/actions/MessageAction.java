// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.actions;

import org.bukkit.entity.Player;
import me.clip.placeholderapi.PlaceholderAPI;
import me.jet315.antiafkpro.manager.AFKPlayer;
import org.bukkit.Bukkit;

public class MessageAction extends Action
{
    private boolean registerPlaceHolderAPI;
    
    public MessageAction(final ActionType actionType, final String s) {
        super(actionType, s);
        this.registerPlaceHolderAPI = false;
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            this.registerPlaceHolderAPI = true;
        }
    }
    
    @Override
    public boolean execute(final AFKPlayer afkPlayer) {
        final Player player = afkPlayer.getPlayer();
        final String replaceAll = this.getActionArgument(afkPlayer).replaceAll("%PLAYER%", player.getName());
        if (this.registerPlaceHolderAPI) {
            player.sendMessage(PlaceholderAPI.setPlaceholders(player, replaceAll));
            return true;
        }
        player.sendMessage(replaceAll);
        return true;
    }
}
