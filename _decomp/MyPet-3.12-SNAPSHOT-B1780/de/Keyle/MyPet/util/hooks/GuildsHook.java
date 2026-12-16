// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import me.glaremasters.guilds.guild.GuildMember;
import me.glaremasters.guilds.Guilds;
import java.util.UUID;
import me.glaremasters.guilds.guild.Guild;
import me.glaremasters.guilds.utils.ConfigUtils;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("Guilds")
public class GuildsHook implements PlayerVersusPlayerHook
{
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            final Guild playerGuild = this.getGuild(defender.getUniqueId());
            final Guild damagerGuild = this.getGuild(attacker.getUniqueId());
            if (playerGuild == null || damagerGuild == null) {
                return true;
            }
            if (!ConfigUtils.getBoolean("allow-guild-damage") && playerGuild.equals(damagerGuild)) {
                return false;
            }
            if (!ConfigUtils.getBoolean("allow-ally-damage") && this.areAllies(playerGuild, damagerGuild)) {
                return false;
            }
        }
        catch (final Throwable t) {}
        return true;
    }
    
    protected boolean areAllies(final Guild guild1, final Guild guild2) {
        return guild1.getAllies().contains(guild2.getName());
    }
    
    protected Guild getGuild(final UUID uuid) {
        return Guilds.getGuilds().getGuildHandler().getGuilds().values().stream().filter(guild -> guild.getMembers().stream().anyMatch(member -> member.getUniqueId().equals(uuid))).findFirst().orElse(null);
    }
}
