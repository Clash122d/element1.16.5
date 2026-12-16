// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import com.bekvon.bukkit.residence.containers.Flags;
import org.bukkit.entity.Player;
import com.bekvon.bukkit.residence.protection.FlagPermissions;
import de.Keyle.MyPet.MyPetApi;
import com.bekvon.bukkit.residence.Residence;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.MountInsideHook;
import de.Keyle.MyPet.api.util.hooks.types.FlyHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusEntityHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("Residence")
public class ResidenceHook implements PlayerVersusPlayerHook, PlayerVersusEntityHook, FlyHook, MountInsideHook
{
    Residence residence;
    
    @Override
    public boolean onEnable() {
        if (MyPetApi.getPluginHookManager().getConfig().getConfig().getBoolean("Residence.Enabled")) {
            this.residence = MyPetApi.getPluginHookManager().getPluginInstance(Residence.class).get();
            FlagPermissions.addFlag("mypet-fly");
            FlagPermissions.addFlag("mypet-damage");
            return true;
        }
        return false;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            final FlagPermissions flagPermissions = this.residence.getPermsByLoc(defender.getLocation());
            return flagPermissions.has(Flags.pvp, true) && flagPermissions.has("mypet-damage", true);
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    @Override
    public boolean canFly(final Location location) {
        try {
            final FlagPermissions flagPermissions = this.residence.getPermsByLoc(location);
            return flagPermissions.has("mypet-fly", true);
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Entity defender) {
        try {
            final FlagPermissions flagPermissions = this.residence.getPermsByLoc(defender.getLocation());
            return flagPermissions.has("mypet-damage", true);
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    @Override
    public boolean playerCanMount(final MyPetPlayer player, final Entity pet) {
        try {
            final FlagPermissions flagPermissions = this.residence.getPermsByLoc(pet.getLocation());
            return flagPermissions.has("riding", true);
        }
        catch (final Throwable t) {
            return false;
        }
    }
}
