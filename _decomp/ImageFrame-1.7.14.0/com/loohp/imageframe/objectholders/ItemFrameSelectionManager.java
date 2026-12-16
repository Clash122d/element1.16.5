// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import com.loohp.imageframe.utils.MapUtils;
import org.bukkit.map.MapView;
import java.util.IntSummaryStatistics;
import org.bukkit.util.Vector;
import org.bukkit.World;
import org.bukkit.block.Block;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Comparator;
import org.bukkit.util.BoundingBox;
import java.util.Collections;
import org.bukkit.Rotation;
import com.loohp.imageframe.utils.ItemFrameUtils;
import org.bukkit.block.BlockFace;
import java.util.Collection;
import org.bukkit.event.EventPriority;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.Plugin;
import com.loohp.imageframe.ImageFrame;
import org.bukkit.Bukkit;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.ItemFrame;
import java.util.Map;
import org.bukkit.entity.Player;
import java.util.Set;
import org.bukkit.event.Listener;

public class ItemFrameSelectionManager implements Listener, AutoCloseable
{
    private final Set<Player> inSelectionMode;
    private final Set<Player> cancelOffhand;
    private final Map<Player, ItemFrame> activeFirstCorners;
    private final Map<CommandSender, SelectedItemFrameResult> confirmedSelection;
    
