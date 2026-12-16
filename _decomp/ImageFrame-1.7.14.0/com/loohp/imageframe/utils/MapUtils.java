// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils;

import java.util.Collections;
import org.bukkit.map.MapPalette;
import java.util.stream.Stream;
import java.util.ArrayList;
import java.util.Arrays;
import java.io.File;
import java.util.concurrent.Future;
import org.bukkit.Rotation;
import org.bukkit.entity.Entity;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import com.loohp.imageframe.objectholders.IntPosition;
import org.bukkit.entity.ItemFrame;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.loohp.imageframe.objectholders.ImageMapHitTargetResult;
import org.bukkit.map.MapCursorCollection;
import java.util.Set;
import org.bukkit.GameMode;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import java.awt.Graphics2D;
import java.awt.Graphics;
import java.awt.image.ImageObserver;
import java.awt.Image;
import com.loohp.imageframe.objectholders.DitheringType;
import java.awt.image.BufferedImage;
import com.loohp.imageframe.objectholders.MutablePair;
import java.util.Iterator;
import java.util.Optional;
import org.bukkit.map.MapRenderer;
import com.loohp.imageframe.ImageFrame;
import com.loohp.imageframe.nms.NMS;
import org.bukkit.map.MapCursor;
import com.loohp.imageframe.objectholders.ImageMap;
import com.loohp.imageframe.objectholders.MapPacketSentCallback;
import org.bukkit.entity.Player;
import java.util.Collection;
import org.bukkit.map.MapView;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.block.BlockFace;
import java.util.List;

public class MapUtils
{
    public static final byte PALETTE_TRANSPARENT = 0;
    public static final byte PALETTE_WHITE;
    public static final int MAP_WIDTH = 128;
    public static final String GIF_CONTENT_TYPE = "image/gif";
    public static final List<BlockFace> CARTESIAN_BLOCK_FACES;
    
    public static World getMainWorld() {
        return Bukkit.getWorlds().get(0);
    }
    
    public static void sendImageMap(final MapView mapView, final Collection<? extends Player> players) {
        sendImageMap(mapView.getId(), mapView, -1, players, null);
    }
    
    public static void sendImageMap(final MapView mapView, final Collection<? extends Player> players, final boolean now) {
        sendImageMap(mapView.getId(), mapView, -1, players, null, now);
    }
    
    public static void sendImageMap(final MapView mapView, final Collection<? extends Player> players, final MapPacketSentCallback completionCallback) {
        sendImageMap(mapView.getId(), mapView, -1, players);
    }
    
    public static void sendImageMap(final MapView mapView, final Collection<? extends Player> players, final MapPacketSentCallback completionCallback, final boolean now) {
        sendImageMap(mapView.getId(), mapView, -1, players, now);
    }
    
    public static void sendImageMap(final int mapId, final MapView mapView, final int currentTick, final Collection<? extends Player> players) {
        sendImageMap(mapId, mapView, currentTick, players, null);
    }
    
    public static void sendImageMap(final int mapId, final MapView mapView, final int currentTick, final Collection<? extends Player> players, final boolean now) {
        sendImageMap(mapId, mapView, currentTick, players, null, now);
    }
    
    public static void sendImageMap(final int mapId, final MapView mapView, final int currentTick, final Collection<? extends Player> players, final MapPacketSentCallback completionCallback) {
        sendImageMap(mapId, mapView, currentTick, players, completionCallback, false);
    }
    
    public static void sendImageMap(final int mapId, final MapView mapView, final int currentTick, final Collection<? extends Player> players, final MapPacketSentCallback completionCallback, final boolean now) {
        final List<MapRenderer> renderers = mapView.getRenderers();
        if (renderers.isEmpty()) {
            throw new IllegalArgumentException("mapView is not from an image map");
        }
        final Optional<MapRenderer> optMapRenderer = renderers.stream().filter(each -> each instanceof ImageMap.ImageMapRenderer).findFirst();
        if (!optMapRenderer.isPresent()) {
            throw new IllegalArgumentException("mapView is not from an image map");
        }
        final ImageMap.ImageMapRenderer imageMapManager = optMapRenderer.get();
        for (final Player player : players) {
            final MutablePair<byte[], Collection<MapCursor>> renderData = (currentTick < 0) ? imageMapManager.renderPacketData(mapView, player) : imageMapManager.renderPacketData(mapView, currentTick, player);
            final byte[] colors = renderData.getFirst();
            final Collection<MapCursor> cursors = renderData.getSecond();
            final Object packet = NMS.getInstance().createMapPacket(mapId, colors, cursors);
            if (now) {
                NMS.getInstance().sendPacket(player, packet);
                if (completionCallback == null) {
                    continue;
                }
                completionCallback.accept(player, mapId, true);
            }
            else {
                ImageFrame.rateLimitedPacketSendingManager.queue(player, packet, (completionCallback == null) ? null : ((p, r) -> completionCallback.accept(p, mapId, r)));
            }
        }
    }
    
