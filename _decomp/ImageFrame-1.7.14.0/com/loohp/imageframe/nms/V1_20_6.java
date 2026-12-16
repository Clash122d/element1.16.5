// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.nms;

import net.minecraft.core.component.DataComponentPatch;
import java.util.UUID;
import net.minecraft.nbt.NBTTagCompound;
import com.loohp.imageframe.utils.UUIDUtils;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CustomData;
import com.loohp.imageframe.objectholders.CombinedMapItemInfo;
import net.minecraft.network.protocol.Packet;
import java.util.Collections;
import net.minecraft.network.syncher.DataWatcher;
import org.bukkit.craftbukkit.v1_20_R4.inventory.CraftItemStack;
import net.minecraft.world.entity.decoration.EntityItemFrame;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import org.bukkit.inventory.ItemStack;
import java.util.function.Function;
import java.util.List;
import net.minecraft.network.protocol.game.PacketPlayOutMap;
import java.util.Collection;
import java.util.HashSet;
import org.bukkit.entity.Entity;
import org.bukkit.craftbukkit.v1_20_R4.map.RenderData;
import org.bukkit.craftbukkit.v1_20_R4.entity.CraftPlayer;
import java.util.ArrayList;
import com.loohp.imageframe.objectholders.MutablePair;
import org.bukkit.Location;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.resources.ResourceKey;
import org.bukkit.Bukkit;
import net.minecraft.server.level.WorldServer;
import org.bukkit.craftbukkit.v1_20_R4.CraftWorld;
import org.bukkit.World;
import org.bukkit.craftbukkit.v1_20_R4.map.CraftMapCursor;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.world.level.saveddata.maps.MapDecorationType;
import net.minecraft.core.Holder;
import java.util.Optional;
import org.bukkit.craftbukkit.v1_20_R4.util.CraftChatMessage;
import net.minecraft.world.level.saveddata.maps.MapIcon;
import org.bukkit.map.MapCursor;
import net.minecraft.world.entity.player.EntityHuman;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.entity.Player;
import java.util.Set;
import net.minecraft.world.level.saveddata.maps.WorldMap;
import org.bukkit.map.MapView;
import com.loohp.imageframe.utils.ReflectionUtils;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.world.level.saveddata.maps.PersistentIdCounts;
import org.bukkit.craftbukkit.v1_20_R4.map.CraftMapView;
import java.lang.reflect.Field;

public class V1_20_6 extends NMSWrapper
{
    private final Field craftMapViewWorldMapField;
    private final Field persistentIdCountsUsedAuxIdsField;
    
