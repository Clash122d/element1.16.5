// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import net.minecraft.world.level.block.LightBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.FluidType;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.world.level.IWorldReader;
import net.minecraft.world.level.block.BlockFluids;
import org.bukkit.craftbukkit.v1_17_R1.CraftWorld;
import org.bukkit.craftbukkit.v1_17_R1.event.CraftEventFactory;
import net.minecraft.world.level.block.state.properties.IBlockState;
import net.minecraft.world.level.block.BlockObserver;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.World;
import net.minecraft.world.level.GeneratorAccess;
import net.minecraft.core.BaseBlockPosition;
import net.minecraft.core.BlockPosition$MutableBlockPosition;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.context.ItemActionContext;
import org.apache.commons.lang.reflect.FieldUtils;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.item.context.BlockActionContext;
import net.minecraft.world.phys.MovingObjectPositionBlock;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.EnumHand;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.craftbukkit.v1_17_R1.CraftSound;
import org.bukkit.Sound;
import net.minecraft.world.level.chunk.Chunk;
import org.bukkit.Location;
import net.minecraft.world.level.block.entity.TileEntity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.level.chunk.Chunk$EnumTileEntityState;
import net.minecraft.world.level.block.entity.TileEntityMobSpawner;
import org.bukkit.craftbukkit.v1_17_R1.CraftChunk;
import net.minecraft.core.BlockPosition;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_17_R1.util.CraftMagicNumbers;
import org.bukkit.Material;
import net.minecraft.core.EnumDirection;
import net.minecraft.world.level.block.state.IBlockData;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = jR.class, version = Version.v1_17_R1)
public class jU implements jR
{
    IBlockData Hp;
    static final EnumDirection[] Hq;
    static final EnumDirection[] Hr;
    
    public jU() {
        this.Hp = CraftMagicNumbers.getBlock(Material.SPAWNER).getBlockData();
    }
    
    @Override
    public void f(final Block block, final eJ ej) {
        if (ej.uc == null) {
            ru.dU("Failed to place TILE block. Can't load placeable model obj.");
            return;
        }
        final Location location = block.getLocation();
        final BlockPosition blockPosition = new BlockPosition(location.getBlockX(), location.getBlockY(), location.getBlockZ());
        final Chunk handle = ((CraftChunk)block.getChunk()).getHandle();
        handle.setType(blockPosition, this.Hp, false);
        final TileEntityMobSpawner tileEntity = (TileEntityMobSpawner)handle.a(blockPosition, Chunk$EnumTileEntityState.a);
        if (tileEntity == null) {
            ru.dU("Failed to place TILE block, spawner is null: " + rR.M(location));
            return;
        }
        NBTTagCompound nbtTagCompound;
        if (ej.uc.hD() != null) {
            nbtTagCompound = (NBTTagCompound)ej.uc.hD();
        }
        else {
            nbtTagCompound = new NBTTagCompound();
            nbtTagCompound.setInt("RequiredPlayerRange", 0);
            nbtTagCompound.setInt("MaxNearbyEntities", 0);
            nbtTagCompound.setInt("MinSpawnDelay", 1337);
            nbtTagCompound.setInt("SpawnCount", 0);
            final NBTTagList list = new NBTTagList();
            final NBTTagCompound nbtTagCompound2 = new NBTTagCompound();
            final NBTTagCompound nbtTagCompound3 = new NBTTagCompound();
            nbtTagCompound2.setString("id", "minecraft:" + ej.getType().toString().toLowerCase());
            nbtTagCompound2.setByte("Count", (byte)1);
            final NBTTagCompound nbtTagCompound4 = new NBTTagCompound();
            nbtTagCompound4.setInt("CustomModelData", ej.bS());
            nbtTagCompound2.set("tag", (NBTBase)nbtTagCompound4);
            list.add((Object)nbtTagCompound3);
            list.add((Object)nbtTagCompound3);
            list.add((Object)nbtTagCompound3);
            list.add((Object)nbtTagCompound2);
            final NBTTagCompound nbtTagCompound5 = new NBTTagCompound();
            final NBTTagCompound nbtTagCompound6 = new NBTTagCompound();
            nbtTagCompound6.setString("id", "minecraft:armor_stand");
            nbtTagCompound6.setBoolean("Invisible", true);
            nbtTagCompound6.setBoolean("NoBasePlate", true);
            nbtTagCompound6.setBoolean("Marker", true);
            nbtTagCompound6.set("ArmorItems", (NBTBase)list);
            nbtTagCompound5.set("entity", (NBTBase)nbtTagCompound6);
            nbtTagCompound.remove("SpawnPotentials");
            nbtTagCompound.set("SpawnData", (NBTBase)nbtTagCompound5);
            ej.uc.b(nbtTagCompound);
        }
        tileEntity.load(nbtTagCompound);
        handle.setTileEntity((TileEntity)tileEntity);
    }
    
