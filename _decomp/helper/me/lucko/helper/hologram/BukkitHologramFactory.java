// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.hologram;

import com.google.gson.JsonElement;
import me.lucko.helper.gson.GsonSerializable;
import me.lucko.helper.gson.JsonBuilder;
import com.google.gson.JsonObject;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import me.lucko.helper.terminable.TerminableConsumer;
import me.lucko.helper.Events;
import org.bukkit.event.entity.PigZapEvent;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import me.lucko.helper.text3.Text;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import java.util.Collection;
import java.util.Iterator;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import me.lucko.helper.Helper;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import java.lang.reflect.InvocationTargetException;
import me.lucko.helper.reflect.MinecraftVersions;
import me.lucko.helper.reflect.MinecraftVersion;
import org.bukkit.entity.EntityType;
import java.util.Objects;
import java.util.ArrayList;
import org.bukkit.entity.Pig;
import org.bukkit.entity.Player;
import java.util.function.Consumer;
import me.lucko.helper.terminable.composite.CompositeTerminable;
import org.bukkit.entity.ArmorStand;
import java.lang.reflect.Method;
import java.util.List;
import javax.annotation.Nonnull;
import me.lucko.helper.serialize.Position;

public class BukkitHologramFactory implements HologramFactory
{
    @Nonnull
    @Override
    public Hologram newHologram(@Nonnull final Position position, @Nonnull final List<String> lines) {
        return new BukkitHologram(position, lines);
    }
    
    private static final class BukkitHologram implements Hologram
    {
        private static final Method SET_CAN_TICK;
        private Position position;
        private final List<String> lines;
        private final List<ArmorStand> spawnedEntities;
        private boolean spawned;
        private CompositeTerminable listeners;
        private Consumer<Player> clickCallback;
        private final List<Pig> spawnedPassengers;
        
        BukkitHologram(final Position position, final List<String> lines) {
            this.lines = new ArrayList<String>();
            this.spawnedEntities = new ArrayList<ArmorStand>();
            this.spawned = false;
            this.listeners = null;
            this.clickCallback = null;
            this.spawnedPassengers = new ArrayList<Pig>();
            this.position = Objects.requireNonNull(position, "position");
            this.updateLines(lines);
        }
        
        private Position getNewLinePosition() {
            if (this.spawnedEntities.isEmpty()) {
                return this.position;
            }
            final ArmorStand last = this.spawnedEntities.get(this.spawnedEntities.size() - 1);
            return Position.of(last.getLocation()).subtract(0.0, 0.25, 0.0);
        }
        