    public V1_20_6() {
        try {
            this.craftMapViewWorldMapField = CraftMapView.class.getDeclaredField("worldMap");
            this.persistentIdCountsUsedAuxIdsField = ReflectionUtils.findDeclaredField(PersistentIdCounts.class, Object2IntMap.class, "usedAuxIds", "b");
        }
        catch (final NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
    }
    
    public WorldMap getWorldMap(final MapView mapView) {
        try {
            final CraftMapView craftMapView = (CraftMapView)mapView;
            this.craftMapViewWorldMapField.setAccessible(true);
            return (WorldMap)this.craftMapViewWorldMapField.get(craftMapView);
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void setColors(final MapView mapView, final byte[] colors) {
        if (colors.length != 16384) {
            throw new IllegalArgumentException("colors array length must be 16384");
        }
        final WorldMap nmsWorldMap = this.getWorldMap(mapView);
        nmsWorldMap.g = colors;
    }
    
    @Override
    public Set<Player> getViewers(final MapView mapView) {
        final WorldMap nmsWorldMap = this.getWorldMap(mapView);
        final Map<EntityHuman, WorldMap.WorldMapHumanTracker> humansMap = nmsWorldMap.o;
        return humansMap.keySet().stream().map(e -> (Player)e.getBukkitEntity()).collect((Collector<? super Object, ?, Set<Player>>)Collectors.toSet());
    }
    
    @Override
    public MapIcon toNMSMapIcon(final MapCursor mapCursor) {
        final Holder<MapDecorationType> decorationTypeHolder = this.toNMSMapIconType(mapCursor.getType());
        final IChatBaseComponent iChat = CraftChatMessage.fromStringOrNull(mapCursor.getCaption());
        return new MapIcon((Holder)decorationTypeHolder, mapCursor.getX(), mapCursor.getY(), mapCursor.getDirection(), (Optional)Optional.ofNullable(iChat));
    }
    
    @Override
    public Holder<MapDecorationType> toNMSMapIconType(final MapCursor.Type type) {
        return (Holder<MapDecorationType>)CraftMapCursor.CraftType.bukkitToMinecraftHolder(type);
    }
    
    @Override
    public boolean isRenderOnFrame(final MapCursor.Type type) {
        final Holder<MapDecorationType> decorationTypeHolder = this.toNMSMapIconType(type);
        return ((MapDecorationType)decorationTypeHolder.a()).c();
    }
    
    @Override
    public int getNextAvailableMapId(final World world) {
        try {
            this.persistentIdCountsUsedAuxIdsField.setAccessible(true);
            final WorldServer worldServer = ((CraftWorld)world).getHandle();
            final PersistentIdCounts persistentIdCounts = (PersistentIdCounts)worldServer.o().I().u().a(PersistentIdCounts.a(), "idcounts");
            final Object2IntMap<String> usedAuxIds = (Object2IntMap<String>)this.persistentIdCountsUsedAuxIdsField.get(persistentIdCounts);
            return usedAuxIds.getInt((Object)"map") + 1;
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public MapView getMapOrCreateMissing(final World world, final int id) {
        try {
            final MapView mapView = Bukkit.getMap(id);
            if (mapView != null) {
                return mapView;
            }
            this.persistentIdCountsUsedAuxIdsField.setAccessible(true);
            final Location spawnLocation = world.getSpawnLocation();
            final WorldServer worldServer = ((CraftWorld)world).getHandle();
            final ResourceKey<net.minecraft.world.level.World> worldTypeKey = (ResourceKey<net.minecraft.world.level.World>)worldServer.af();
            final WorldMap worldMap = WorldMap.a(spawnLocation.getX(), spawnLocation.getZ(), (byte)3, false, false, (ResourceKey)worldTypeKey);
            final MapId mapId = new MapId(id);
            worldServer.a(mapId, worldMap);
            final PersistentIdCounts persistentIdCounts = (PersistentIdCounts)worldServer.o().I().u().a(PersistentIdCounts.a(), "idcounts");
            final Object2IntMap<String> usedAuxIds = (Object2IntMap<String>)this.persistentIdCountsUsedAuxIdsField.get(persistentIdCounts);
            final int freeAuxValue = usedAuxIds.getInt((Object)"map");
            if (freeAuxValue < id) {
                usedAuxIds.put((Object)"map", id);
                persistentIdCounts.c();
            }
            return Bukkit.getMap(id);
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public MutablePair<byte[], ArrayList<MapCursor>> bukkitRenderMap(final MapView mapView, final Player player) {
        final CraftMapView craftMapView = (CraftMapView)mapView;
        final CraftPlayer craftPlayer = (CraftPlayer)player;
        final RenderData renderData = craftMapView.render(craftPlayer);
        return new MutablePair<byte[], ArrayList<MapCursor>>(renderData.buffer, renderData.cursors);
    }
    
    @Override
    public Set<Player> getEntityTrackers(final Entity entity) {
        return new HashSet<Player>(entity.getTrackedBy());
    }
    
    @Override
    public PacketPlayOutMap createMapPacket(final int mapId, final byte[] colors, final Collection<MapCursor> cursors) {
        final List<MapIcon> mapIcons = (List<MapIcon>)((cursors == null) ? null : cursors.stream().map((Function<? super MapCursor, ?>)this::toNMSMapIcon).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        final WorldMap.b b = (colors == null) ? null : new WorldMap.b(0, 0, 128, 128, colors);
        return new PacketPlayOutMap(new MapId(mapId), (byte)0, false, (Optional)Optional.ofNullable(mapIcons), (Optional)Optional.ofNullable(b));
    }
    
    @Override
    public PacketPlayOutEntityMetadata createItemFrameItemChangePacket(final int entityId, final ItemStack itemStack) {
        final List<DataWatcher.c<?>> dataWatchers = Collections.singletonList(DataWatcher.c.a(EntityItemFrame.g, (Object)CraftItemStack.asNMSCopy(itemStack)));
        return new PacketPlayOutEntityMetadata(entityId, (List)dataWatchers);
    }
    
    @Override
    public void sendPacket(final Player player, final Object packet) {
        ((CraftPlayer)player).getHandle().c.sendPacket((Packet)packet);
    }
    
    @Override
    public CombinedMapItemInfo getCombinedMapItemInfo(final ItemStack itemStack) {
        final net.minecraft.world.item.ItemStack nmsItemStack = CraftItemStack.asNMSCopy(itemStack);
        final CustomData customData = (CustomData)nmsItemStack.a(DataComponents.b);
        if (customData == null) {
            return null;
        }
        final NBTTagCompound tag = customData.c();
        if (!tag.e("CombinedImageMap")) {
            return null;
        }
        final int imageMapIndex = tag.h("CombinedImageMap");
        if (!tag.e("CombinedImageMapPlacementUUID") || !tag.e("CombinedImageMapPlacementYaw")) {
            return new CombinedMapItemInfo(imageMapIndex);
        }
        final float yaw = tag.j("CombinedImageMapPlacementYaw");
        final UUID uuid = UUIDUtils.fromIntArray(tag.n("CombinedImageMapPlacementUUID"));
        return new CombinedMapItemInfo(imageMapIndex, new CombinedMapItemInfo.PlacementInfo(yaw, uuid));
    }
    
    @Override
    public ItemStack withCombinedMapItemInfo(final ItemStack itemStack, final CombinedMapItemInfo combinedMapItemInfo) {
        final net.minecraft.world.item.ItemStack nmsItemStack = CraftItemStack.asNMSCopy(itemStack);
        final CustomData customData = (CustomData)nmsItemStack.a(DataComponents.b, (Object)CustomData.a);
        final NBTTagCompound tag = customData.c();
        tag.a("CombinedImageMap", combinedMapItemInfo.getImageMapIndex());
        if (combinedMapItemInfo.hasPlacement()) {
            final CombinedMapItemInfo.PlacementInfo placement = combinedMapItemInfo.getPlacement();
            tag.a("CombinedImageMapPlacementYaw", placement.getYaw());
            tag.a("CombinedImageMapPlacementUUID", UUIDUtils.toIntArray(placement.getUniqueId()));
        }
        nmsItemStack.b(DataComponentPatch.a().a(DataComponents.b, (Object)CustomData.a(tag)).a());
        return (ItemStack)CraftItemStack.asCraftMirror(nmsItemStack);
    }
}
