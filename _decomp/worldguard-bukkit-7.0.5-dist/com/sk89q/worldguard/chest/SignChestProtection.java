// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.chest;

import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldedit.util.Location;

public abstract class SignChestProtection implements ChestProtection
{
    public abstract Boolean isProtectedSign(final Location p0, final LocalPlayer p1);
    
    @Override
    public boolean isProtected(final Location location, final LocalPlayer player) {
        final BlockState blockState = location.getExtent().getBlock(location.toVector().toBlockPoint());
        if (this.isChest(blockState.getBlockType())) {
            return this.isProtectedSignAround(location.setY(location.getY() - 1.0), player);
        }
        if (blockState.getBlockType() == BlockTypes.SIGN) {
            return this.isProtectedSignAndChestBinary(location, player);
        }
        final Boolean res = this.isProtectedSign(location.setY(location.getY() + 1.0), player);
        return res != null && res;
    }
    
    @Override
    public boolean isProtectedPlacement(final Location block, final LocalPlayer player) {
        return this.isProtectedSignAround(block, player);
    }
    
    private boolean isProtectedSignAround(final Location searchBlock, final LocalPlayer player) {
        Location side = searchBlock;
        Boolean res = this.isProtectedSign(side, player);
        if (res != null && res) {
            return res;
        }
        side = searchBlock.setX(searchBlock.getX() - 1.0);
        res = this.isProtectedSignAndChest(side, player);
        if (res != null && res) {
            return res;
        }
        side = searchBlock.setX(searchBlock.getX() + 1.0);
        res = this.isProtectedSignAndChest(side, player);
        if (res != null && res) {
            return res;
        }
        side = searchBlock.setZ(searchBlock.getZ() - 1.0);
        res = this.isProtectedSignAndChest(side, player);
        if (res != null && res) {
            return res;
        }
        side = searchBlock.setZ(searchBlock.getZ() + 1.0);
        res = this.isProtectedSignAndChest(side, player);
        return res != null && res && res;
    }
    
    private Boolean isProtectedSignAndChest(final Location block, final LocalPlayer player) {
        if (!this.isChest(block.getExtent().getBlock(block.setY(block.getY() + 1.0).toVector().toBlockPoint()).getBlockType())) {
            return null;
        }
        return this.isProtectedSign(block, player);
    }
    
    private boolean isProtectedSignAndChestBinary(final Location block, final LocalPlayer player) {
        final Boolean res = this.isProtectedSignAndChest(block, player);
        return res != null && res;
    }
    
    @Override
    public boolean isAdjacentChestProtected(final Location searchBlock, final LocalPlayer player) {
        Location side = searchBlock;
        boolean res = this.isProtected(side, player);
        if (res) {
            return res;
        }
        side = searchBlock.setX(searchBlock.getX() - 1.0);
        res = this.isProtected(side, player);
        if (res) {
            return res;
        }
        side = searchBlock.setX(searchBlock.getX() + 1.0);
        res = this.isProtected(side, player);
        if (res) {
            return res;
        }
        side = searchBlock.setZ(searchBlock.getZ() - 1.0);
        res = this.isProtected(side, player);
        if (res) {
            return res;
        }
        side = searchBlock.setZ(searchBlock.getZ() + 1.0);
        res = this.isProtected(side, player);
        return res && res;
    }
}