        @Override
        public void spawn() {
            final int linesSize = this.lines.size();
            final int spawnedSize = this.spawnedEntities.size();
            if (linesSize < spawnedSize) {
                for (int diff = spawnedSize - linesSize, i = 0; i < diff; ++i) {
                    final ArmorStand as = this.spawnedEntities.remove(this.spawnedEntities.size() - 1);
                    as.remove();
                    if (this.listeners != null) {
                        final Pig pig = this.spawnedPassengers.remove(this.spawnedPassengers.size() - 1);
                        pig.remove();
                    }
                }
            }
            for (int j = 0; j < this.lines.size(); ++j) {
                final String line = this.lines.get(j);
                if (j >= this.spawnedEntities.size()) {
                    final Location loc = this.getNewLinePosition().toLocation();
                    final Chunk chunk = loc.getChunk();
                    if (!chunk.isLoaded()) {
                        chunk.load();
                    }
                    final ReflectiveOperationException e;
                    loc.getWorld().getNearbyEntities(loc, 1.0, 1.0, 1.0).forEach(e -> {
                        if (e.getType() == EntityType.ARMOR_STAND && locationsEqual(e.getLocation(), loc)) {
                            e.remove();
                        }
                        return;
                    });
                    final ArmorStand as2 = (ArmorStand)loc.getWorld().spawn(loc, (Class)ArmorStand.class);
                    as2.setSmall(true);
                    as2.setMarker(true);
                    as2.setArms(false);
                    as2.setBasePlate(false);
                    as2.setGravity(false);
                    as2.setVisible(false);
                    as2.setCustomName(line);
                    as2.setCustomNameVisible(true);
                    if (MinecraftVersion.getRuntimeVersion().isAfterOrEq(MinecraftVersions.v1_9)) {
                        as2.setAI(false);
                        as2.setCollidable(false);
                        as2.setInvulnerable(true);
                    }
                    if (BukkitHologram.SET_CAN_TICK != null) {
                        try {
                            BukkitHologram.SET_CAN_TICK.invoke(as2, false);
                        }
                        catch (final IllegalAccessException | InvocationTargetException e) {
                            e.printStackTrace();
                        }
                    }
                    if (this.listeners != null) {
                        final Pig pig2 = (Pig)as2.getWorld().spawnEntity(as2.getLocation(), EntityType.PIG);
                        pig2.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 0, false, false));
                        pig2.setCustomNameVisible(false);
                        pig2.setSilent(true);
                        pig2.setGravity(false);
                        pig2.setMetadata("nodespawn", (MetadataValue)new FixedMetadataValue((Plugin)Helper.hostPlugin(), (Object)true));
                        if (MinecraftVersion.getRuntimeVersion().isAfterOrEq(MinecraftVersions.v1_9)) {
                            pig2.setAI(false);
                            pig2.setCollidable(false);
                            pig2.setInvulnerable(true);
                        }
                        as2.addPassenger((Entity)pig2);
                        this.spawnedPassengers.add(pig2);
                    }
                    this.spawnedEntities.add(as2);
                }
                else {
                    final ArmorStand as = this.spawnedEntities.get(j);
                    if (as.getCustomName() == null || !as.getCustomName().equals(line)) {
                        as.setCustomName(line);
                    }
                }
            }
            if (this.listeners == null && this.clickCallback != null) {
                this.setClickCallback(this.clickCallback);
            }
            this.spawned = true;
        }
        
        @Override
        public void despawn() {
            this.spawnedEntities.forEach(Entity::remove);
            this.spawnedEntities.clear();
            this.spawned = false;
            if (this.listeners != null) {
                this.listeners.closeAndReportException();
            }
            this.listeners = null;
        }
        
        @Override
        public boolean isSpawned() {
            if (!this.spawned) {
                return false;
            }
            for (final ArmorStand stand : this.spawnedEntities) {
                if (!stand.isValid()) {
                    return false;
                }
            }
            return true;
        }
        
        @Nonnull
        @Override
        public Collection<ArmorStand> getArmorStands() {
            return this.spawnedEntities;
        }
        
        @Nullable
        @Override
        public ArmorStand getArmorStand(final int line) {
            if (line >= this.spawnedEntities.size()) {
                return null;
            }
            return this.spawnedEntities.get(line);
        }
        
        @Override
        public void updatePosition(@Nonnull final Position position) {
            Objects.requireNonNull(position, "position");
            if (this.position.equals(position)) {
                return;
            }
            this.position = position;
            this.despawn();
            this.spawn();
        }
        
        @Override
        public void updateLines(@Nonnull final List<String> lines) {
            Objects.requireNonNull(lines, "lines");
            Preconditions.checkArgument(!lines.isEmpty(), (Object)"lines cannot be empty");
            for (final String line : lines) {
                Preconditions.checkArgument(line != null, (Object)"null line");
            }
            final List<String> ret = lines.stream().map((Function<? super Object, ?>)Text::colorize).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
            if (this.lines.equals(ret)) {
                return;
            }
            this.lines.clear();
            this.lines.addAll(ret);
        }
        
        @Override
        public void setClickCallback(@Nullable final Consumer<Player> clickCallback) {
            if (clickCallback == null) {
                if (this.listeners != null) {
                    this.listeners.closeAndReportException();
                }
                this.clickCallback = null;
                this.listeners = null;
                return;
            }
            this.clickCallback = clickCallback;
            if (this.listeners == null) {
                (this.listeners = CompositeTerminable.create()).bind(() -> {
                    this.spawnedPassengers.forEach(Entity::remove);
                    this.spawnedPassengers.clear();
                    return;
                });
                this.spawnedPassengers.forEach(Entity::remove);
                this.spawnedPassengers.clear();
                for (final ArmorStand as : this.spawnedEntities) {
                    final Pig pig = (Pig)as.getWorld().spawnEntity(as.getLocation(), EntityType.PIG);
                    pig.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 0, false, false));
                    pig.setCustomNameVisible(false);
                    pig.setSilent(true);
                    pig.setGravity(false);
                    pig.setMetadata("nodespawn", (MetadataValue)new FixedMetadataValue((Plugin)Helper.hostPlugin(), (Object)true));
                    if (MinecraftVersion.getRuntimeVersion().isAfterOrEq(MinecraftVersions.v1_9)) {
                        pig.setAI(false);
                        pig.setCollidable(false);
                        pig.setInvulnerable(true);
                    }
                    as.addPassenger((Entity)pig);
                }
                Events.subscribe(PigZapEvent.class).handler(e -> {
                    this.spawnedPassengers.iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final Pig spawned = iterator2.next();
                        if (spawned.equals(e.getEntity())) {
                            e.setCancelled(true);
                        }
                    }
                    return;
                }).bindWith(this.listeners);
                Events.subscribe(PlayerInteractEntityEvent.class).filter(e -> e.getRightClicked() instanceof Pig).handler(e -> {
                    final Player p = e.getPlayer();
                    final Pig pig2 = (Pig)e.getRightClicked();
                    this.spawnedPassengers.iterator();
                    final Iterator iterator3;
                    while (iterator3.hasNext()) {
                        final Pig spawned2 = iterator3.next();
                        if (spawned2.equals(pig2)) {
                            e.setCancelled(true);
                            this.clickCallback.accept(p);
                        }
                    }
                    return;
                }).bindWith(this.listeners);
                Events.subscribe(EntityDamageByEntityEvent.class).filter(e -> e.getEntity() instanceof Pig).filter(e -> e.getDamager() instanceof Player).handler(e -> {
                    final Player p2 = (Player)e.getDamager();
                    final Pig pig3 = (Pig)e.getEntity();
                    this.spawnedPassengers.iterator();
                    final Iterator iterator4;
                    while (iterator4.hasNext()) {
                        final Pig spawned3 = iterator4.next();
                        if (spawned3.equals(pig3)) {
                            e.setCancelled(true);
                            this.clickCallback.accept(p2);
                        }
                    }
                }).bindWith(this.listeners);
            }
        }
        
        @Override
        public void close() {
            this.despawn();
        }
        
        @Override
        public boolean isClosed() {
            return !this.spawned;
        }
        
        @Nonnull
        public JsonObject serialize() {
            return JsonBuilder.object().add("position", this.position).add("lines", (JsonElement)JsonBuilder.array().addStrings(this.lines).build()).build();
        }
        
        private static boolean locationsEqual(final Location l1, final Location l2) {
            return Double.doubleToLongBits(l1.getX()) == Double.doubleToLongBits(l2.getX()) && Double.doubleToLongBits(l1.getY()) == Double.doubleToLongBits(l2.getY()) && Double.doubleToLongBits(l1.getZ()) == Double.doubleToLongBits(l2.getZ());
        }
        
        static {
            Method setCanTick = null;
            try {
                setCanTick = ArmorStand.class.getMethod("setCanTick", Boolean.TYPE);
            }
            catch (final NoSuchMethodException ex) {}
            SET_CAN_TICK = setCanTick;
        }
    }
}
