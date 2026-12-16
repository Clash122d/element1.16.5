// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.hologram.individual;

import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.wrappers.WrappedChatComponent;
import java.util.Optional;
import me.lucko.helper.text3.Text;
import com.comphenix.protocol.events.ListenerPriority;
import me.lucko.helper.terminable.TerminableConsumer;
import me.lucko.helper.Events;
import org.bukkit.event.player.PlayerQuitEvent;
import me.lucko.helper.protocol.Protocol;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.PacketType;
import com.google.common.collect.ImmutableSet;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import java.util.Iterator;
import org.bukkit.Chunk;
import org.bukkit.Location;
import me.lucko.helper.reflect.MinecraftVersions;
import me.lucko.helper.reflect.MinecraftVersion;
import me.lucko.helper.utils.entityspawner.EntitySpawner;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Objects;
import java.util.Collections;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.function.Consumer;
import me.lucko.helper.terminable.composite.CompositeTerminable;
import org.bukkit.entity.Player;
import java.util.Set;
import java.util.HashMap;
import com.comphenix.protocol.wrappers.WrappedWatchableObject;
import java.util.Map;
import org.bukkit.entity.ArmorStand;
import me.lucko.helper.reflect.ServerReflection;
import java.util.List;
import javax.annotation.Nonnull;
import me.lucko.helper.serialize.Position;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.entity.Entity;
import java.lang.reflect.Method;

public class PacketIndividualHologramFactory implements IndividualHologramFactory
{
    private static final Method GET_HANDLE_METHOD;
    private static final Method GET_ID_METHOD;
    
