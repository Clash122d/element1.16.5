// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.plugin;

import me.lucko.helper.bossbar.BukkitBossBarFactory;
import org.bukkit.plugin.ServicePriority;
import me.lucko.helper.bossbar.BossBarFactory;
import me.lucko.helper.bossbar.ViaBossBarFactory;
import me.lucko.helper.npc.NpcFactory;
import me.lucko.helper.npc.CitizensNpcFactory;
import me.lucko.helper.hologram.individual.IndividualHologramFactory;
import me.lucko.helper.hologram.individual.PacketIndividualHologramFactory;
import me.lucko.helper.signprompt.SignPromptFactory;
import me.lucko.helper.signprompt.PacketSignPromptFactory;
import me.lucko.helper.scoreboard.ScoreboardProvider;
import me.lucko.helper.scoreboard.PacketScoreboardProvider;
import me.lucko.helper.messaging.bungee.BungeeCordImpl;
import me.lucko.helper.messaging.bungee.BungeeCord;
import me.lucko.helper.hologram.BukkitHologramFactory;
import me.lucko.helper.hologram.HologramFactory;

final class HelperServices
{
    private HelperServices() {
    }
    
    static void setup(final ExtendedJavaPlugin plugin) {
        plugin.provideService((Class<BukkitHologramFactory>)HologramFactory.class, new BukkitHologramFactory());
        plugin.provideService((Class<BungeeCordImpl>)BungeeCord.class, new BungeeCordImpl(plugin));
        if (plugin.isPluginPresent("ProtocolLib")) {
            final PacketScoreboardProvider scoreboardProvider = new PacketScoreboardProvider(plugin);
            plugin.provideService(ScoreboardProvider.class, scoreboardProvider);
            plugin.provideService(PacketScoreboardProvider.class, scoreboardProvider);
            final SignPromptFactory signPromptFactory = new PacketSignPromptFactory();
            plugin.provideService(SignPromptFactory.class, signPromptFactory);
            try {
                final IndividualHologramFactory hologramFactory = new PacketIndividualHologramFactory();
                plugin.provideService(IndividualHologramFactory.class, hologramFactory);
            }
            catch (final Throwable t) {}
        }
        if (plugin.isPluginPresent("Citizens")) {
            final CitizensNpcFactory npcManager = plugin.bind(new CitizensNpcFactory());
            plugin.provideService(NpcFactory.class, npcManager);
            plugin.provideService(CitizensNpcFactory.class, npcManager);
        }
        if (plugin.isPluginPresent("ViaVersion")) {
            final BossBarFactory bossBarFactory = new ViaBossBarFactory();
            plugin.provideService(BossBarFactory.class, bossBarFactory, ServicePriority.High);
        }
        else if (classExists("org.bukkit.boss.BossBar")) {
            final BossBarFactory bossBarFactory = new BukkitBossBarFactory(plugin.getServer());
            plugin.provideService(BossBarFactory.class, bossBarFactory);
        }
    }
    
    private static boolean classExists(final String clazz) {
        try {
            Class.forName(clazz);
            return true;
        }
        catch (final ClassNotFoundException e) {
            return false;
        }
    }
}
