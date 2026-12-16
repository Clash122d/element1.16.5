// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import org.bukkit.World;
import br.net.fabiozumbi12.PvPDiffTimer.Worlds;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("PvPDiffTimer")
public class PvPDiffTimerHook implements PlayerVersusPlayerHook
{
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            final World w = attacker.getWorld();
            if (!attacker.hasPermission("pvpdifftimer.bypass") && Worlds.isEnabled(w) && !Worlds.isNight(w)) {
                return false;
            }
        }
        catch (final Throwable t) {}
        return true;
    }
}