    private static int getEntityId(final Entity entity) {
        try {
            final Object handle = PacketIndividualHologramFactory.GET_HANDLE_METHOD.invoke(entity, new Object[0]);
            return (int)PacketIndividualHologramFactory.GET_ID_METHOD.invoke(handle, new Object[0]);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Nonnull
    @Override
    public IndividualHologram newHologram(@Nonnull final Position position, @Nonnull final List<HologramLine> lines) {
        return new PacketHologram(position, lines);
    }
    
    static {
        try {
            final Class<?> entityClass = ServerReflection.nmsClass("Entity");
            (GET_ID_METHOD = entityClass.getDeclaredMethod("getId", (Class<?>[])new Class[0])).setAccessible(true);
            final Class<?> craftEntityClass = ServerReflection.obcClass("entity.CraftEntity");
            (GET_HANDLE_METHOD = craftEntityClass.getDeclaredMethod("getHandle", (Class<?>[])new Class[0])).setAccessible(true);
        }
        catch (final Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }
    
    private static final class HologramEntity
    {
        private ArmorStand armorStand;
        private HologramLine line;
        private int entityId;
        private final Map<Integer, WrappedWatchableObject> cachedMetadata;
        
        private HologramEntity(final HologramLine line) {
            this.cachedMetadata = new HashMap<Integer, WrappedWatchableObject>();
            this.line = line;
        }
        
        public ArmorStand getArmorStand() {
            return this.armorStand;
        }
        
        public void setArmorStand(final ArmorStand armorStand) {
            this.armorStand = armorStand;
        }
        
        public HologramLine getLine() {
            return this.line;
        }
        
        public void setLine(final HologramLine line) {
            this.line = line;
        }
        
        public int getId() {
            return this.entityId;
        }
        
        public void setId(final int entityId) {
            this.entityId = entityId;
        }
        
        public Map<Integer, WrappedWatchableObject> getCachedMetadata() {
            return this.cachedMetadata;
        }
    }
    
    private static final class PacketHologram implements IndividualHologram
    {
        private Position position;
        private final List<HologramLine> lines;
        private final List<HologramEntity> spawnedEntities;
        private final Set<Player> viewers;
        private boolean spawned;
        private CompositeTerminable listeners;
        private Consumer<Player> clickCallback;
        
        PacketHologram(final Position position, final List<HologramLine> lines) {
            this.lines = new ArrayList<HologramLine>();
            this.spawnedEntities = new ArrayList<HologramEntity>();
            this.viewers = Collections.synchronizedSet(new HashSet<Player>());
            this.spawned = false;
            this.listeners = null;
            this.clickCallback = null;
            this.position = Objects.requireNonNull(position, "position");
            this.updateLines(lines);
        }
        
        private Position getNewLinePosition() {
            if (this.spawnedEntities.isEmpty()) {
                return this.position;
            }
            final ArmorStand last = this.spawnedEntities.get(this.spawnedEntities.size() - 1).getArmorStand();
            return Position.of(last.getLocation()).subtract(0.0, 0.25, 0.0);
        }
        
        @Override
        public void spawn() {
            if (this.listeners == null) {
                this.setupPacketListeners();
            }
            final int linesSize = this.lines.size();
            final int spawnedSize = this.spawnedEntities.size();
            ArmorStand as = null;
            if (linesSize < spawnedSize) {
                for (int diff = spawnedSize - linesSize, i = 0; i < diff; ++i) {
                    final int index = this.spawnedEntities.size() - 1;
                    as = this.spawnedEntities.get(index).getArmorStand();
                    as.remove();
                    this.spawnedEntities.remove(index);
                }
            }
            for (int j = 0; j < this.lines.size(); ++j) {
                final HologramLine line = this.lines.get(j);
                final String generatedName = "hologramline-" + ThreadLocalRandom.current().nextInt(100000000);
                if (j >= this.spawnedEntities.size()) {
                    final Location loc = this.getNewLinePosition().toLocation();
                    final HologramEntity holoEntity = new HologramEntity(line);
                    this.spawnedEntities.add(holoEntity);
                    final Chunk chunk = loc.getChunk();
                    if (!chunk.isLoaded()) {
                        chunk.load();
                    }
                    EntitySpawner.INSTANCE.spawn(loc, ArmorStand.class, as -> {
                        final int eid = getEntityId((Entity)as);
                        holoEntity.setId(eid);
                        holoEntity.setArmorStand(as);
                        as.setSmall(true);
                        as.setMarker(true);
                        as.setArms(false);
                        as.setBasePlate(false);
                        as.setGravity(false);
                        as.setVisible(false);
                        as.setCustomName(generatedName);
                        as.setCustomNameVisible(true);
                        if (MinecraftVersion.getRuntimeVersion().isAfterOrEq(MinecraftVersions.v1_9)) {
                            as.setAI(false);
                            as.setCollidable(false);
                            as.setInvulnerable(true);
                        }
                        return;
                    });
                }
                else {
                    final HologramEntity as2 = this.spawnedEntities.get(j);
                    if (!as2.getLine().equals(line)) {
                        as2.setLine(line);
                        as2.getArmorStand().setCustomName(generatedName);
                    }
                }
            }
            this.spawned = true;
        }
        
        @Override
        public void despawn() {
            this.spawnedEntities.forEach(e -> e.getArmorStand().remove());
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
            for (final HologramEntity stand : this.spawnedEntities) {
                if (!stand.getArmorStand().isValid()) {
                    return false;
                }
            }
            return true;
        }
        
        @Nonnull
        @Override
        public Collection<ArmorStand> getArmorStands() {
            return this.spawnedEntities.stream().map((Function<? super Object, ?>)HologramEntity::getArmorStand).collect((Collector<? super Object, ?, Collection<ArmorStand>>)Collectors.toSet());
        }
        
        @Nullable
        @Override
        public ArmorStand getArmorStand(final int line) {
            if (line >= this.spawnedEntities.size()) {
                return null;
            }
            return this.spawnedEntities.get(line).armorStand;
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
        public void updateLines(@Nonnull final List<HologramLine> lines) {
            Objects.requireNonNull(lines, "lines");
            Preconditions.checkArgument(!lines.isEmpty(), (Object)"lines cannot be empty");
            for (final HologramLine line : lines) {
                Preconditions.checkArgument(line != null, (Object)"null line");
            }
            if (this.lines.equals(lines)) {
                return;
            }
            this.lines.clear();
            this.lines.addAll(lines);
        }
        
        @Nonnull
        @Override
        public Set<Player> getViewers() {
            return (Set<Player>)ImmutableSet.copyOf((Collection)this.viewers);
        }
        
        @Override
        public void addViewer(@Nonnull final Player player) {
            if (!this.viewers.add(player)) {
                return;
            }
            final boolean modern = MinecraftVersion.getRuntimeVersion().isAfterOrEq(MinecraftVersions.v1_9);
            final boolean post1_14 = MinecraftVersion.getRuntimeVersion().isAfterOrEq(MinecraftVersions.v1_14);
            for (final HologramEntity entity : this.spawnedEntities) {
                final PacketContainer spawnPacket = new PacketContainer(PacketType.Play.Server.SPAWN_ENTITY);
                spawnPacket.getModifier().writeDefaults();
                spawnPacket.getIntegers().write(0, (Object)entity.getId());
                if (modern) {
                    spawnPacket.getUUIDs().write(0, (Object)entity.getArmorStand().getUniqueId());
                }
                final Location loc = entity.getArmorStand().getLocation();
                if (modern) {
                    spawnPacket.getDoubles().write(0, (Object)loc.getX());
                    spawnPacket.getDoubles().write(1, (Object)loc.getY());
                    spawnPacket.getDoubles().write(2, (Object)loc.getZ());
                }
                else {
                    spawnPacket.getIntegers().write(1, (Object)(int)Math.floor(loc.getX() * 32.0));
                    spawnPacket.getIntegers().write(2, (Object)(int)Math.floor(loc.getY() * 32.0));
                    spawnPacket.getIntegers().write(3, (Object)(int)Math.floor(loc.getZ() * 32.0));
                }
                spawnPacket.getIntegers().write(modern ? 4 : 7, (Object)(int)(loc.getPitch() * 256.0f / 360.0f));
                spawnPacket.getIntegers().write(modern ? 5 : 8, (Object)(int)(loc.getYaw() * 256.0f / 360.0f));
                spawnPacket.getIntegers().write(modern ? 6 : 9, (Object)78);
                spawnPacket.getIntegers().write(post1_14 ? 6 : (modern ? 7 : 10), (Object)0);
                Protocol.sendPacket(player, spawnPacket);
                final PacketContainer metadataPacket = new PacketContainer(PacketType.Play.Server.ENTITY_METADATA);
                metadataPacket.getIntegers().write(0, (Object)entity.getId());
                final List<WrappedWatchableObject> watchableObjects = new ArrayList<WrappedWatchableObject>();
                for (final Map.Entry<Integer, WrappedWatchableObject> ent : entity.getCachedMetadata().entrySet()) {
                    watchableObjects.add(ent.getValue());
                }
                metadataPacket.getWatchableCollectionModifier().write(0, (Object)watchableObjects);
                Protocol.sendPacket(player, metadataPacket);
            }
        }
        
        @Override
        public void removeViewer(@Nonnull final Player player) {
            if (!this.viewers.remove(player)) {
                return;
            }
            final PacketContainer destroyPacket = new PacketContainer(PacketType.Play.Server.ENTITY_DESTROY);
            final int[] ids = this.spawnedEntities.stream().mapToInt(HologramEntity::getId).toArray();
            destroyPacket.getIntegerArrays().write(0, (Object)ids);
            Protocol.sendPacket(player, destroyPacket);
        }
        
        @Override
        public void setClickCallback(@Nullable final Consumer<Player> clickCallback) {
            this.clickCallback = clickCallback;
        }
        
        @Override
        public void close() {
            this.despawn();
        }
        
        @Override
        public boolean isClosed() {
            return !this.spawned;
        }
        
        private HologramEntity getHologramEntity(final int entityId) {
            for (final HologramEntity entity : this.spawnedEntities) {
                if (entity.getId() == entityId) {
                    return entity;
                }
            }
            return null;
        }
        
        private void setupPacketListeners() {
            this.listeners = CompositeTerminable.create();
            Events.subscribe(PlayerQuitEvent.class).handler(e -> this.viewers.remove(e.getPlayer())).bindWith(this.listeners);
            Protocol.subscribe(ListenerPriority.HIGH, PacketType.Play.Server.ENTITY_METADATA).handler(e -> {
                final PacketContainer packet = e.getPacket();
                final Player player = e.getPlayer();
                final int entityId = (int)packet.getIntegers().read(0);
                final HologramEntity hologram = this.getHologramEntity(entityId);
                if (hologram == null) {
                    return;
                }
                else {
                    final ArrayList<WrappedWatchableObject> metadata = new ArrayList<WrappedWatchableObject>((Collection<? extends WrappedWatchableObject>)packet.getWatchableCollectionModifier().read(0));
                    if (!this.viewers.contains(player)) {
                        metadata.iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final WrappedWatchableObject value = iterator.next();
                            hologram.getCachedMetadata().put(value.getIndex(), value);
                        }
                        e.setCancelled(true);
                        return;
                    }
                    else {
                        metadata.iterator();
                        final Iterator iterator2;
                        while (iterator2.hasNext()) {
                            final WrappedWatchableObject value2 = iterator2.next();
                            hologram.getCachedMetadata().put(value2.getIndex(), value2);
                            if (value2.getIndex() == 2) {
                                final String line = Text.colorize(hologram.getLine().resolve(player));
                                value2.setValue(this.convertNameMeta(value2.getValue().getClass(), line));
                            }
                        }
                        final PacketContainer packet2 = packet.deepClone();
                        packet2.getWatchableCollectionModifier().write(0, (Object)metadata);
                        e.setPacket(packet2);
                        return;
                    }
                }
            }).bindWith(this.listeners);
            Protocol.subscribe(ListenerPriority.HIGH, PacketType.Play.Server.SPAWN_ENTITY).handler(e -> {
                final PacketContainer packet3 = e.getPacket();
                final Player player2 = e.getPlayer();
                final int entityId2 = (int)packet3.getIntegers().read(0);
                final HologramEntity hologram2 = this.getHologramEntity(entityId2);
                if (hologram2 == null) {
                    return;
                }
                else {
                    if (!this.viewers.contains(player2)) {
                        e.setCancelled(true);
                    }
                    return;
                }
            }).bindWith(this.listeners);
            Protocol.subscribe(ListenerPriority.HIGH, PacketType.Play.Client.USE_ENTITY).handler(e -> {
                final PacketContainer packet4 = e.getPacket();
                final Player player3 = e.getPlayer();
                final int entityId3 = (int)packet4.getIntegers().read(0);
                final HologramEntity hologram3 = this.getHologramEntity(entityId3);
                if (hologram3 != null) {
                    e.setCancelled(true);
                    if (this.clickCallback != null) {
                        if (!(!this.viewers.contains(player3))) {
                            final Location location = hologram3.getArmorStand().getLocation();
                            if (player3.getLocation().distance(location) <= 5.0) {
                                this.clickCallback.accept(player3);
                            }
                        }
                    }
                }
            }).bindWith(this.listeners);
        }
        
        private Object convertNameMeta(final Class<?> metaClass, final String value) {
            if (metaClass == Optional.class) {
                return Optional.of(WrappedChatComponent.fromLegacyText(value).getHandle());
            }
            if (metaClass == String.class) {
                return value;
            }
            throw new UnsupportedOperationException("Unsupported name meta type: " + metaClass.getName());
        }
    }
}
