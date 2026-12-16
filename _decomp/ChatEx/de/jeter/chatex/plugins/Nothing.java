// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.plugins;

import de.jeter.chatex.utils.Config;
import org.bukkit.entity.Player;

public class Nothing implements PermissionsPlugin
{
    @Override
    public String getPrefix(final Player p) {
        return "";
    }
    
    @Override
    public String getSuffix(final Player p) {
        return "";
    }
    
    @Override
    public String[] getGroupNames(final Player p) {
        final String[] data = { "" };
        return data;
    }
    
    @Override
    public String getName() {
        return "Nothing was found!";
    }
    
    @Override
    public String getMessageFormat(final Player p) {
        return Config.FORMAT.getString();
    }
    
    @Override
    public String getGlobalMessageFormat(final Player p) {
        return Config.GLOBALFORMAT.getString();
    }
}