    public static byte[] toMapPaletteBytes(final BufferedImage image, final DitheringType ditheringType) {
        return (ditheringType == null) ? DitheringType.NEAREST_COLOR.applyDithering(image) : ditheringType.applyDithering(image);
    }
    
    public static BufferedImage resize(final BufferedImage source, final int width, final int height) {
        final BufferedImage image = new BufferedImage(width * 128, height * 128, 2);
        final Graphics g = image.createGraphics();
        final double wRatio = image.getWidth() / (double)source.getWidth();
        final double hRatio = image.getHeight() / (double)source.getHeight();
        if (wRatio < hRatio) {
            final int h = (int)Math.round(source.getHeight() * wRatio);
            g.drawImage(source, 0, (image.getHeight() - h) / 2, image.getWidth(), h, null);
        }
        else {
            final int w = (int)Math.round(source.getWidth() * hRatio);
            g.drawImage(source, (image.getWidth() - w) / 2, 0, w, image.getHeight(), null);
        }
        g.dispose();
        return image;
    }
    
    public static BufferedImage getSubImage(final BufferedImage source, final int x, final int y) {
        final int startX = x * 128;
        final int startY = y * 128;
        final int width = source.getWidth() - startX;
        final int height = source.getHeight() - startY;
        if (width < 128 || height < 128) {
            final BufferedImage image = new BufferedImage(128, 128, 2);
            final Graphics2D g = image.createGraphics();
            g.drawImage(source.getSubimage(startX, startY, width, height), 0, 0, null);
            g.dispose();
            return image;
        }
        return source.getSubimage(startX, startY, 128, 128);
    }
    
