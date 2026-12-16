// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.custom.impl;

import org.bukkit.inventory.meta.ItemMeta;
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
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.Directional;
import org.bukkit.Material;
import org.bukkit.block.data.BlockData;
import org.by1337.blib.util.SpacedNameKey;
import org.by1337.blib.block.custom.CustomBlock;

public class CustomBlockExample extends CustomBlock
{
    @Override
    public SpacedNameKey getId() {
        return new SpacedNameKey("blib", "example");
    }
    
    @Override
    public BlockData createBlockData() {
        final BlockData blockData = Material.PINK_SHULKER_BOX.createBlockData();
        if (blockData instanceof final Directional directional) {
            directional.setFacing(BlockFace.UP);
        }
        return blockData;
    }
    
    @Override
    public CustomBlockData doPlace(final World world, final int x, final int y, final int z) {
        BLib.getApi().getMessage().log("CustomBlockExample#doPlace");
        return CustomBlockData.create(this, world.getName(), x, y, z);
    }
    
    @Override
    public Status canBreak(final Player player, final CustomBlockData customBlockData) {
        BLib.getApi().getMessage().log("CustomBlockExample#canBreak");
        return Status.ALLOW;
    }
    
    @Override
    public OperationStatus<CustomBlockData> onPlace(final BlockPlaceEvent event) {
        BLib.getApi().getMessage().log("CustomBlockExample#doPlace");
        return new OperationStatus<CustomBlockData>(Status.ALLOW, CustomBlockData.create(this, event.getBlockPlaced().getLocation()));
    }
    
    @Override
    public OperationStatus<CustomBlockData> place(final World world, final int x, final int y, final int z, @Nullable final Player player) {
        BLib.getApi().getMessage().log("CustomBlockExample#place");
        world.getBlockAt(x, y, z).setBlockData(this.createBlockData());
        return new OperationStatus<CustomBlockData>(Status.ALLOW, CustomBlockData.create(this, world.getName(), x, y, z));
    }
    
    @Override
    public void remove(final CustomBlockData data) {
        BLib.getApi().getMessage().log("CustomBlockExample#remove");
    }
    
    @Override
    public Status onBreak(final BlockBreakEvent event, final CustomBlockData data) {
        BLib.getApi().getMessage().log("CustomBlockExample#remove");
        return Status.ALLOW;
    }
    
    @Override
    public ItemStack getItem() {
        BLib.getApi().getMessage().log("CustomBlockExample#getItem");
        final ItemStack itemStack = new ItemStack(Material.PINK_SHULKER_BOX);
        itemStack.editMeta(m -> m.displayName(BLib.getApi().getMessage().componentBuilder("&cCustom shulker box")));
        return this.addNBT(itemStack);
    }
    
    @Override
    public List<ItemStack> getDrop(final CustomBlockData data) {
        BLib.getApi().getMessage().log("CustomBlockExample#getDrop");
        return List.of(this.getItem());
    }
    
    @Override
    public void onClick(final PlayerInteractEvent event, final CustomBlockData data) {
        BLib.getApi().getMessage().log("CustomBlockExample#onClick");
    }
    
    @Override
    public Status explode(final CustomBlockData data) {
        BLib.getApi().getMessage().log("CustomBlockExample#explode");
        return Status.DENY;
    }
    
    @Override
    public Status onChange(final EntityChangeBlockEvent event, final CustomBlockData data) {
        BLib.getApi().getMessage().log("CustomBlockExample#onChange");
        return Status.DENY;
    }
    
    @Override
    public PistonMoveReaction getPistonMoveReaction() {
        BLib.getApi().getMessage().log("CustomBlockExample#getPistonMoveReaction");
        return PistonMoveReaction.BLOCK;
    }
    
    @Override
    public void onMove(final BlockPistonExtendEvent event, final Location moveTo) {
        BLib.getApi().getMessage().log("CustomBlockExample#onMove");
    }
}
