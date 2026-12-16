// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_18_R2;

import net.minecraft.world.level.material.EnumPistonReaction;
import net.minecraft.world.level.block.entity.TileEntity;
import java.util.Objects;
import net.minecraft.nbt.NBTTagCompound;
import java.util.function.Supplier;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_18_R2.nbt.PaperweightLazyCompoundTag;
import com.google.common.base.Suppliers;
import net.minecraft.world.level.block.ITileEntity;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.BlockAccessAir;
import com.sk89q.util.ReflectionUtil;
import com.sk89q.worldedit.bukkit.adapter.Refraction;
import net.minecraft.world.level.block.state.BlockBase;
import com.sk89q.jnbt.CompoundTag;
import org.bukkit.craftbukkit.v1_18_R2.block.data.CraftBlockData;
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
        this(block, block.n());
    }
    
    public PaperweightBlockMaterial(final Block block, final IBlockData blockState) {
        this.block = block;
        this.blockState = blockState;
        this.material = blockState.c();
        this.craftBlockData = CraftBlockData.fromData(blockState);
        this.craftMaterial = this.craftBlockData.getMaterial();
        final BlockBase.Info blockInfo = ReflectionUtil.getField(BlockBase.class, block, Refraction.pickName("properties", "aO"));
        this.isTranslucent = !ReflectionUtil.getField(BlockBase.Info.class, blockInfo, Refraction.pickName("canOcclude", "n"));
        this.opacity = blockState.b((IBlockAccess)BlockAccessAir.a, BlockPosition.b);
        final TileEntity tileEntity = (block instanceof ITileEntity) ? ((ITileEntity)block).a(BlockPosition.b, blockState) : null;
        CompoundTag tile;
        if (tileEntity == null) {
            tile = null;
        }
        else {
            final TileEntity obj;
            tile = new PaperweightLazyCompoundTag((Supplier<NBTTagCompound>)Suppliers.memoize(obj::n));
            obj = tileEntity;
            Objects.requireNonNull(obj);
        }
        this.tile = tile;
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
        return this.blockState.g();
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
        return this.blockState.i();
    }
    
    @Override
    public boolean isLiquid() {
        return this.material.a();
    }
    
    @Override
    public boolean isSolid() {
        return this.material.b();
    }
    
    @Override
    public float getHardness() {
        return this.craftBlockData.getState().k;
    }
    
    @Override
    public float getResistance() {
        return this.block.f();
    }
    
    @Override
    public float getSlipperiness() {
        return this.block.i();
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
        return this.material.g() == EnumPistonReaction.b;
    }
    
    @Override
    public boolean isUnpushable() {
        return this.material.g() == EnumPistonReaction.c;
    }
    
    @Override
    public boolean isTicksRandomly() {
        return this.block.e_(this.blockState);
    }
    
    @Override
    public boolean isMovementBlocker() {
        return this.material.b();
    }
    
    @Override
    public boolean isBurnable() {
        return this.material.d();
    }
    
    @Override
    public boolean isToolRequired() {
        return false;
    }
    
    @Override
    public boolean isReplacedDuringPlacement() {
        return this.material.e();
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
        return this.material.h().ak;
    }
}
