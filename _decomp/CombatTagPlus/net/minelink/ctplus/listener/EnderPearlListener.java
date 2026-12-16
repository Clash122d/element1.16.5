// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.projectiles.ProjectileSource;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationFormats;
import java.time.temporal.TemporalUnit;
import java.time.temporal.ChronoUnit;
import org.bukkit.entity.Player;
import org.bukkit.entity.EntityType;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.ChatColor;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationSerializer;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import org.bukkit.plugin.Plugin;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2LongMap;
import java.time.Duration;
import net.minelink.ctplus.TagManager;
import org.bukkit.event.Listener;

public class EnderPearlListener implements Listener
{
    private final TagManager tag;
    private final Duration cooldownDuration;
    private final String cooldownMessage;
    private final Object2LongMap<UUID> lastUsages;
    
    public EnderPearlListener(final Plugin plugin, final TagManager tag) {
        this.lastUsages = (Object2LongMap<UUID>)FastMap.newObject2LongMap();
        try {
            this.tag = tag;
            this.cooldownDuration = DurationSerializer.deserialize(plugin.getConfig().getString("ender-pearl.cooldown"));
            this.cooldownMessage = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("ender-pearl.message"));
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onProjectileLaunch(final ProjectileLaunchEvent event) {
        if (event.getEntityType() != EntityType.ENDER_PEARL) {
            return;
        }
        final ProjectileSource shooter = event.getEntity().getShooter();
        if (!(shooter instanceof Player)) {
            return;
        }
        final Player player = (Player)shooter;
        if (!this.tag.isTagged(player.getUniqueId())) {
            return;
        }
        final long lastUsage = this.lastUsages.getOrDefault((Object)player.getUniqueId(), 0L);
        final long now = System.currentTimeMillis();
        final long timePassed = now - lastUsage;
        if (timePassed < this.cooldownDuration.toMillis()) {
            final Duration remainingTime = this.cooldownDuration.minusMillis(timePassed).plusSeconds(1L).truncatedTo(ChronoUnit.SECONDS);
            player.sendMessage(this.cooldownMessage.replace("{time}", DurationSerializer.serialize(remainingTime, DurationFormats.mediumLengthRussian())));
            event.setCancelled(true);
            return;
        }
        this.lastUsages.put((Object)player.getUniqueId(), now);
    }
}
