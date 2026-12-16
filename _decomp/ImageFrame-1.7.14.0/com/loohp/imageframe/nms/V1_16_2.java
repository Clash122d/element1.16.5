// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.nms;

import java.util.UUID;
import net.minecraft.server.v1_16_R2.NBTTagCompound;
import com.loohp.imageframe.utils.UUIDUtils;
import com.loohp.imageframe.objectholders.CombinedMapItemInfo;
import net.minecraft.server.v1_16_R2.Packet;
import net.minecraft.server.v1_16_R2.DataWatcher;
import org.bukkit.craftbukkit.v1_16_R2.inventory.CraftItemStack;
import net.minecraft.server.v1_16_R2.DataWatcherObject;
import org.bukkit.inventory.ItemStack;
import java.util.function.Function;
import java.util.List;
import net.minecraft.server.v1_16_R2.PacketPlayOutMap;
import java.util.Collection;
import java.util.Iterator;
import org.bukkit.craftbukkit.libs.it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.server.v1_16_R2.ChunkProviderServer;
import net.minecraft.server.v1_16_R2.EntityPlayer;
import java.util.HashSet;
import java.util.Collections;
import net.minecraft.server.v1_16_R2.PlayerChunkMap;
import org.bukkit.entity.Entity;
import org.bukkit.craftbukkit.v1_16_R2.map.RenderData;
import org.bukkit.craftbukkit.v1_16_R2.entity.CraftPlayer;
import java.util.ArrayList;
import com.loohp.imageframe.objectholders.MutablePair;
import org.bukkit.Location;
import net.minecraft.server.v1_16_R2.ResourceKey;
import net.minecraft.server.v1_16_R2.ItemWorldMap;
import org.bukkit.Bukkit;
import net.minecraft.server.v1_16_R2.WorldServer;
import org.bukkit.craftbukkit.libs.it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.util.function.Supplier;
import org.bukkit.craftbukkit.v1_16_R2.CraftWorld;
import org.bukkit.World;
import net.minecraft.server.v1_16_R2.IChatBaseComponent;
import org.bukkit.craftbukkit.v1_16_R2.util.CraftChatMessage;
import org.bukkit.map.MapCursor;
import net.minecraft.server.v1_16_R2.EntityHuman;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.entity.Player;
import java.util.Set;
import net.minecraft.server.v1_16_R2.WorldMap;
import org.bukkit.map.MapView;
import net.minecraft.server.v1_16_R2.PersistentIdCounts;
import net.minecraft.server.v1_16_R2.EntityItemFrame;
import net.minecraft.server.v1_16_R2.PacketPlayOutEntityMetadata;
import net.minecraft.server.v1_16_R2.MapIcon;
import org.bukkit.craftbukkit.v1_16_R2.map.CraftMapView;
import java.lang.reflect.Field;

public class V1_16_2 extends NMSWrapper
{
    private final Field craftMapViewWorldMapField;
    private final Field nmsMapIconTypeDisplayField;
    private final Field[] nmsPacketPlayOutEntityMetadataFields;
    private final Field nmsItemFrameItemStackDataWatcherField;
    private final Field persistentIdCountsUsedAuxIdsField;
    
