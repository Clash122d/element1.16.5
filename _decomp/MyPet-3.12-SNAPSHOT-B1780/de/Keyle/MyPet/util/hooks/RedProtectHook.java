// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import br.net.fabiozumbi12.RedProtect.Bukkit.RedProtect;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("RedProtect")
public class RedProtectHook implements PlayerVersusPlayerHook
{
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            return RedProtect.get().getAPI().getRegion(defender.getLocation()).canPVP(attacker, defender);
        }
        catch (final Throwable t) {
            return true;
        }
    }
}
