// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import java.util.Iterator;
import org.bukkit.Bukkit;
import java.util.UUID;
import java.util.ArrayList;
import java.util.List;
import com.ancientshores.Ancient.Guild.AncientGuild;
import com.ancientshores.Ancient.Party.AncientParty;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PartyHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("Ancient")
public class AncientHook implements PlayerVersusPlayerHook, PartyHook
{
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            final AncientParty party = AncientParty.getPlayersParty(attacker.getUniqueId());
            if (party != null && !party.isFriendlyFireEnabled() && party.containsUUID(defender.getUniqueId())) {
                return false;
            }
            final AncientGuild guild = AncientGuild.getPlayersGuild(attacker.getUniqueId());
            if (guild != null && !guild.friendlyFire && guild == AncientGuild.getPlayersGuild(defender.getUniqueId())) {
                return false;
            }
        }
        catch (final Throwable t) {}
        return true;
    }
    
    @Override
    public boolean isInParty(final Player player) {
        try {
            return AncientParty.getPlayersParty(player.getUniqueId()) != null;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    @Override
    public List<Player> getPartyMembers(final Player player) {
        try {
            final AncientParty party = AncientParty.getPlayersParty(player.getUniqueId());
            if (party != null) {
                final List<Player> members = new ArrayList<Player>();
                for (final UUID memberUUID : party.getMembers()) {
                    final Player member = Bukkit.getPlayer(memberUUID);
                    if (member.isOnline()) {
                        members.add(member);
                    }
                }
                return members;
            }
        }
        catch (final Exception ex) {}
        return null;
    }
}
