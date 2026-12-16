// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.spigot.connector.container;

import com.sekwah.advancedportals.core.portal.AdvancedPortal;
import org.bukkit.block.BlockState;
import org.bukkit.block.EndGateway;
import org.bukkit.Axis;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.Block;
import org.bukkit.block.data.Orientable;
import com.sekwah.advancedportals.core.data.BlockAxis;
import org.bukkit.Material;
import com.sekwah.advancedportals.core.serializeddata.BlockLocation;
import org.bukkit.World;
import com.sekwah.advancedportals.core.connector.containers.WorldContainer;

public class SpigotWorldContainer implements WorldContainer
{
    private final World world;
    private static boolean endGatewaySetAgeExists;
    
    public SpigotWorldContainer(final World world) {
        this.world = world;
    }
    
    @Override
    public void setBlock(final BlockLocation location, final String material) {
        final Material mat = Material.getMaterial(material, false);
        if (mat != null) {
            this.world.getBlockAt(location.getPosX(), location.getPosY(), location.getPosZ()).setType(mat);
        }
    }
    
    @Override
    public String getBlock(final BlockLocation location) {
        return this.world.getBlockAt(location.getPosX(), location.getPosY(), location.getPosZ()).getType().toString();
    }
    
    @Override
    public BlockAxis getBlockAxis(final BlockLocation location) {
        final Block block = this.world.getBlockAt(location.getPosX(), location.getPosY(), location.getPosZ());
        final BlockData blockData;
        final BlockData matData = blockData = block.getState().getBlockData();
        if (blockData instanceof final Orientable rotatable) {
            try {
                return BlockAxis.valueOf(rotatable.getAxis().toString());
            }
            catch (final IllegalArgumentException e) {
                return null;
            }
        }
        return null;
    }
    
    @Override
    public void setBlockAxis(final BlockLocation location, final BlockAxis axis) {
        final Block block = this.world.getBlockAt(location.getPosX(), location.getPosY(), location.getPosZ());
        final BlockData blockData;
        final BlockData matData = blockData = block.getState().getBlockData();
        if (blockData instanceof final Orientable rotatable) {
            rotatable.setAxis(Axis.valueOf(axis.toString()));
            block.setBlockData((BlockData)rotatable);
        }
    }
    
    @Override
    public void disableBeacon(final BlockLocation location) {
        if (!SpigotWorldContainer.endGatewaySetAgeExists) {
            return;
        }
        final Block block = this.world.getBlockAt(location.getPosX(), location.getPosY(), location.getPosZ());
        final Material blockType = block.getType();
        if (blockType == Material.END_GATEWAY) {
            final BlockState state = block.getState();
            if (state instanceof final EndGateway endGateway) {
                endGateway.setAge(Long.MIN_VALUE);
                endGateway.update();
            }
        }
    }
    
    @Override
    public void disableBeacon(final AdvancedPortal portal) {
        if (!SpigotWorldContainer.endGatewaySetAgeExists) {
            return;
        }
        final BlockLocation maxLoc = portal.getMaxLoc();
        final BlockLocation minLoc = portal.getMinLoc();
        for (int x = minLoc.getPosX(); x <= maxLoc.getPosX(); ++x) {
            for (int y = minLoc.getPosY(); y <= maxLoc.getPosY(); ++y) {
                for (int z = minLoc.getPosZ(); z <= maxLoc.getPosZ(); ++z) {
                    final Block block = this.world.getBlockAt(x, y, z);
                    if (block.getType() == Material.END_GATEWAY) {
                        final EndGateway tileState = (EndGateway)block.getState();
                        tileState.setAge(Long.MIN_VALUE);
                        tileState.update();
                    }
                }
            }
        }
    }
    
    static {
        try {
            SpigotWorldContainer.endGatewaySetAgeExists = (EndGateway.class.getMethod("setAge", Long.TYPE) != null);
        }
        catch (final NoSuchMethodException e) {
            SpigotWorldContainer.endGatewaySetAgeExists = false;
        }
    }
}
