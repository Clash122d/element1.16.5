// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import org.kingdoms.constants.land.Land;
import org.kingdoms.constants.player.KingdomPlayer;
import org.kingdoms.main.Kingdoms;
import org.kingdoms.manager.game.GameManagement;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("Kingdoms")
public class KingdomsHook implements PlayerVersusPlayerHook
{
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            final KingdomPlayer attacked = GameManagement.getPlayerManager().getSession(attacker);
            if (attacked == null) {
                return true;
            }
            if (attacked.isAdminMode()) {
                return true;
            }
            if (attacked.getKingdom() == null) {
                return true;
            }
            final KingdomPlayer damaged = GameManagement.getPlayerManager().getSession(defender);
            if (Kingdoms.config.freePvPInWarZone) {
                final Land att = GameManagement.getLandManager().getOrLoadLand(damaged.getLoc());
                if (att.getOwner() != null && att.getOwner().equals("WarZone")) {
                    return true;
                }
            }
            return damaged.getKingdom() == null || !attacked.getKingdom().isAllianceWith(damaged.getKingdom());
        }
        catch (final Throwable t) {
            return true;
        }
    }
}
