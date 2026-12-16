// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe;

import net.minecraft.server.v1_16_R3.EnumPistonReaction;
import net.minecraft.server.v1_16_R3.TileEntity;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import java.util.function.Supplier;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.nbt.LazyCompoundTag_1_16_5;
import com.google.common.base.Suppliers;
import net.minecraft.server.v1_16_R3.ITileEntity;
import net.minecraft.server.v1_16_R3.IBlockAccess;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.BlockAccessAir;
import com.sk89q.util.ReflectionUtil;
import net.minecraft.server.v1_16_R3.BlockBase;
import com.sk89q.jnbt.CompoundTag;
import org.bukkit.craftbukkit.v1_16_R3.block.data.CraftBlockData;
import net.minecraft.server.v1_16_R3.Material;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.minecraft.server.v1_16_R3.Block;
import com.sk89q.worldedit.world.registry.BlockMaterial;

public class BlockMaterial_1_16_5 implements BlockMaterial
{
    private final Block block;
    private final IBlockData defaultState;
    private final Material material;
    private final boolean isTranslucent;
    private final CraftBlockData craftBlockData;
    private final org.bukkit.Material craftMaterial;
    private final int opacity;
    private final CompoundTag tile;
    
    public BlockMaterial_1_16_5(final Block block) {
        this(block, block.getBlockData());
    }
    
    public BlockMaterial_1_16_5(final Block block, final IBlockData defaultState) {
        this.block = block;
        this.defaultState = defaultState;
        this.material = defaultState.getMaterial();
        this.craftBlockData = CraftBlockData.fromData(defaultState);
        this.craftMaterial = this.craftBlockData.getMaterial();
        final BlockBase.Info blockInfo = ReflectionUtil.getField(BlockBase.class, block, "aB");
        this.isTranslucent = !ReflectionUtil.getField(BlockBase.Info.class, blockInfo, "n");
        this.opacity = defaultState.b((IBlockAccess)BlockAccessAir.INSTANCE, BlockPosition.ZERO);
        final TileEntity tileEntity = block.isTileEntity() ? ((ITileEntity)block).createTile((IBlockAccess)null) : null;
        this.tile = ((tileEntity == null) ? null : new LazyCompoundTag_1_16_5((Supplier<NBTTagCompound>)Suppliers.memoize(() -> tileEntity.save(new NBTTagCompound()))));
    }
    
    public Block getBlock() {
        return this.block;
    }
    
    public IBlockData getState() {
        return this.defaultState;
    }
    
    public CraftBlockData getCraftBlockData() {
        return this.craftBlockData;
    }
    
    public Material getMaterial() {
        return this.material;
    }
    
    @Override
    public boolean isAir() {
        return this.defaultState.isAir();
    }
    
    @Override
    public boolean isFullCube() {
        return this.craftMaterial.isOccluding();
    }
    
    @Override
    public boolean isOpaque() {
        return this.material.f();
    }
    
    @Override
    public boolean isPowerSource() {
        return this.defaultState.isPowerSource();
    }
    
    @Override
    public boolean isLiquid() {
        return this.material.isLiquid();
    }
    
    @Override
    public boolean isSolid() {
        return this.material.isBuildable();
    }
    
    @Override
    public float getHardness() {
        return this.craftBlockData.getState().strength;
    }
    
    @Override
    public float getResistance() {
        return this.block.getDurability();
    }
    
    @Override
    public float getSlipperiness() {
        return this.block.getFrictionFactor();
    }
    
    @Override
    public int getLightValue() {
        return this.defaultState.f();
    }
    
    @Override
    public int getLightOpacity() {
        return this.opacity;
    }
    
    @Override
    public boolean isFragileWhenPushed() {
        return this.material.getPushReaction() == EnumPistonReaction.DESTROY;
    }
    
    @Override
    public boolean isUnpushable() {
        return this.material.getPushReaction() == EnumPistonReaction.BLOCK;
    }
    
    @Override
    public boolean isTicksRandomly() {
        return this.block.isTicking(this.defaultState);
    }
    
    @Override
    public boolean isMovementBlocker() {
        return this.material.isSolid();
    }
    
    @Override
    public boolean isBurnable() {
        return this.material.isBurnable();
    }
    
    @Override
    public boolean isToolRequired() {
        return true;
    }
    
    @Override
    public boolean isReplacedDuringPlacement() {
        return this.material.isReplaceable();
    }
    
    @Override
    public boolean isTranslucent() {
        return this.isTranslucent;
    }
    
    @Override
    public boolean hasContainer() {
        return this.block instanceof ITileEntity;
    }
    
    @Override
    public boolean isTile() {
        return this.block.isTileEntity();
    }
    
    @Override
    public CompoundTag getDefaultTile() {
        return this.tile;
    }
    
    @Override
    public int getMapColor() {
        return this.material.h().rgb;
    }
}
