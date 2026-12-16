// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.witherlimit;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import org.bukkit.ChatColor;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Optional;
import org.bukkit.entity.LivingEntity;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import java.util.Comparator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.entity.EntityType;
import org.bukkit.event.entity.EntitySpawnEvent;
import com.comphenix.protocol.events.PacketListener;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.ProtocolLibrary;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin implements Listener
{
    public void onEnable() {
        this.saveDefaultConfig();
        this.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this);
        ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new PacketAdapter(this, ListenerPriority.HIGHEST, new PacketType[] { PacketType.Play.Server.WORLD_EVENT }) {
            public void onPacketSending(final PacketEvent event) {
                final PacketContainer packetContainer = event.getPacket();
                if ((int)packetContainer.getIntegers().read(0) == 1023) {
                    packetContainer.getBooleans().write(0, (Object)false);
                }
            }
        });
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onEntitySpawn(final EntitySpawnEvent event) {
        final Entity entity = event.getEntity();
        if (entity.getType() != EntityType.WITHER) {
            return;
        }
        final World world = event.getLocation().getWorld();
        final String worldName = world.getName();
        if (!this.getConfig().isSet("limit." + worldName)) {
            return;
        }
        NBT.modify(entity, nbt -> nbt.setLong("spawn_date", Long.valueOf(System.currentTimeMillis())));
        final int limit = this.getConfig().getInt("limit." + worldName);
        final Set<LivingEntity> withers = (Set<LivingEntity>)world.getLivingEntities().stream().filter(livingEntity -> livingEntity.getType() == EntityType.WITHER).collect(Collectors.toSet());
        while (withers.size() + 1 >= limit) {
            final Optional<LivingEntity> oldestWither = withers.stream().min(Comparator.comparingLong(livingEntity -> (long)NBT.get(entity, readableNBT -> readableNBT.getLong("spawn_date"))));
            oldestWither.ifPresent(wither -> {
                wither.remove();
                this.getSLF4JLogger().warn("Removed wither " + String.valueOf(wither.getLocation()));
                withers.remove(wither);
            });
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerBucketEmpty(final PlayerBucketEmptyEvent event) {
        if (!this.getConfig().getBoolean("bucket.enabled")) {
            return;
        }
        if (new Area(this.getConfig().getInt("bucket.x.min"), this.getConfig().getInt("bucket.x.max"), this.getConfig().getInt("bucket.y.min"), this.getConfig().getInt("bucket.y.max"), this.getConfig().getInt("bucket.z.min"), this.getConfig().getInt("bucket.z.max"), this.getServer().getWorld(this.getConfig().getString("bucket.world"))).contains(event.getBlockClicked().getLocation())) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(ChatColor.translateAlternateColorCodes('&', this.getConfig().getString("bucket.message")));
        }
    }
}
