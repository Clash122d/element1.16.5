// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import net.brcdev.gangs.gang.Gang;
import net.brcdev.gangs.config.Settings;
import java.util.Objects;
import net.brcdev.gangs.GangsPlusApi;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.MyPetApi;
import net.brcdev.gangs.GangsPlugin;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("GangsPlus")
public class GangsPlusHook implements PlayerVersusPlayerHook
{
    GangsPlugin plugin;
    
    @Override
    public boolean onEnable() {
        this.plugin = MyPetApi.getPluginHookManager().getPluginInstance(GangsPlugin.class).get();
        return true;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            if (!GangsPlusApi.isInGang(attacker) || !GangsPlusApi.isInGang(defender)) {
                return true;
            }
            final Gang attackerGang = GangsPlusApi.getPlayersGang(attacker);
            final Gang defenderGang = GangsPlusApi.getPlayersGang(defender);
            if (Objects.equals(attackerGang, defenderGang)) {
                if (Settings.friendlyFire && !Settings.disableFriendlyFireInWorlds.contains(defender.getWorld().getName()) && (!Settings.friendlyFireTogglableByLeader || attackerGang.isFriendlyFire())) {
                    return true;
                }
            }
            else if (!attackerGang.isAlly(defenderGang)) {
                if (!Settings.enableModuleAlliances || Settings.alliancesAllowPvp) {
                    return true;
                }
                if (this.plugin.fightManager.areFighting(attackerGang, defenderGang)) {
                    return true;
                }
            }
            else {
                if (!Settings.enableModuleAlliances || Settings.alliancesAllowPvp) {
                    return true;
                }
                if (this.plugin.fightManager.areFighting(attackerGang, defenderGang)) {
                    return true;
                }
            }
            return false;
        }
        catch (final Throwable t) {
            return true;
        }
    }
}
