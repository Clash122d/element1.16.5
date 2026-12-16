// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import org.bukkit.entity.Ageable;
import net.sacredlabyrinth.Phaed.PreciousStones.field.FieldFlag;
import net.sacredlabyrinth.Phaed.PreciousStones.PreciousStones;
import org.bukkit.entity.Villager;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusEntityHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("PreciousStones")
public class PreciousStonesHook implements PlayerVersusPlayerHook, PlayerVersusEntityHook
{
    @Override
    public boolean canHurt(final Player attacker, final Entity defender) {
        try {
            if (defender instanceof Villager) {
                return !PreciousStones.API().flagAppliesToPlayer(attacker, FieldFlag.PROTECT_VILLAGERS, defender.getLocation());
            }
            if (defender instanceof Ageable) {
                return !PreciousStones.API().flagAppliesToPlayer(attacker, FieldFlag.PROTECT_ANIMALS, defender.getLocation());
            }
            return !PreciousStones.API().flagAppliesToPlayer(attacker, FieldFlag.PROTECT_MOBS, defender.getLocation());
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            return !PreciousStones.API().flagAppliesToPlayer(defender, FieldFlag.PREVENT_PVP, defender.getLocation());
        }
        catch (final Throwable t) {
            return true;
        }
    }
}
