// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.hooks;

import de.Keyle.MyPet.api.util.hooks.types.EconomyHook;
import java.util.List;
import org.bukkit.Location;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public abstract class HookHelper
{
    public abstract boolean canHurt(final Player p0, final Player p1, final boolean p2);
    
    public abstract boolean canHurt(final Player p0, final Player p1);
    
    public abstract boolean canHurt(final Player p0, final Entity p1);
    
    public abstract boolean isPetAllowed(final MyPetPlayer p0);
    
    public abstract boolean canMyPetFlyAt(final Location p0);
    
    public abstract boolean isInParty(final Player p0);
    
    public abstract List<Player> getPartyMembers(final Player p0);
    
    public abstract boolean isVanished(final Player p0);
    
    public abstract EconomyHook getEconomy();
    
    public abstract boolean isEconomyEnabled();
}
