// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import org.bukkit.event.block.BlockDropItemEvent;
import org.bukkit.entity.Item;
import org.bukkit.entity.Entity;
import org.bukkit.block.BlockState;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils.ParticleUtils;
import ru.cwcode.cwutils.numbers.Rand;
import org.bukkit.block.TileState;
import org.bukkit.block.Container;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleBuilder;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Block;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.customenchantments.Utils;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import java.util.LinkedList;
import com.destroystokyo.paper.block.TargetBlockInfo;
import org.bukkit.persistence.PersistentDataHolder;
import ru.cwcode.cwutils.persistent.PersistentHelper;
import ru.cwcode.tkach.customenchantments.Tags;
import dev.lone.itemsadder.api.CustomBlock;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import java.util.HashSet;
import org.bukkit.event.EventPriority;
import java.util.UUID;
import java.util.Set;
import ru.cwcode.tkach.customenchantments.config.Properties;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.event.block.BlockBreakEvent;

public class DrillBlockBreakHandler extends EventHandler<BlockBreakEvent>
{
    private static JavaPlugin plugin;
    private static Properties properties;
    public static int WIDE;
    Set<UUID> breakingNow;
    
    public DrillBlockBreakHandler() {
        super(BlockBreakEvent.class, EventPriority.HIGHEST);
        this.breakingNow = new HashSet<UUID>();
        this.filterScope("block_break_event_main_item");
    }
    
    @Override
    public void handleEvent(final BlockBreakEvent event, final int level, final ItemStack __, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        final Player player = event.getPlayer();
        if (this.breakingNow.contains(player.getUniqueId())) {
            return;
        }
        if (LavaTravellerMoveHandler.HANDLING_MOVE_EVENT.contains(player)) {
            return;
        }
        if (player.isSneaking()) {
            return;
        }
        final Material type = event.getBlock().getType();
        final float hardness = type.getHardness();
        final ItemStack tool = player.getInventory().getItemInMainHand();
        if (!type.isBlock() || hardness == 0.0f || !event.getBlock().isValidTool(tool)) {
            return;
        }
        if (CustomBlock.byAlreadyPlaced(event.getBlock()) != null) {
            return;
        }
        if (PersistentHelper.get((PersistentDataHolder)tool.getItemMeta(), Tags.DRILL_DISABLED, 0) == 1) {
            return;
        }
        final Block block = event.getBlock();
        final BlockFace targetBlockFace = player.getTargetBlockFace(7, TargetBlockInfo.FluidMode.NEVER).getOppositeFace();
        final List<Location> blocksToBreak = new LinkedList<Location>();
        final Location center = block.getLocation().toCenterLocation();
        final int deep = level - 1;
        for (int x = -DrillBlockBreakHandler.WIDE; x <= DrillBlockBreakHandler.WIDE; ++x) {
            for (int y = -DrillBlockBreakHandler.WIDE; y <= DrillBlockBreakHandler.WIDE; ++y) {
                for (int z = 0; z <= deep; ++z) {
                    if (x != 0 || y != 0 || z != 0) {
                        final Location location = center.clone().add(this.rotateVector(new Vector(x, y, z), targetBlockFace));
                        blocksToBreak.add(location);
                    }
                }
            }
        }
        final int brokenBlocks = this.tryToBreakBlocks(player, blocksToBreak, tool, hardness);
        Utils.subtractDurability(tool, brokenBlocks, DrillBlockBreakHandler.properties.getDrillUnbreakingModifier());
    }
    
    private int tryToBreakBlocks(final Player player, final List<Location> blocksToBreak, final ItemStack tool, final float hardness) {
        int broken = 0;
        try {
            this.breakingNow.add(player.getUniqueId());
            final List<ParticleBuilder> particleBuilderList = new ArrayList<ParticleBuilder>();
            for (final Location location : blocksToBreak) {
                final Block blockToBreak = location.getBlock();
                if (CustomBlock.byAlreadyPlaced(blockToBreak) != null) {
                    continue;
                }
                if (blockToBreak.getType().isEmpty()) {
                    continue;
                }
                if (blockToBreak.getState() instanceof Container) {
                    continue;
                }
                if (!blockToBreak.isValidTool(tool)) {
                    continue;
                }
                if (Math.abs(blockToBreak.getType().getHardness() - hardness) > DrillBlockBreakHandler.properties.getDrillMaxHardnessDifferent()) {
                    continue;
                }
                final BlockBreakEvent blockBreakEvent = new BlockBreakEvent(blockToBreak, player);
                blockBreakEvent.callEvent();
                if (blockBreakEvent.isCancelled()) {
                    continue;
                }
                final Block blockInstance = blockBreakEvent.getBlock();
                final BlockState state = blockInstance.getState();
                if (state instanceof TileState) {
                    blockToBreak.breakNaturally(tool, true);
                }
                else {
                    this.breakBlock(blockToBreak, tool, player);
                }
                final Location blockLocation = blockInstance.getLocation();
                for (double pY = 0.0; pY <= 1.0; pY += DrillBlockBreakHandler.properties.getDrillParticleStepY()) {
                    for (double pX = 0.0; pX <= 1.0; pX += DrillBlockBreakHandler.properties.getDrillParticleStepX()) {
                        for (double pZ = 0.0; pZ <= 1.0; pZ += DrillBlockBreakHandler.properties.getDrillParticleStepZ()) {
                            if (Rand.testChance(DrillBlockBreakHandler.properties.getDrillParticleChance())) {
                                particleBuilderList.add(new ParticleBuilder(DrillBlockBreakHandler.properties.getDrillParticleType()).setLocation(blockLocation.clone().add(pX, pY, pZ)));
                            }
                        }
                    }
                }
                ++broken;
            }
            ParticleUtils.sendBulkBuilders((Collection)particleBuilderList, player);
        }
        finally {
            this.breakingNow.remove(player.getUniqueId());
        }
        return broken;
    }
    
    private void breakBlock(final Block block, final ItemStack tool, final Player player) {
        final List<Item> originalItems = new ArrayList<Item>(block.getDrops(tool, (Entity)player).stream().map(itemStack -> player.getWorld().dropItemNaturally(block.getLocation(), itemStack)).toList());
        final ArrayList<Item> items = new ArrayList<Item>(originalItems);
        final BlockDropItemEvent dropItemsEvent = new BlockDropItemEvent(block, block.getState(), player, (List)items);
        dropItemsEvent.callEvent();
        if (dropItemsEvent.isCancelled()) {
            originalItems.forEach(Entity::remove);
        }
        originalItems.removeAll(items);
        originalItems.forEach(Entity::remove);
        block.setType(Material.AIR);
    }
    
    private Vector rotateVector(final Vector vector, final BlockFace direction) {
        return switch (direction) {
            case UP -> new Vector(vector.getX(), vector.getZ(), vector.getY());
            case DOWN -> new Vector(vector.getX(), -vector.getZ(), vector.getY());
            case NORTH -> new Vector(vector.getX(), vector.getY(), -vector.getZ());
            case SOUTH -> new Vector(-vector.getX(), vector.getY(), vector.getZ());
            case EAST -> new Vector(vector.getZ(), vector.getY(), -vector.getX());
            case WEST -> new Vector(-vector.getZ(), vector.getY(), vector.getX());
            default -> vector;
        };
    }
    
    static {
        DrillBlockBreakHandler.WIDE = 1;
    }
}
