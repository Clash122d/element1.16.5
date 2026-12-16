// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar.pathfinder;

import org.bukkit.entity.LivingEntity;
import java.util.List;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.citizensnpcs.api.event.NPCOpenGateEvent;
import net.citizensnpcs.api.event.NPCOpenDoorEvent;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Location;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.block.BlockState;
import org.bukkit.Sound;
import org.bukkit.Material;
import org.bukkit.block.data.Openable;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.material.MaterialData;
import org.bukkit.block.data.BlockData;
import org.bukkit.material.Door;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.Bisected;
import net.citizensnpcs.api.util.SpigotUtil;
import org.bukkit.block.Block;

public class DoorExaminer implements BlockExaminer
{
    @Override
    public float getCost(final BlockSource source, final PathPoint point) {
        return 0.0f;
    }
    
    @Override
    public PassableState isPassable(final BlockSource source, final PathPoint point) {
        if (!MinecraftBlockExaminer.canStandOn(source.getMaterialAt(point.getVector().getBlockX(), point.getVector().getBlockY() - 1, point.getVector().getBlockZ()))) {
            return PassableState.IGNORE;
        }
        final Block in = source.getBlockAt(point.getVector());
        if ((MinecraftBlockExaminer.isDoor(in.getType()) && isBottomDoor(in)) || MinecraftBlockExaminer.isGate(in.getType())) {
            point.addCallback(new DoorOpener());
            return PassableState.PASSABLE;
        }
        return PassableState.IGNORE;
    }
    
    private static Block getCorrectDoor(final Block point) {
        if (SpigotUtil.isUsing1_13API()) {
            final BlockData bd = point.getBlockData();
            if (!(bd instanceof Bisected)) {
                return point;
            }
            return (((Bisected)bd).getHalf() == Bisected.Half.BOTTOM) ? point : point.getRelative(BlockFace.DOWN);
        }
        else {
            final MaterialData data = point.getState().getData();
            if (!(data instanceof Door)) {
                return point;
            }
            final Door door = (Door)data;
            final boolean bottom = !door.isTopHalf();
            return bottom ? point : point.getRelative(BlockFace.DOWN);
        }
    }
    
    private static boolean isBottomDoor(final Block point) {
        if (SpigotUtil.isUsing1_13API()) {
            final BlockData bd = point.getBlockData();
            return bd instanceof Bisected && ((Bisected)bd).getHalf() == Bisected.Half.BOTTOM;
        }
        final MaterialData data = point.getState().getData();
        if (!(data instanceof Door)) {
            return false;
        }
        final Door door = (Door)data;
        return !door.isTopHalf();
    }
    
    private static class DoorOpener implements PathPoint.PathCallback
    {
        private boolean opened;
        private static boolean SUPPORTS_SOUNDS;
        private static boolean SUPPORTS_SWING_ANIMATION;
        
        private void close(final NPC npc, Block point) {
            if (SpigotUtil.isUsing1_13API()) {
                final Openable open = (Openable)point.getBlockData();
                if (!open.isOpen()) {
                    return;
                }
                open.setOpen(false);
                point.setBlockData((BlockData)open);
                point.getState().update();
            }
            else {
                point = getCorrectDoor(point);
                final BlockState state = point.getState();
                final org.bukkit.material.Openable open2 = (org.bukkit.material.Openable)state.getData();
                if (!open2.isOpen()) {
                    return;
                }
                open2.setOpen(false);
                state.setData((MaterialData)open2);
                state.update();
            }
            if (DoorOpener.SUPPORTS_SOUNDS) {
                try {
                    final Sound sound = MinecraftBlockExaminer.isDoor(point.getType()) ? ((point.getType() == Material.IRON_DOOR) ? Sound.BLOCK_IRON_DOOR_CLOSE : Sound.BLOCK_WOODEN_DOOR_CLOSE) : Sound.BLOCK_FENCE_GATE_CLOSE;
                    point.getWorld().playSound(point.getLocation(), sound, 2.0f, 1.0f);
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                    DoorOpener.SUPPORTS_SOUNDS = false;
                }
            }
            this.tryArmSwing(npc);
        }
        
