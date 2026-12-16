// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.hooks.types;

import java.util.List;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

public interface PartyHook extends PluginHook
{
    boolean isInParty(final Player p0);
    
    List<Player> getPartyMembers(final Player p0);
}
