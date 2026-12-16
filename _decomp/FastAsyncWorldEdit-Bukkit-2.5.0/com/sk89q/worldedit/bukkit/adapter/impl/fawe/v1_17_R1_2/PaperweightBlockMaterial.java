// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_17_R1_2;

import net.minecraft.world.level.material.EnumPistonReaction;
import net.minecraft.world.level.block.entity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import java.util.function.Supplier;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_17_R1_2.nbt.PaperweightLazyCompoundTag;
import com.google.common.base.Suppliers;
import net.minecraft.world.level.block.ITileEntity;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.BlockAccessAir;
import com.sk89q.util.ReflectionUtil;
import com.sk89q.worldedit.bukkit.adapter.Refraction;
import net.minecraft.world.level.block.state.BlockBase;
import com.sk89q.jnbt.CompoundTag;
import org.bukkit.craftbukkit.v1_17_R1.block.data.CraftBlockData;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.block.Block;
import com.sk89q.worldedit.world.registry.BlockMaterial;

public class PaperweightBlockMaterial implements BlockMaterial
{
    private final Block block;
    private final IBlockData blockState;
    private final Material material;
    private final boolean isTranslucent;
    private final CraftBlockData craftBlockData;
    private final org.bukkit.Material craftMaterial;
    private final int opacity;
    private final CompoundTag tile;
    
    public PaperweightBlockMaterial(final Block block) {
        this(block, block.getBlockData());
    }
    
    public PaperweightBlockMaterial(final Block block, final IBlockData blockState) {
        this.block = block;
        this.blockState = blockState;
        this.material = blockState.getMaterial();
        this.craftBlockData = CraftBlockData.fromData(blockState);
        this.craftMaterial = this.craftBlockData.getMaterial();
        final BlockBase.Info blockInfo = ReflectionUtil.getField(BlockBase.class, block, Refraction.pickName("properties", "aP"));
        this.isTranslucent = !ReflectionUtil.getField(BlockBase.Info.class, blockInfo, Refraction.pickName("canOcclude", "n"));
        this.opacity = blockState.b((IBlockAccess)BlockAccessAir.a, BlockPosition.b);
        final TileEntity tileEntity = (block instanceof ITileEntity) ? ((ITileEntity)block).createTile(BlockPosition.b, blockState) : null;
        this.tile = ((tileEntity == null) ? null : new PaperweightLazyCompoundTag((Supplier<NBTTagCompound>)Suppliers.memoize(() -> tileEntity.save(new NBTTagCompound()))));
    }
    
    public Block getBlock() {
        return this.block;
    }
    
    public IBlockData getState() {
        return this.blockState;
    }
    
    public CraftBlockData getCraftBlockData() {
        return this.craftBlockData;
    }
    
    public Material getMaterial() {
        return this.material;
    }
    
    @Override
    public boolean isAir() {
        return this.blockState.isAir();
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
        return this.blockState.isPowerSource();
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
        return this.craftBlockData.getState().k;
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
        return this.blockState.f();
    }
    
    @Override
    public int getLightOpacity() {
        return this.opacity;
    }
    
    @Override
    public boolean isFragileWhenPushed() {
        return this.material.getPushReaction() == EnumPistonReaction.b;
    }
    
    @Override
    public boolean isUnpushable() {
        return this.material.getPushReaction() == EnumPistonReaction.c;
    }
    
    @Override
    public boolean isTicksRandomly() {
        return this.block.isTicking(this.blockState);
    }
    
    @Override
    public boolean isMovementBlocker() {
        return this.material.isBuildable();
    }
    
    @Override
    public boolean isBurnable() {
        return this.material.isBurnable();
    }
    
    @Override
    public boolean isToolRequired() {
        return false;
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
        return this.block instanceof ITileEntity;
    }
    
    @Override
    public CompoundTag getDefaultTile() {
        return this.tile;
    }
    
    @Override
    public int getMapColor() {
        return this.material.h().al;
    }
}
