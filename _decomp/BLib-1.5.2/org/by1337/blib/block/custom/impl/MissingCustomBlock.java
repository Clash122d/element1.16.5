// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.custom.impl;

import org.bukkit.Location;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.block.PistonMoveReaction;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.block.BlockBreakEvent;
import org.jetbrains.annotations.Nullable;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.entity.Player;
import org.by1337.blib.BLib;
import org.by1337.blib.block.custom.data.CustomBlockData;
import org.bukkit.World;
import org.bukkit.Material;
import org.bukkit.block.data.BlockData;
import org.by1337.blib.util.SpacedNameKey;
import org.by1337.blib.block.custom.CustomBlock;

public class MissingCustomBlock extends CustomBlock
{
    private final SpacedNameKey id;
    
    public MissingCustomBlock(final SpacedNameKey id) {
        this.id = id;
    }
    
    @Override
    public SpacedNameKey getId() {
        return this.id;
    }
    
    @Override
    public BlockData createBlockData() {
        return Material.BARRIER.createBlockData();
    }
    
    @Override
    public CustomBlockData doPlace(final World world, final int x, final int y, final int z) {
        BLib.getApi().getMessage().warning("Unsafe doPlace");
        return CustomBlockData.create(this, world.getName(), x, y, z);
    }
    
    @Override
    public Status canBreak(final Player player, final CustomBlockData customBlockData) {
        return Status.DENY;
    }
    
    @Override
    public OperationStatus<CustomBlockData> onPlace(final BlockPlaceEvent event) {
        return OperationStatus.deny();
    }
    
    @Override
    public OperationStatus<CustomBlockData> place(final World world, final int x, final int y, final int z, @Nullable final Player player) {
        return OperationStatus.deny();
    }
    
    @Override
    public void remove(final CustomBlockData data) {
    }
    
    @Override
    public Status onBreak(final BlockBreakEvent event, final CustomBlockData data) {
        return Status.DENY;
    }
    
    @Override
    public ItemStack getItem() {
        return this.addNBT(new ItemStack(Material.BARRIER));
    }
    
    @Override
    public List<ItemStack> getDrop(final CustomBlockData data) {
        return List.of();
    }
    
    @Override
    public void onClick(final PlayerInteractEvent event, final CustomBlockData data) {
    }
    
    @Override
    public Status explode(final CustomBlockData data) {
        return Status.DENY;
    }
    
    @Override
    public Status onChange(final EntityChangeBlockEvent event, final CustomBlockData data) {
        return Status.DENY;
    }
    
    @Override
    public PistonMoveReaction getPistonMoveReaction() {
        return PistonMoveReaction.BLOCK;
    }
    
    @Override
    public void onMove(final BlockPistonExtendEvent event, final Location moveTo) {
    }
}
