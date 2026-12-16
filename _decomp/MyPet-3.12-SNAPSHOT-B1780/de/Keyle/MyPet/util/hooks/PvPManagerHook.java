// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import de.Keyle.MyPet.api.player.MyPetPlayer;
import me.NoChance.PvPManager.PvPlayer;
import org.bukkit.entity.Player;
import org.bukkit.configuration.ConfigurationSection;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.AllowedHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("PvPManager")
public class PvPManagerHook implements PlayerVersusPlayerHook, AllowedHook
{
    public static boolean PREVENT_DAMAGE_IN_COMBAT;
    public static boolean DESPAWN_PETS_IN_COMBAT;
    public static boolean RESPECT_PVP_RULES;
    
    @Override
    public boolean onEnable() {
        return PvPManagerHook.DESPAWN_PETS_IN_COMBAT || PvPManagerHook.RESPECT_PVP_RULES || PvPManagerHook.PREVENT_DAMAGE_IN_COMBAT;
    }
    
    @Override
    public void loadConfig(final ConfigurationSection config) {
        config.addDefault("Respect-PvP-Rules", (Object)PvPManagerHook.RESPECT_PVP_RULES);
        config.addDefault("Despawn-Pets-In-Combat", (Object)PvPManagerHook.DESPAWN_PETS_IN_COMBAT);
        config.addDefault("Prevent-Damage-In-Combat", (Object)PvPManagerHook.PREVENT_DAMAGE_IN_COMBAT);
        PvPManagerHook.DESPAWN_PETS_IN_COMBAT = config.getBoolean("Despawn-Pets-In-Combat", false);
        PvPManagerHook.RESPECT_PVP_RULES = config.getBoolean("Respect-PvP-Rules", true);
        PvPManagerHook.PREVENT_DAMAGE_IN_COMBAT = config.getBoolean("Prevent-Damage-In-Combat", false);
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            final PvPlayer pvpAttacker = PvPlayer.get(attacker);
            final PvPlayer pvpDefender = PvPlayer.get(defender);
            if (PvPManagerHook.RESPECT_PVP_RULES) {
                if (pvpAttacker.hasOverride()) {
                    return true;
                }
                if (pvpDefender.hasRespawnProtection() || pvpAttacker.hasRespawnProtection()) {
                    return false;
                }
                if (pvpDefender.isNewbie() || pvpAttacker.isNewbie()) {
                    return false;
                }
                if (!pvpDefender.hasPvPEnabled() || !pvpAttacker.hasPvPEnabled()) {
                    return false;
                }
            }
            return !PvPManagerHook.PREVENT_DAMAGE_IN_COMBAT || !pvpDefender.isInCombat();
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    @Override
    public boolean isPetAllowed(final MyPetPlayer owner) {
        if (PvPManagerHook.DESPAWN_PETS_IN_COMBAT) {
            try {
                final Player player = owner.getPlayer();
                final PvPlayer pvpPlayer = PvPlayer.get(player);
                return !pvpPlayer.isInCombat();
            }
            catch (final Throwable t) {}
        }
        return true;
    }
    
    static {
        PvPManagerHook.PREVENT_DAMAGE_IN_COMBAT = false;
        PvPManagerHook.DESPAWN_PETS_IN_COMBAT = false;
        PvPManagerHook.RESPECT_PVP_RULES = true;
    }
}
