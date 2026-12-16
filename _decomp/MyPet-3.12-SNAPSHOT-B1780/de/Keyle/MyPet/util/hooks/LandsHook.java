// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import me.angeschossen.lands.api.land.Land;
import me.angeschossen.lands.api.role.enums.RoleSetting;
import org.bukkit.entity.Animals;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import me.angeschossen.lands.api.integration.LandsIntegration;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusEntityHook;

@PluginHookName("Lands")
public class LandsHook implements PlayerVersusEntityHook, PlayerVersusPlayerHook
{
    private LandsIntegration landsAddon;
    private String key;
    
    @Override
    public boolean onEnable() {
        this.landsAddon = new LandsIntegration((Plugin)MyPetApi.getPlugin(), false);
        this.key = this.landsAddon.initialize();
        return this.key != null;
    }
    
    @Override
    public void onDisable() {
        this.landsAddon.disable(this.key);
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Entity defender) {
        if (!(defender instanceof Animals)) {
            return true;
        }
        try {
            final Land land = this.landsAddon.getLand(defender.getLocation());
            return land == null || land.canSetting(attacker.getUniqueId(), RoleSetting.ATTACK_ANIMAL);
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            final Land land = this.landsAddon.getLand(defender.getLocation());
            return land == null || land.canSetting(attacker.getUniqueId(), RoleSetting.ATTACK_PLAYER);
        }
        catch (final Throwable t) {
            return true;
        }
    }
}