    @Override
    public Sound y(final Material material) {
        if (material == Material.AIR) {
            return null;
        }
        final net.minecraft.world.level.block.Block block = CraftMagicNumbers.getBlock(material);
        return CraftSound.getBukkit(block.getStepSound(block.getBlockData()).c());
    }
    
    @Override
    public Sound z(final Material material) {
        if (material == Material.AIR) {
            return null;
        }
        final net.minecraft.world.level.block.Block block = CraftMagicNumbers.getBlock(material);
        return CraftSound.getBukkit(block.getStepSound(block.getBlockData()).getPlaceSound());
    }
    
    @Override
    public Sound A(final Material material) {
        if (material == Material.AIR) {
            return null;
        }
        final net.minecraft.world.level.block.Block block = CraftMagicNumbers.getBlock(material);
        return CraftSound.getBukkit(block.getStepSound(block.getBlockData()).f());
    }
    
    @Override
    public Sound B(final Material material) {
        if (material == Material.AIR) {
            return null;
        }
        final net.minecraft.world.level.block.Block block = CraftMagicNumbers.getBlock(material);
        return CraftSound.getBukkit(block.getStepSound(block.getBlockData()).getStepSound());
    }
    
    @Override
    public Sound C(final Material material) {
        if (material == Material.AIR) {
            return null;
        }
        final net.minecraft.world.level.block.Block block = CraftMagicNumbers.getBlock(material);
        return CraftSound.getBukkit(block.getStepSound(block.getBlockData()).getFallSound());
    }
    