    public static boolean areImagesEqual(final BufferedImage img1, final BufferedImage img2) {
        if (img1 == img2) {
            return true;
        }
        if (img1 == null || img2 == null) {
            return false;
        }
        if (img1.getWidth() != img2.getWidth() || img1.getHeight() != img2.getHeight()) {
            return false;
        }
        for (int x = 0; x < img1.getWidth(); ++x) {
            for (int y = 0; y < img1.getHeight(); ++y) {
                if (img1.getRGB(x, y) != img2.getRGB(x, y)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public static MapView getItemMapView(final ItemStack itemStack) {
        if (itemStack == null || itemStack.getType().equals((Object)Material.AIR) || !itemStack.hasItemMeta()) {
            return null;
        }
        final ItemMeta meta = itemStack.getItemMeta();
        if (!(meta instanceof MapMeta)) {
            return null;
        }
        final MapMeta mapMeta = (MapMeta)meta;
        if (!mapMeta.hasMapView()) {
            return null;
        }
        return mapMeta.getMapView();
    }
    
    public static MapView getPlayerMapView(final Player player) {
        return getItemMapView(player.getEquipment().getItemInHand());
    }
    
    public static int removeEmptyMaps(final Player player, final int count, final boolean checkGameMode) {
        if (checkGameMode) {
            final GameMode gameMode = player.getGameMode();
            if (gameMode.equals((Object)GameMode.CREATIVE) || gameMode.equals((Object)GameMode.SPECTATOR)) {
                return 0;
            }
        }
        if (player.getInventory().containsAtLeast(new ItemStack(Material.MAP), count)) {
            player.getInventory().removeItem(new ItemStack[] { new ItemStack(Material.MAP, count) });
            return count;
        }
        return -1;
    }
    
    public static void setColors(final MapView mapView, final byte[] colors) {
        NMS.getInstance().setColors(mapView, colors);
    }
    
    public static Set<Player> getViewers(final MapView mapView) {
        return NMS.getInstance().getViewers(mapView);
    }
    
    public static MapCursorCollection toMapCursorCollection(final Collection<MapCursor> mapCursors) {
        final MapCursorCollection mapCursorCollection = new MapCursorCollection();
        for (final MapCursor mapCursor : mapCursors) {
            mapCursorCollection.addCursor(mapCursor);
        }
        return mapCursorCollection;
    }
    
    public static ImageMapHitTargetResult rayTraceTargetImageMap(final Player player, final double maxDistance) {
        final Location location = player.getEyeLocation();
        return rayTraceTargetImageMap(location, location.getDirection(), maxDistance);
    }
    
    public static ImageMapHitTargetResult rayTraceTargetImageMap(final Location start, final Vector direction, final double maxDistance) {
        final RayTraceResult rayTraceResult = rayTraceItemFrame(start, direction, maxDistance);
        if (rayTraceResult == null) {
            return null;
        }
        final ItemFrame itemFrame = (ItemFrame)rayTraceResult.getHitEntity();
        if (itemFrame == null) {
            return null;
        }
        final Vector hitPosition = rayTraceResult.getHitPosition();
        final ItemStack itemStack = itemFrame.getItem();
        if (itemStack == null || itemStack.getType().equals((Object)Material.AIR) || !itemStack.hasItemMeta()) {
            return null;
        }
        final ItemMeta itemMeta = itemStack.getItemMeta();
        if (!(itemMeta instanceof MapMeta)) {
            return null;
        }
        final MapMeta mapMeta = (MapMeta)itemMeta;
        final MapView mapView = mapMeta.getMapView();
        if (mapView == null) {
            return null;
        }
        final ImageMap imageMap = ImageFrame.imageMapManager.getFromMapView(mapView);
        if (imageMap == null || !imageMap.isValid()) {
            return null;
        }
        final IntPosition target = getTargetPixelOnItemFrame(itemFrame.getLocation().toVector(), itemFrame.getFacing().getDirection(), hitPosition, itemFrame.getRotation());
        final IntPosition localTarget = new IntPosition((target.getX() + 128) / 2, (target.getY() + 128) / 2);
        final int mapViewIndex = imageMap.getMapViews().indexOf(mapView);
        final int mapViewX = mapViewIndex % imageMap.getWidth();
        final int mapViewY = mapViewIndex / imageMap.getWidth();
        final IntPosition globalTarget = new IntPosition(localTarget.getX() + mapViewX * 128, localTarget.getY() + mapViewY * 128);
        return new ImageMapHitTargetResult(itemFrame, imageMap, localTarget, globalTarget);
    }
    
    public static RayTraceResult rayTraceItemFrame(final Location start, final Vector direction, final double maxDistance) {
        if (maxDistance < 0.0) {
            return null;
        }
        final Vector startPos = start.toVector();
        final Vector dir = direction.clone().normalize().multiply(maxDistance);
        final BoundingBox aabb = BoundingBox.of(startPos, startPos).expandDirectional(dir).expand(0.125);
        final Collection<Entity> entities = start.getWorld().getNearbyEntities(aabb, e -> e instanceof ItemFrame);
        Entity nearestHitEntity = null;
        RayTraceResult nearestHitResult = null;
        double nearestDistanceSq = Double.MAX_VALUE;
        for (final Entity entity : entities) {
            final ItemFrame itemFrame = (ItemFrame)entity;
            final Vector facing = itemFrame.getFacing().getDirection().normalize();
            final Vector opposite = facing.clone().multiply(-1);
            final BoundingBox boundingBox = entity.getBoundingBox();
            for (final BlockFace blockFace : MapUtils.CARTESIAN_BLOCK_FACES) {
                final Vector expansion = blockFace.getDirection().normalize();
                if (!expansion.equals((Object)facing) && !expansion.equals((Object)opposite)) {
                    boundingBox.expandDirectional(expansion.multiply(0.125));
                }
            }
            final RayTraceResult hitResult = boundingBox.rayTrace(startPos, direction, maxDistance);
            if (hitResult != null) {
                final double distanceSq = startPos.distanceSquared(hitResult.getHitPosition());
                if (distanceSq >= nearestDistanceSq) {
                    continue;
                }
                nearestHitEntity = entity;
                nearestHitResult = hitResult;
                nearestDistanceSq = distanceSq;
            }
        }
        return (nearestHitEntity == null) ? null : new RayTraceResult(nearestHitResult.getHitPosition(), nearestHitEntity, nearestHitResult.getHitBlockFace());
    }
    
    public static IntPosition getTargetPixelOnItemFrame(final Vector center, final Vector facing, final Vector position, final Rotation rotation) {
        final Vector offset = position.clone().subtract(center);
        if (facing.getBlockX() != 0) {
            offset.setX(0);
        }
        else if (facing.getBlockY() != 0) {
            offset.setY(0);
        }
        else {
            offset.setZ(0);
        }
        offset.rotateAroundAxis(facing, Math.toRadians(rotation.ordinal() * 90));
        int x;
        int y;
        if (facing.getBlockX() != 0) {
            x = (int)Math.round(offset.getZ() * 256.0);
            if (facing.getBlockX() > 0) {
                x = -x;
            }
            y = (int)Math.round(offset.getY() * -256.0);
        }
        else if (facing.getBlockY() != 0) {
            x = (int)Math.round(offset.getX() * 256.0);
            y = (int)Math.round(offset.getZ() * 256.0);
            if (facing.getBlockY() < 0) {
                y = -y;
            }
        }
        else {
            x = (int)Math.round(offset.getX() * -256.0);
            if (facing.getBlockZ() > 0) {
                x = -x;
            }
            y = (int)Math.round(offset.getY() * -256.0);
        }
        return new IntPosition(Math.min(Math.max(x, -128), 127), Math.min(Math.max(y, -128), 127));
    }
    
    public static Object toNMSMapIcon(final MapCursor mapCursor) {
        return NMS.getInstance().toNMSMapIcon(mapCursor);
    }
    
    public static Object toNMSMapIconType(final MapCursor.Type type) {
        return NMS.getInstance().toNMSMapIconType(type);
    }
    
    public static boolean isRenderOnFrame(final MapCursor.Type type) {
        return NMS.getInstance().isRenderOnFrame(type);
    }
    
    public static Future<MapView> createMap(final World world) {
        return FutureUtils.callSyncMethod(() -> {
            final int worldNextId = NMS.getInstance().getNextAvailableMapId(world);
            final int ifNextId = ImageFrame.imageMapManager.getMaps().stream().flatMap(i -> i.getMapIds().stream()).mapToInt(i -> i).max().orElse(-1) + 1;
            final File worldDataFolder = new File(world.getWorldFolder(), "data");
            int worldDataNextId;
            if (worldDataFolder.exists() && worldDataFolder.isDirectory()) {
                worldDataNextId = Arrays.stream(worldDataFolder.listFiles()).map(f -> f.getName()).filter(s -> s.startsWith("map_")).map(s -> {
                    try {
                        return Integer.valueOf(Integer.parseInt(s.substring("map_".length(), s.indexOf("."))));
                    }
                    catch (final NumberFormatException e) {
                        return null;
                    }
                }).filter(s -> s != null).mapToInt(i -> i).max().orElse(-1) + 1;
            }
            else {
                worldDataNextId = 0;
            }
            final int id = Math.max(worldNextId, Math.max(ifNextId, worldDataNextId));
            return NMS.getInstance().getMapOrCreateMissing(world, id);
        });
    }
    
    public static Future<MapView> getMap(final int id) {
        return FutureUtils.callSyncMethod(() -> Bukkit.getMap(id));
    }
    
    public static Future<MapView> getMapOrCreateMissing(final World world, final int id) {
        return FutureUtils.callSyncMethod(() -> NMS.getInstance().getMapOrCreateMissing(world, id));
    }
    
    public static MutablePair<byte[], ArrayList<MapCursor>> bukkitRenderMap(final MapView mapView, final Player player) {
        return NMS.getInstance().bukkitRenderMap(mapView, player);
    }
    
    static {
        PALETTE_WHITE = MapPalette.matchColor(255, 255, 255);
        CARTESIAN_BLOCK_FACES = Collections.unmodifiableList((List<? extends BlockFace>)Arrays.asList(BlockFace.NORTH, BlockFace.EAST, BlockFace.SOUTH, BlockFace.WEST, BlockFace.UP, BlockFace.DOWN));
    }
}
