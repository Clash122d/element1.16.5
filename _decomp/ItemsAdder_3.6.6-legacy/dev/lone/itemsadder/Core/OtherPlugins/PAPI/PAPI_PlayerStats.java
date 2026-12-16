// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.PAPI;

import ia.m.G;
import org.bukkit.entity.Player;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class PAPI_PlayerStats extends PlaceholderExpansion
{
    public boolean canRegister() {
        return true;
    }
    
    public String getAuthor() {
        return "LoneDev";
    }
    
    public String getIdentifier() {
        return "iaplayerstat";
    }
    
    public String getRequiredPlugin() {
        return null;
    }
    
    public String getVersion() {
        return "1.0.1";
    }
    
    public boolean persist() {
        return true;
    }
    
    public String onPlaceholderRequest(final Player player, final String s) {
        return Float.toString(G.k().aV.b(player, s, 0.0f));
    }
}