        @Override
        public void onReached(final NPC npc, final Block point) {
            final Location doorCentre = point.getLocation().add(0.5, 0.0, 0.5);
            new BukkitRunnable() {
                public void run() {
                    if (!npc.getNavigator().isNavigating()) {
                        if (DoorOpener.this.opened && npc.getStoredLocation().distance(doorCentre) <= 1.8) {
                            DoorOpener.this.close(npc, point);
                        }
                        this.cancel();
                        return;
                    }
                    if (npc.getStoredLocation().distance(doorCentre) > 1.8) {
                        DoorOpener.this.close(npc, point);
                        this.cancel();
                    }
                }
            }.runTaskTimer(CitizensAPI.getPlugin(), 3L, 1L);
        }
        
        private void open(final NPC npc, Block point) {
            if (SpigotUtil.isUsing1_13API()) {
                final Openable open = (Openable)point.getBlockData();
                if (open.isOpen()) {
                    return;
                }
                final Cancellable event = (Cancellable)(MinecraftBlockExaminer.isDoor(point.getType()) ? new NPCOpenDoorEvent(npc, point) : new NPCOpenGateEvent(npc, point));
                Bukkit.getPluginManager().callEvent((Event)event);
                if (event.isCancelled()) {
                    return;
                }
                open.setOpen(true);
                point.setBlockData((BlockData)open);
                point.getState().update();
            }
            else {
                point = getCorrectDoor(point);
                final BlockState state = point.getState();
                final org.bukkit.material.Openable open2 = (org.bukkit.material.Openable)state.getData();
                if (open2.isOpen()) {
                    return;
                }
                final Cancellable event2 = (Cancellable)(MinecraftBlockExaminer.isDoor(point.getType()) ? new NPCOpenDoorEvent(npc, point) : new NPCOpenGateEvent(npc, point));
                Bukkit.getPluginManager().callEvent((Event)event2);
                if (event2.isCancelled()) {
                    return;
                }
                open2.setOpen(true);
                state.setData((MaterialData)open2);
                state.update();
            }
            if (DoorOpener.SUPPORTS_SOUNDS) {
                try {
                    final Sound sound = MinecraftBlockExaminer.isDoor(point.getType()) ? ((point.getType() == Material.IRON_DOOR) ? Sound.BLOCK_IRON_DOOR_OPEN : Sound.BLOCK_WOODEN_DOOR_OPEN) : Sound.BLOCK_FENCE_GATE_OPEN;
                    point.getWorld().playSound(point.getLocation(), sound, 2.0f, 1.0f);
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                    DoorOpener.SUPPORTS_SOUNDS = false;
                }
            }
            this.tryArmSwing(npc);
        }
        
        @Override
        public void run(final NPC npc, final Block point, final List<Block> path, final int index) {
            if (this.opened) {
                return;
            }
            if (!MinecraftBlockExaminer.isDoor(point.getType()) && !MinecraftBlockExaminer.isGate(point.getType())) {
                return;
            }
            if (npc.getStoredLocation().distance(point.getLocation().add(0.5, 0.0, 0.5)) > 2.5) {
                return;
            }
            this.open(npc, point);
            this.opened = true;
        }
        
        private void tryArmSwing(final NPC npc) {
            if (DoorOpener.SUPPORTS_SWING_ANIMATION && npc.getEntity() instanceof LivingEntity) {
                try {
                    ((LivingEntity)npc.getEntity()).swingMainHand();
                }
                catch (final Exception ex) {
                    DoorOpener.SUPPORTS_SWING_ANIMATION = false;
                }
            }
        }
        
        static {
            DoorOpener.SUPPORTS_SOUNDS = true;
            DoorOpener.SUPPORTS_SWING_ANIMATION = true;
        }
    }
}
