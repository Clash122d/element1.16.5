// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import org.bukkit.Location;
import com.sk89q.worldguard.protection.flags.StateFlag;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import com.sk89q.worldguard.protection.flags.Flag;
import com.mewin.WGCustomFlags.WGCustomFlagsPlugin;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.FlyHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusEntityHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("WGCustomFlags")
public class WorldGuardCustomFlagsHook implements PlayerVersusPlayerHook, PlayerVersusEntityHook, FlyHook
{
    protected WorldGuardHook wgHook;
    
    public WorldGuardCustomFlagsHook() {
        this.wgHook = null;
    }
    
    @Override
    public boolean onEnable() {
        try {
            if (MyPetApi.getPluginHookManager().isPluginUsable("WorldGuard")) {
                this.wgHook = MyPetApi.getPluginHookManager().getHook((Class<? extends WorldGuardHook>)WorldGuardHook.class);
                final WGCustomFlagsPlugin wgcfPlugin = MyPetApi.getPluginHookManager().getPluginInstance(WGCustomFlagsPlugin.class).get();
                wgcfPlugin.addCustomFlag((Flag)WorldGuardHook.FLY_FLAG);
                wgcfPlugin.addCustomFlag((Flag)WorldGuardHook.DAMAGE_FLAG);
                wgcfPlugin.addCustomFlag((Flag)WorldGuardHook.DENY_FLAG);
                wgcfPlugin.addCustomFlag((Flag)WorldGuardHook.LEASH_FLAG);
                return true;
            }
        }
        catch (final Throwable t) {}
        return false;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Entity defender) {
        try {
            final Location location = defender.getLocation();
            final StateFlag.State s = this.wgHook.getState(location, null, WorldGuardHook.DAMAGE_FLAG);
            return s == null || s == StateFlag.State.ALLOW;
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            final Location location = defender.getLocation();
            final StateFlag.State s = this.wgHook.getState(location, defender, WorldGuardHook.DAMAGE_FLAG);
            return s == null || s == StateFlag.State.ALLOW;
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    @Override
    public boolean canFly(final Location location) {
        try {
            final StateFlag.State s = this.wgHook.getState(location, null, WorldGuardHook.FLY_FLAG);
            return s == null || s == StateFlag.State.ALLOW;
        }
        catch (final Throwable t) {
            return true;
        }
    }
}