    public ItemFrameSelectionManager() {
        this.inSelectionMode = (Set<Player>)ConcurrentHashMap.newKeySet();
        this.cancelOffhand = (Set<Player>)ConcurrentHashMap.newKeySet();
        this.activeFirstCorners = new ConcurrentHashMap<Player, ItemFrame>();
        this.confirmedSelection = new ConcurrentHashMap<CommandSender, SelectedItemFrameResult>();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)ImageFrame.plugin);
    }
    
    public void close() {
        HandlerList.unregisterAll((Listener)this);
    }
    
    public void setInSelection(final CommandSender sender, final boolean value) {
        if (sender instanceof Player) {
            final Player player = (Player)sender;
            if (value) {
                this.confirmedSelection.remove(player);
                this.activeFirstCorners.remove(player);
                this.inSelectionMode.add(player);
            }
            else {
                this.activeFirstCorners.remove(player);
                this.inSelectionMode.remove(player);
            }
        }
    }
    
    public boolean isInSelection(final CommandSender sender) {
        return sender instanceof Player && this.inSelectionMode.contains(sender);
    }
    
    public SelectedItemFrameResult getConfirmedSelections(final CommandSender sender) {
        return this.confirmedSelection.get(sender);
    }
    
    public SelectedItemFrameResult clearConfirmedSelections(final CommandSender sender) {
        if (sender instanceof Player) {
            final Player player = (Player)sender;
            this.activeFirstCorners.remove(player);
            this.inSelectionMode.remove(player);
        }
        return this.confirmedSelection.remove(sender);
    }
    
    @EventHandler
    public void onQuit(final PlayerQuitEvent event) {
        this.clearConfirmedSelections((CommandSender)event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onInteractEntity(final PlayerInteractEntityEvent event) {
        final Player player = event.getPlayer();
        final boolean isOffhand = event.getHand().equals((Object)EquipmentSlot.OFF_HAND);
        if (isOffhand && this.cancelOffhand.contains(player)) {
            event.setCancelled(true);
            return;
        }
        if (!this.inSelectionMode.contains(player)) {
            return;
        }
        final Entity entity = event.getRightClicked();
        if (!(entity instanceof ItemFrame)) {
            return;
        }
        event.setCancelled(true);
        if (isOffhand) {
            return;
        }
        final ItemFrame selection = this.activeFirstCorners.remove(player);
        if (selection == null) {
            this.activeFirstCorners.put(player, (ItemFrame)entity);
            player.sendMessage(ImageFrame.messageSelectionCorner1);
        }
        else {
            player.sendMessage(ImageFrame.messageSelectionCorner2);
            this.inSelectionMode.remove(player);
            this.cancelOffhand.add(player);
            Scheduler.runTaskLater((Plugin)ImageFrame.plugin, () -> this.cancelOffhand.remove(player), 1L, (Entity)player);
            final SelectedItemFrameResult result = this.getSelectedItemFrames(player.getLocation().getYaw(), selection, (ItemFrame)entity);
            if (result == null) {
                player.sendMessage(ImageFrame.messageSelectionInvalid);
            }
            else if (result.isOverSize()) {
                player.sendMessage(ImageFrame.messageSelectionOversize.replace("{MaxSize}", ImageFrame.mapMaxSize + ""));
            }
            else {
                this.confirmedSelection.put((CommandSender)player, result);
                player.sendMessage(ImageFrame.messageSelectionSuccess.replace("{Width}", result.getWidth() + "").replace("{Height}", result.getHeight() + ""));
            }
        }
    }
    
    public boolean applyDirectItemFrameSelection(final CommandSender sender, final float yaw, final BlockPosition pos1, final BlockPosition pos2) {
        final Collection<Entity> pos1Entity = pos1.getWorld().getNearbyEntities(pos1.toBoundingBox());
        final Collection<Entity> pos2Entity = pos2.getWorld().getNearbyEntities(pos2.toBoundingBox());
        final MutablePair<ItemFrame, ItemFrame> pair = pos1Entity.stream().filter(e -> e instanceof ItemFrame).map(e -> {
            final ItemFrame i = (ItemFrame)e;
            final BlockFace facing = i.getAttachedFace();
            return (MutablePair)pos2Entity.stream().filter(e2 -> e2 instanceof ItemFrame && ((ItemFrame)e2).getAttachedFace().equals((Object)facing)).findFirst().map(e2 -> new MutablePair((F)i, (S)e2)).orElse(null);
        }).filter(p -> p != null).findFirst().orElse(null);
        if (pair == null) {
            sender.sendMessage(ImageFrame.messageSelectionInvalid);
            return false;
        }
        final SelectedItemFrameResult result = this.getSelectedItemFrames(yaw, pair.getFirst(), pair.getSecond());
        if (result == null) {
            sender.sendMessage(ImageFrame.messageSelectionInvalid);
        }
        else {
            if (!result.isOverSize()) {
                this.confirmedSelection.put(sender, result);
                sender.sendMessage(ImageFrame.messageSelectionSuccess.replace("{Width}", result.getWidth() + "").replace("{Height}", result.getHeight() + ""));
                return true;
            }
            sender.sendMessage(ImageFrame.messageSelectionOversize.replace("{MaxSize}", ImageFrame.mapMaxSize + ""));
        }
        return false;
    }
    
    public SelectedItemFrameResult getSelectedItemFrames(final float yaw, final ItemFrame left, final ItemFrame right) {
        if (left == null || right == null) {
            return null;
        }
        if (left.equals((Object)right)) {
            Rotation rotation;
            if (ItemFrameUtils.isOnWalls(left)) {
                rotation = Rotation.NONE;
            }
            else {
                rotation = ItemFrameUtils.getClosestMapRotation(yaw + (ItemFrameUtils.isOnCeiling(left) ? 180.0f : 0.0f));
            }
            return SelectedItemFrameResult.result(Collections.singletonList(left), 1, 1, rotation, false);
        }
        if (!left.getAttachedFace().equals((Object)right.getAttachedFace())) {
            return null;
        }
        final Block leftBlock = left.getLocation().getBlock();
        final Block rightBlock = right.getLocation().getBlock();
        if (leftBlock.getX() != rightBlock.getX() && leftBlock.getY() != rightBlock.getY() && leftBlock.getZ() != rightBlock.getZ()) {
            return null;
        }
        final BoundingBox boundingBox = BoundingBox.of(leftBlock, rightBlock);
        final boolean oversize = Math.round(boundingBox.getVolume()) > ImageFrame.mapMaxSize;
        final World world = left.getWorld();
        final BlockFace facing = left.getFacing();
        Rotation rotation2;
        Comparator<ItemFrame> comparator = null;
        ToIntFunction<ItemFrame> heightFunction = null;
        if (ItemFrameUtils.isOnWalls(left)) {
            rotation2 = Rotation.NONE;
            final Vector vector = facing.getDirection().rotateAroundY(Math.toRadians(90.0));
            comparator = Comparator.comparingDouble(each -> each.getLocation().getY()).reversed();
            if (Math.abs(vector.getX()) > 1.0E-6) {
                if (vector.getX() < 0.0) {
                    comparator = comparator.thenComparing(Comparator.comparingDouble(each -> each.getLocation().getX()).reversed());
                }
                else {
                    comparator = comparator.thenComparingDouble(each -> each.getLocation().getX());
                }
            }
            else if (vector.getZ() < 0.0) {
                comparator = comparator.thenComparing(Comparator.comparingDouble(each -> each.getLocation().getZ()).reversed());
            }
            else {
                comparator = comparator.thenComparingDouble(each -> each.getLocation().getZ());
            }
            heightFunction = (each -> each.getLocation().getBlockY());
        }
        else {
            rotation2 = ItemFrameUtils.getClosestMapRotation(yaw);
            if (ItemFrameUtils.isOnCeiling(left)) {
                switch (rotation2) {
                    case NONE:
                    case FLIPPED: {
                        comparator = Comparator.comparingDouble(each -> each.getLocation().getZ()).reversed();
                        comparator = comparator.thenComparingDouble(each -> each.getLocation().getX());
                        heightFunction = (each -> each.getLocation().getBlockZ());
                        break;
                    }
                    case CLOCKWISE_45:
                    case FLIPPED_45: {
                        comparator = Comparator.comparingDouble(each -> each.getLocation().getX());
                        comparator = comparator.thenComparingDouble(each -> each.getLocation().getZ());
                        heightFunction = (each -> each.getLocation().getBlockX());
                        rotation2 = rotation2.rotateCounterClockwise().rotateCounterClockwise();
                        break;
                    }
                    case CLOCKWISE:
                    case COUNTER_CLOCKWISE: {
                        comparator = Comparator.comparingDouble(each -> each.getLocation().getZ());
                        comparator = comparator.thenComparing(Comparator.comparingDouble(each -> each.getLocation().getX()).reversed());
                        heightFunction = (each -> each.getLocation().getBlockZ());
                        break;
                    }
                    case CLOCKWISE_135:
                    case COUNTER_CLOCKWISE_45: {
                        comparator = Comparator.comparingDouble(each -> each.getLocation().getX()).reversed();
                        comparator = comparator.thenComparing(Comparator.comparingDouble(each -> each.getLocation().getZ()).reversed());
                        heightFunction = (each -> each.getLocation().getBlockX());
                        rotation2 = rotation2.rotateCounterClockwise().rotateCounterClockwise();
                        break;
                    }
                    default: {
                        throw new RuntimeException("invalid rotation for maps on item frames: " + rotation2.name());
                    }
                }
            }
            else {
                switch (rotation2) {
                    case NONE:
                    case FLIPPED: {
                        comparator = Comparator.comparingDouble(each -> each.getLocation().getZ());
                        comparator = comparator.thenComparingDouble(each -> each.getLocation().getX());
                        heightFunction = (each -> each.getLocation().getBlockZ());
                        break;
                    }
                    case CLOCKWISE_45:
                    case FLIPPED_45: {
                        comparator = Comparator.comparingDouble(each -> each.getLocation().getX()).reversed();
                        comparator = comparator.thenComparingDouble(each -> each.getLocation().getZ());
                        heightFunction = (each -> each.getLocation().getBlockX());
                        break;
                    }
                    case CLOCKWISE:
                    case COUNTER_CLOCKWISE: {
                        comparator = Comparator.comparingDouble(each -> each.getLocation().getZ()).reversed();
                        comparator = comparator.thenComparing(Comparator.comparingDouble(each -> each.getLocation().getX()).reversed());
                        heightFunction = (each -> each.getLocation().getBlockZ());
                        break;
                    }
                    case CLOCKWISE_135:
                    case COUNTER_CLOCKWISE_45: {
                        comparator = Comparator.comparingDouble(each -> each.getLocation().getX());
                        comparator = comparator.thenComparing(Comparator.comparingDouble(each -> each.getLocation().getZ()).reversed());
                        heightFunction = (each -> each.getLocation().getBlockX());
                        break;
                    }
                    default: {
                        throw new RuntimeException("invalid rotation for maps on item frames: " + rotation2.name());
                    }
                }
            }
        }
        final List<ItemFrame> itemFrames = world.getNearbyEntities(boundingBox, e -> e instanceof ItemFrame && e.getFacing().equals((Object)facing)).stream().map(each -> (ItemFrame)each).sorted((Comparator<? super Object>)comparator).collect((Collector<? super Object, ?, List<ItemFrame>>)Collectors.toList());
        final IntSummaryStatistics statistics = itemFrames.stream().mapToInt((ToIntFunction<? super Object>)heightFunction).summaryStatistics();
        final int height = statistics.getMax() - statistics.getMin() + 1;
        final int width = itemFrames.size() / height;
        if (itemFrames.size() != width * height) {
            return null;
        }
        return SelectedItemFrameResult.result(itemFrames, width, height, rotation2, oversize);
    }
    
    public static class SelectedItemFrameResult
    {
        private final List<ItemFrame> itemFrames;
        private final int width;
        private final int height;
        private final Rotation rotation;
        private final boolean overSize;
        
        public static SelectedItemFrameResult result(final List<ItemFrame> itemFrames, final int width, final int height, final Rotation rotation, final boolean overSize) {
            return new SelectedItemFrameResult(itemFrames, width, height, rotation, overSize);
        }
        
        private SelectedItemFrameResult(final List<ItemFrame> itemFrames, final int width, final int height, final Rotation rotation, final boolean overSize) {
            this.itemFrames = itemFrames;
            this.width = width;
            this.height = height;
            this.rotation = rotation;
            this.overSize = overSize;
        }
        
        public List<ItemFrame> getItemFrames() {
            return this.itemFrames;
        }
        
        public List<MapView> getMapViews() {
            return this.itemFrames.stream().map(each -> MapUtils.getItemMapView(each.getItem())).collect((Collector<? super Object, ?, List<MapView>>)Collectors.toList());
        }
        
        public int getWidth() {
            return this.width;
        }
        
        public int getHeight() {
            return this.height;
        }
        
        public Rotation getRotation() {
            return this.rotation;
        }
        
        public boolean isOverSize() {
            return this.overSize;
        }
    }
}
