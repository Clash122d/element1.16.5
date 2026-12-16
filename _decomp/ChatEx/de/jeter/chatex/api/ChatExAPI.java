// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.api;

import org.bukkit.entity.Player;
import de.jeter.chatex.utils.AntiSpamManager;
import de.jeter.chatex.plugins.PluginManager;

public class ChatExAPI
{
    public String getPermissionHandlerName() {
        return PluginManager.getInstance().getName();
    }
    
    public AntiSpamManager getAntiSpamManager() {
        return AntiSpamManager.getInstance();
    }
    
    public String getPrefix(final Player p) {
        return PluginManager.getInstance().getPrefix(p);
    }
    
    public String getSuffix(final Player p) {
        return PluginManager.getInstance().getSuffix(p);
    }
    
    public String[] getGroupNames(final Player p) {
        return PluginManager.getInstance().getGroupNames(p);
    }
    
    public String getMessageFormat(final Player p) {
        return PluginManager.getInstance().getMessageFormat(p);
    }
    
    public String getGlobalMessageFormat(final Player p) {
        return PluginManager.getInstance().getGlobalMessageFormat(p);
    }
}
