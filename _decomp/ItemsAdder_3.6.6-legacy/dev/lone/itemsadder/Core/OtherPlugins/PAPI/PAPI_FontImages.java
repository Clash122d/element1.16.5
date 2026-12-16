// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.PAPI;

import ia.m.aS;
import ia.m.G;
import org.bukkit.entity.Player;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class PAPI_FontImages extends PlaceholderExpansion
{
    public boolean canRegister() {
        return true;
    }
    
    public String getAuthor() {
        return "LoneDev";
    }
    
    public String getIdentifier() {
        return "img";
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
        if (s.startsWith("offset_")) {
            return G.k().aT.ao(s);
        }
        final aS am = G.k().aT.am(s);
        if (am == null) {
            return s + "_NOT_FOUND";
        }
        return am.r(true);
    }
}
