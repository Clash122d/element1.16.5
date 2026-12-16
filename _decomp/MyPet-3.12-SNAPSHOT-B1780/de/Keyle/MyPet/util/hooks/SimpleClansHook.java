// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import net.sacredlabyrinth.phaed.simpleclans.Clan;
import net.sacredlabyrinth.phaed.simpleclans.ClanPlayer;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.MyPetApi;
import net.sacredlabyrinth.phaed.simpleclans.SimpleClans;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("SimpleClans")
public class SimpleClansHook implements PlayerVersusPlayerHook
{
    SimpleClans simpleClans;
    
    @Override
    public boolean onEnable() {
        this.simpleClans = MyPetApi.getPluginHookManager().getPluginInstance(SimpleClans.class).get();
        return true;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            if (this.simpleClans.getSettingsManager().isBlacklistedWorld(defender.getLocation().getWorld().getName())) {
                return true;
            }
            final ClanPlayer acp = this.simpleClans.getClanManager().getClanPlayer(attacker);
            final ClanPlayer vcp = this.simpleClans.getClanManager().getClanPlayer(defender);
            final Clan vclan = (vcp == null) ? null : vcp.getClan();
            final Clan aclan = (acp == null) ? null : acp.getClan();
            if (this.simpleClans.getSettingsManager().isPvpOnlywhileInWar()) {
                if (aclan == null || vclan == null) {
                    return false;
                }
                if (this.simpleClans.getPermissionsManager().has(defender, "simpleclans.mod.nopvpinwar")) {
                    return false;
                }
                if (!aclan.isWarring(vclan)) {
                    return false;
                }
            }
            if (vclan != null) {
                if (aclan != null) {
                    if (vcp.isFriendlyFire()) {
                        return true;
                    }
                    if (vclan.isFriendlyFire()) {
                        return true;
                    }
                    if (this.simpleClans.getSettingsManager().isGlobalff()) {
                        return true;
                    }
                    if (vclan.equals((Object)aclan)) {
                        return false;
                    }
                    if (vclan.isAlly(aclan.getTag())) {
                        return false;
                    }
                }
                else if (this.simpleClans.getSettingsManager().getSafeCivilians()) {
                    return false;
                }
            }
            else if (this.simpleClans.getSettingsManager().getSafeCivilians()) {
                return false;
            }
        }
        catch (final Throwable t) {}
        return true;
    }
}
