// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils;

import org.bukkit.entity.Entity;
import org.bukkit.Effect;
import com.google.common.base.Preconditions;
import org.bukkit.Particle;
import org.bukkit.block.Block;
import org.bukkit.Material;
import org.bukkit.Sound;
import java.util.Arrays;
import com.google.common.collect.ImmutableList;
import org.bukkit.OfflinePlayer;
import me.lucko.helper.text.Text;
import org.bukkit.command.CommandSender;
import org.bukkit.Location;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.stream.Stream;
import org.bukkit.Bukkit;
import java.util.Collection;
import java.util.Optional;
import javax.annotation.Nullable;
import me.lucko.helper.Helper;
import org.bukkit.entity.Player;
import java.util.UUID;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public final class Players
{
    @Nullable
    public static Player getNullable(final UUID uuid) {
        return Helper.server().getPlayer(uuid);
    }
    
    public static Optional<Player> get(final UUID uuid) {
        return Optional.ofNullable(getNullable(uuid));
    }
    
    @Nullable
    public static Player getNullable(final String username) {
        return Helper.server().getPlayerExact(username);
    }
    
    public static Optional<Player> get(final String username) {
        return Optional.ofNullable(getNullable(username));
    }
    
    public static Collection<Player> all() {
        return Bukkit.getOnlinePlayers();
    }
    
    public static Stream<Player> stream() {
        return all().stream();
    }
    
    public static void forEach(final Consumer<Player> consumer) {
        all().forEach(consumer);
    }
    
    public static void forEachIfPlayer(final Iterable<Object> objects, final Consumer<Player> consumer) {
        for (final Object o : objects) {
            if (o instanceof Player) {
                consumer.accept((Player)o);
            }
        }
    }
    
    public static Stream<Player> streamInRange(final Location center, final double radius) {
        return center.getWorld().getNearbyEntities(center, radius, radius, radius).stream().filter(e -> e instanceof Player).map(e -> (Player)e);
    }
    
    public static void forEachInRange(final Location center, final double radius, final Consumer<Player> consumer) {
        streamInRange(center, radius).forEach(consumer);
    }
    
    public static void msg(final CommandSender sender, final String... msgs) {
        for (final String s : msgs) {
            sender.sendMessage(Text.colorize(s));
        }
    }
    
    @Nullable
    public static OfflinePlayer getOfflineNullable(final UUID uuid) {
        return Helper.server().getOfflinePlayer(uuid);
    }
    
    public static Optional<OfflinePlayer> getOffline(final UUID uuid) {
        return Optional.ofNullable(getOfflineNullable(uuid));
    }
    
    @Nullable
    public static OfflinePlayer getOfflineNullable(final String username) {
        return Helper.server().getOfflinePlayer(username);
    }
    
    public static Optional<OfflinePlayer> getOffline(final String username) {
        return Optional.ofNullable(getOfflineNullable(username));
    }
    
    public static Collection<OfflinePlayer> allOffline() {
        return (Collection<OfflinePlayer>)ImmutableList.copyOf((Object[])Bukkit.getOfflinePlayers());
    }
    
    public static Stream<OfflinePlayer> streamOffline() {
        return Arrays.stream(Bukkit.getOfflinePlayers());
    }
    
    public static void forEachOffline(final Consumer<OfflinePlayer> consumer) {
        for (final OfflinePlayer player : Bukkit.getOfflinePlayers()) {
            consumer.accept(player);
        }
    }
    
    public static void playSound(final Player player, final Sound sound) {
        player.playSound(player.getLocation(), sound, 1.0f, 1.0f);
    }
    
    public static void playSound(final Player player, final Location location, final Sound sound) {
        player.playSound(location, sound, 1.0f, 1.0f);
    }
    
    public static void playSound(final Location location, final Sound sound) {
        location.getWorld().playSound(location, sound, 1.0f, 1.0f);
    }
    
    public static void sendBlockChange(final Player player, final Location loc, final Material type, final int data) {
        player.sendBlockChange(loc, type, (byte)data);
    }
    
    public static void sendBlockChange(final Player player, final Block block, final Material type, final int data) {
        sendBlockChange(player, block.getLocation(), type, data);
    }
    
    public static void sendBlockChange(final Player player, final Location loc, final Material type) {
        sendBlockChange(player, loc, type, 0);
    }
    
    public static void sendBlockChange(final Player player, final Block block, final Material type) {
        sendBlockChange(player, block, type, 0);
    }
    
    public static void spawnParticle(final Player player, final Location location, final Particle particle) {
        player.spawnParticle(particle, location, 1);
    }
    
    public static void spawnParticle(final Location location, final Particle particle) {
        location.getWorld().spawnParticle(particle, location, 1);
    }
    
    public static void spawnParticle(final Player player, final Location location, final Particle particle, final int amount) {
        Preconditions.checkArgument(amount > 0, (Object)"amount > 0");
        player.spawnParticle(particle, location, amount);
    }
    
    public static void spawnParticle(final Location location, final Particle particle, final int amount) {
        Preconditions.checkArgument(amount > 0, (Object)"amount > 0");
        location.getWorld().spawnParticle(particle, location, amount);
    }
    
    public static void spawnParticleOffset(final Player player, final Location location, final Particle particle, final double offset) {
        player.spawnParticle(particle, location, 1, offset, offset, offset);
    }
    
    public static void spawnParticleOffset(final Location location, final Particle particle, final double offset) {
        location.getWorld().spawnParticle(particle, location, 1, offset, offset, offset);
    }
    
    public static void spawnParticleOffset(final Player player, final Location location, final Particle particle, final int amount, final double offset) {
        Preconditions.checkArgument(amount > 0, (Object)"amount > 0");
        player.spawnParticle(particle, location, amount, offset, offset, offset);
    }
    
    public static void spawnParticleOffset(final Location location, final Particle particle, final int amount, final double offset) {
        Preconditions.checkArgument(amount > 0, (Object)"amount > 0");
        location.getWorld().spawnParticle(particle, location, amount, offset, offset, offset);
    }
    
    public static void spawnEffect(final Player player, final Location location, final Effect effect) {
        player.playEffect(location, effect, (Object)null);
    }
    
    public static void spawnEffect(final Location location, final Effect effect) {
        location.getWorld().playEffect(location, effect, (Object)null);
    }
    
    public static void spawnEffect(final Player player, final Location location, final Effect effect, final int amount) {
        Preconditions.checkArgument(amount > 0, (Object)"amount > 0");
        for (int i = 0; i < amount; ++i) {
            player.playEffect(location, effect, (Object)null);
        }
    }
    
    public static void spawnEffect(final Location location, final Effect effect, final int amount) {
        Preconditions.checkArgument(amount > 0, (Object)"amount > 0");
        for (int i = 0; i < amount; ++i) {
            location.getWorld().playEffect(location, effect, (Object)null);
        }
    }
    
    public static void resetWalkSpeed(final Player player) {
        player.setWalkSpeed(0.2f);
    }
    
    public static void resetFlySpeed(final Player player) {
        player.setFlySpeed(0.1f);
    }
    
    private Players() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