    @Override
    public boolean a(final Player player, final Location location, final Material material) {
        final net.minecraft.world.level.block.Block block = CraftMagicNumbers.getBlock(material);
        try {
            final EntityPlayer handle = ((CraftPlayer)player).getHandle();
            final BlockActionContext blockActionContext = new BlockActionContext((EntityHuman)handle, EnumHand.a, block.getItem().createItemStack(), new MovingObjectPositionBlock(new Vec3D(0.0, 0.0, 0.0), EnumDirection.a((Entity)handle)[0], new BlockPosition(location.getBlockX(), location.getBlockY(), location.getBlockZ()), false));
            FieldUtils.writeField((Object)blockActionContext, "a", (Object)true, true);
            return block.getItem().a((ItemActionContext)blockActionContext) != EnumInteractionResult.e;
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }
    
    @Override
    public void bf(final Block block) {
        final Chunk handle = ((CraftChunk)block.getChunk()).getHandle();
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        final IBlockData type = handle.getType(blockPosition);
        type.getBlock().tickAlways(type, handle.getWorld().getMinecraftWorld(), blockPosition, handle.getWorld().w);
    }
    
    @Override
    public void bg(final Block block) {
        final Chunk handle = ((CraftChunk)block.getChunk()).getHandle();
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        final IBlockData type = handle.getType(blockPosition);
        final BlockPosition$MutableBlockPosition blockPosition$MutableBlockPosition = new BlockPosition$MutableBlockPosition();
        final World world = handle.getWorld();
        for (final EnumDirection enumDirection : jU.Hq) {
            blockPosition$MutableBlockPosition.a((BaseBlockPosition)blockPosition, enumDirection);
            final IBlockData type2 = ((GeneratorAccess)world).getType((BlockPosition)blockPosition$MutableBlockPosition);
            final Material material = CraftMagicNumbers.getMaterial(type2.getBlock());
            if (material != Material.CHORUS_PLANT && material != Material.MUSHROOM_STEM && material != Material.BROWN_MUSHROOM_BLOCK) {
                if (material != Material.RED_MUSHROOM_BLOCK) {
                    net.minecraft.world.level.block.Block.a(type2, type2.updateState(enumDirection.opposite(), type, (GeneratorAccess)world, (BlockPosition)blockPosition$MutableBlockPosition, blockPosition), (GeneratorAccess)world, (BlockPosition)blockPosition$MutableBlockPosition, 0, 512);
                }
            }
        }
    }
    
    @Override
    public void bh(final Block block) {
        final Chunk handle = ((CraftChunk)block.getChunk()).getHandle();
        final WorldServer handle2 = ((CraftChunk)block.getChunk()).getCraftWorld().getHandle();
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        ((GeneratorAccess)handle2).getBlockTickList().a(blockPosition, (Object)handle.getType(blockPosition).getBlock(), 2);
    }
    
    @Override
    public void l(final Block block, final boolean b) {
        ((CraftChunk)block.getChunk()).getHandle().getType(new BlockPosition(block.getX(), block.getY(), block.getZ())).set((IBlockState)BlockObserver.b, (Comparable)b);
    }
    
    @Override
    public void bi(final Block block) {
        final Chunk handle = ((CraftChunk)block.getChunk()).getHandle();
        final WorldServer minecraftWorld = handle.getWorld().getMinecraftWorld();
        final WorldServer handle2 = ((CraftChunk)block.getChunk()).getCraftWorld().getHandle();
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        final IBlockData type = handle.getType(blockPosition);
        final net.minecraft.world.level.block.Block block2 = type.getBlock();
        ((GeneratorAccess)handle2).getBlockTickList().a(blockPosition, (Object)block2, 2);
        if (type.get((IBlockState)BlockObserver.b)) {
            if (CraftEventFactory.callRedstoneChange((World)minecraftWorld, blockPosition, 15, 0).getNewCurrent() != 0) {
                return;
            }
            minecraftWorld.setTypeAndData(blockPosition, (IBlockData)type.set((IBlockState)BlockObserver.b, (Comparable)false), 2);
        }
        else {
            if (CraftEventFactory.callRedstoneChange((World)minecraftWorld, blockPosition, 0, 15).getNewCurrent() != 15) {
                return;
            }
            minecraftWorld.setTypeAndData(blockPosition, (IBlockData)type.set((IBlockState)BlockObserver.b, (Comparable)true), 2);
            minecraftWorld.getBlockTickList().a(blockPosition, (Object)block2, 2);
        }
    }
    
    @Override
    public boolean bj(final Block block) {
        final WorldServer handle = ((CraftWorld)block.getWorld()).getHandle();
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        boolean b = false;
        final UnmodifiableIterator iterator = BlockFluids.d.iterator();
        while (((Iterator)iterator).hasNext()) {
            final BlockPosition a = a(blockPosition, (EnumDirection)((Iterator)iterator).next());
            if (!handle.getFluid(a).isEmpty()) {
                final FluidType type = handle.getFluid(a).getType();
                handle.getFluidTickList().a(a, (Object)type, type.a((IWorldReader)handle));
                b = true;
            }
        }
        return b;
    }
    
    @Override
    public void c(final Block block, final int a) {
        final WorldServer handle = ((CraftWorld)block.getWorld()).getHandle();
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        if (a <= 0) {
            final EnumDirection[] hr = jU.Hr;
            for (int length = hr.length, i = 0; i < length; ++i) {
                final BlockPosition blockPosition2 = new BlockPosition((BaseBlockPosition)blockPosition.shift(hr[i]));
                final IBlockData type = handle.getType(blockPosition2);
                if (type.isAir() || type.getBlock() == Blocks.gC) {
                    handle.a(blockPosition2, false);
                }
            }
        }
        else {
            final IBlockData blockData = (IBlockData)Blocks.gC.getBlockData().set((IBlockState)LightBlock.b, (Comparable)Math.min(a, 15));
            final EnumDirection[] hr2 = jU.Hr;
            for (int length2 = hr2.length, j = 0; j < length2; ++j) {
                final BlockPosition blockPosition3 = new BlockPosition((BaseBlockPosition)blockPosition.shift(hr2[j]));
                final IBlockData type2 = handle.getType(blockPosition3);
                if (type2.isAir() || type2.getBlock() == Blocks.gC) {
                    handle.a(blockPosition3, blockData, 2, 0);
                }
            }
        }
    }
    
    private static BlockPosition a(final BlockPosition blockPosition, final EnumDirection enumDirection) {
        return new BlockPosition(blockPosition.getX() + enumDirection.getAdjacentX(), blockPosition.getY() + enumDirection.getAdjacentY(), blockPosition.getZ() + enumDirection.getAdjacentZ());
    }
    
    static {
        Hq = new EnumDirection[] { EnumDirection.e, EnumDirection.f, EnumDirection.c, EnumDirection.d, EnumDirection.a, EnumDirection.b };
        Hr = new EnumDirection[] { EnumDirection.a, EnumDirection.f, EnumDirection.c, EnumDirection.d, EnumDirection.b, EnumDirection.e };
    }
}