    public V1_16_2() {
        try {
            this.craftMapViewWorldMapField = CraftMapView.class.getDeclaredField("worldMap");
            this.nmsMapIconTypeDisplayField = MapIcon.Type.class.getDeclaredField("C");
            this.nmsPacketPlayOutEntityMetadataFields = PacketPlayOutEntityMetadata.class.getDeclaredFields();
            this.nmsItemFrameItemStackDataWatcherField = EntityItemFrame.class.getDeclaredField("ITEM");
            this.persistentIdCountsUsedAuxIdsField = PersistentIdCounts.class.getDeclaredField("a");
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
        nmsWorldMap.colors = colors;
    }
    
    @Override
    public Set<Player> getViewers(final MapView mapView) {
        final WorldMap nmsWorldMap = this.getWorldMap(mapView);
        final Map<EntityHuman, WorldMap.WorldMapHumanTracker> humansMap = nmsWorldMap.humans;
        return humansMap.keySet().stream().map(e -> (Player)e.getBukkitEntity()).collect((Collector<? super Object, ?, Set<Player>>)Collectors.toSet());
    }
    
    @Override
    public MapIcon toNMSMapIcon(final MapCursor mapCursor) {
        final MapIcon.Type mapIconType = this.toNMSMapIconType(mapCursor.getType());
        final IChatBaseComponent iChat = CraftChatMessage.fromStringOrNull(mapCursor.getCaption());
        return new MapIcon(mapIconType, mapCursor.getX(), mapCursor.getY(), mapCursor.getDirection(), iChat);
    }
    
    @Override
    public MapIcon.Type toNMSMapIconType(final MapCursor.Type type) {
        return MapIcon.Type.a(type.getValue());
    }
    
    @Override
    public boolean isRenderOnFrame(final MapCursor.Type type) {
        final MapIcon.Type mapIconType = this.toNMSMapIconType(type);
        try {
            this.nmsMapIconTypeDisplayField.setAccessible(true);
            return this.nmsMapIconTypeDisplayField.getBoolean(mapIconType);
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public int getNextAvailableMapId(final World world) {
        try {
            this.persistentIdCountsUsedAuxIdsField.setAccessible(true);
            final WorldServer worldServer = ((CraftWorld)world).getHandle();
            final PersistentIdCounts persistentIdCounts = (PersistentIdCounts)worldServer.getMinecraftServer().E().getWorldPersistentData().a((Supplier)PersistentIdCounts::new, "idcounts");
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
            final ResourceKey<net.minecraft.server.v1_16_R2.World> worldTypeKey = (ResourceKey<net.minecraft.server.v1_16_R2.World>)worldServer.getDimensionKey();
            final String mapId = ItemWorldMap.a(id);
            final WorldMap worldMap = new WorldMap(mapId);
            worldMap.a(spawnLocation.getBlockX(), spawnLocation.getBlockZ(), 3, false, false, (ResourceKey)worldTypeKey);
            worldServer.a(worldMap);
            final PersistentIdCounts persistentIdCounts = (PersistentIdCounts)worldServer.getMinecraftServer().E().getWorldPersistentData().a((Supplier)PersistentIdCounts::new, "idcounts");
            final Object2IntMap<String> usedAuxIds = (Object2IntMap<String>)this.persistentIdCountsUsedAuxIdsField.get(persistentIdCounts);
            final int freeAuxValue = usedAuxIds.getInt((Object)"map");
            if (freeAuxValue < id) {
                usedAuxIds.put((Object)"map", id);
                persistentIdCounts.b();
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
        final WorldServer worldServer = ((CraftWorld)entity.getWorld()).getHandle();
        final ChunkProviderServer chunkProviderServer = worldServer.getChunkProvider();
        final PlayerChunkMap playerChunkMap = chunkProviderServer.playerChunkMap;
        final Int2ObjectMap<PlayerChunkMap.EntityTracker> entityTrackers = (Int2ObjectMap<PlayerChunkMap.EntityTracker>)playerChunkMap.trackedEntities;
        final PlayerChunkMap.EntityTracker entityTracker = (PlayerChunkMap.EntityTracker)entityTrackers.get(entity.getEntityId());
        if (entityTracker == null) {
            return Collections.emptySet();
        }
        final Set<Player> players = new HashSet<Player>();
        for (final EntityPlayer player : entityTracker.trackedPlayers) {
            players.add((Player)player.getBukkitEntity());
        }
        return players;
    }
    
    @Override
    public PacketPlayOutMap createMapPacket(final int mapId, final byte[] colors, final Collection<MapCursor> cursors) {
        final List<MapIcon> mapIcons = (List<MapIcon>)((cursors == null) ? Collections.emptyList() : cursors.stream().map((Function<? super MapCursor, ?>)this::toNMSMapIcon).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        byte[] colors2;
        int size;
        if (colors == null) {
            colors2 = V1_16_2.EMPTY_BYTE_ARRAY;
            size = 0;
        }
        else {
            colors2 = colors;
            size = 128;
        }
        return new PacketPlayOutMap(mapId, (byte)0, false, false, (Collection)mapIcons, colors2, 0, 0, size, size);
    }
    
    @Override
    public PacketPlayOutEntityMetadata createItemFrameItemChangePacket(final int entityId, final ItemStack itemStack) {
        try {
            this.nmsItemFrameItemStackDataWatcherField.setAccessible(true);
            final DataWatcherObject<net.minecraft.server.v1_16_R2.ItemStack> dataWatcherObject = (DataWatcherObject<net.minecraft.server.v1_16_R2.ItemStack>)this.nmsItemFrameItemStackDataWatcherField.get(null);
            final List<DataWatcher.Item<?>> dataWatchers = Collections.singletonList(new DataWatcher.Item((DataWatcherObject)dataWatcherObject, (Object)CraftItemStack.asNMSCopy(itemStack)));
            final PacketPlayOutEntityMetadata packet = new PacketPlayOutEntityMetadata();
            this.nmsPacketPlayOutEntityMetadataFields[0].setAccessible(true);
            this.nmsPacketPlayOutEntityMetadataFields[0].setInt(packet, entityId);
            this.nmsPacketPlayOutEntityMetadataFields[1].setAccessible(true);
            this.nmsPacketPlayOutEntityMetadataFields[1].set(packet, dataWatchers);
            return packet;
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void sendPacket(final Player player, final Object packet) {
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packet);
    }
    
    @Override
    public CombinedMapItemInfo getCombinedMapItemInfo(final ItemStack itemStack) {
        final net.minecraft.server.v1_16_R2.ItemStack nmsItemStack = CraftItemStack.asNMSCopy(itemStack);
        final NBTTagCompound tag = nmsItemStack.getTag();
        if (tag == null || !tag.hasKey("CombinedImageMap")) {
            return null;
        }
        final int imageMapIndex = tag.getInt("CombinedImageMap");
        if (!tag.hasKey("CombinedImageMapPlacementUUID") || !tag.hasKey("CombinedImageMapPlacementYaw")) {
            return new CombinedMapItemInfo(imageMapIndex);
        }
        final float yaw = tag.getFloat("CombinedImageMapPlacementYaw");
        final UUID uuid = UUIDUtils.fromIntArray(tag.getIntArray("CombinedImageMapPlacementUUID"));
        return new CombinedMapItemInfo(imageMapIndex, new CombinedMapItemInfo.PlacementInfo(yaw, uuid));
    }
    
    @Override
    public ItemStack withCombinedMapItemInfo(final ItemStack itemStack, final CombinedMapItemInfo combinedMapItemInfo) {
        final net.minecraft.server.v1_16_R2.ItemStack nmsItemStack = CraftItemStack.asNMSCopy(itemStack);
        final NBTTagCompound tag = nmsItemStack.getOrCreateTag();
        tag.setInt("CombinedImageMap", combinedMapItemInfo.getImageMapIndex());
        if (combinedMapItemInfo.hasPlacement()) {
            final CombinedMapItemInfo.PlacementInfo placement = combinedMapItemInfo.getPlacement();
            tag.setFloat("CombinedImageMapPlacementYaw", placement.getYaw());
            tag.setIntArray("CombinedImageMapPlacementUUID", UUIDUtils.toIntArray(placement.getUniqueId()));
        }
        return (ItemStack)CraftItemStack.asCraftMirror(nmsItemStack);
    }
}
