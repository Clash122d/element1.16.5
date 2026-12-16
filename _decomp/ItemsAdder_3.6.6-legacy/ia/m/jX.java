// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import net.minecraft.world.level.block.LightBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.world.level.material.Fluid;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.world.level.IWorldReader;
import net.minecraft.world.level.block.BlockFluids;
import org.bukkit.craftbukkit.v1_19_R2.CraftWorld;
import org.bukkit.craftbukkit.v1_19_R2.event.CraftEventFactory;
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
import org.bukkit.craftbukkit.v1_19_R2.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.craftbukkit.v1_19_R2.CraftSound;
import org.bukkit.Sound;
import net.minecraft.world.level.chunk.Chunk;
import org.bukkit.Location;
import net.minecraft.world.level.block.entity.TileEntity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.level.chunk.Chunk$EnumTileEntityState;
import net.minecraft.world.level.block.entity.TileEntityMobSpawner;
import org.bukkit.craftbukkit.v1_19_R2.CraftChunk;
import net.minecraft.core.BlockPosition;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_19_R2.util.CraftMagicNumbers;
import org.bukkit.Material;
import net.minecraft.core.EnumDirection;
import net.minecraft.world.level.block.state.IBlockData;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = jR.class, version = Version.v1_19_R2)
public class jX implements jR
{
    IBlockData Hp;
    static final EnumDirection[] Hw;
    static final EnumDirection[] Hx;
    
    public jX() {
        this.Hp = CraftMagicNumbers.getBlock(Material.SPAWNER).n();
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
        handle.setBlockState(blockPosition, this.Hp, false, false);
        final TileEntityMobSpawner tileEntityMobSpawner = (TileEntityMobSpawner)handle.a(blockPosition, Chunk$EnumTileEntityState.a);
        if (tileEntityMobSpawner == null) {
            ru.dU("Failed to place TILE block, spawner is null: " + rR.M(location));
            return;
        }
        NBTTagCompound nbtTagCompound;
        if (ej.uc.hD() != null) {
            nbtTagCompound = (NBTTagCompound)ej.uc.hD();
        }
        else {
            nbtTagCompound = new NBTTagCompound();
            nbtTagCompound.a("RequiredPlayerRange", 0);
            nbtTagCompound.a("MaxNearbyEntities", 0);
            nbtTagCompound.a("MinSpawnDelay", 1337);
            nbtTagCompound.a("SpawnCount", 0);
            final NBTTagList list = new NBTTagList();
            final NBTTagCompound nbtTagCompound2 = new NBTTagCompound();
            final NBTTagCompound nbtTagCompound3 = new NBTTagCompound();
            nbtTagCompound2.a("id", "minecraft:" + ej.getType().toString().toLowerCase());
            nbtTagCompound2.a("Count", (byte)1);
            final NBTTagCompound nbtTagCompound4 = new NBTTagCompound();
            nbtTagCompound4.a("CustomModelData", ej.bS());
            nbtTagCompound2.a("tag", (NBTBase)nbtTagCompound4);
            list.add((Object)nbtTagCompound3);
            list.add((Object)nbtTagCompound3);
            list.add((Object)nbtTagCompound3);
            list.add((Object)nbtTagCompound2);
            final NBTTagCompound nbtTagCompound5 = new NBTTagCompound();
            final NBTTagCompound nbtTagCompound6 = new NBTTagCompound();
            nbtTagCompound6.a("id", "minecraft:armor_stand");
            nbtTagCompound6.a("Invisible", true);
            nbtTagCompound6.a("NoBasePlate", true);
            nbtTagCompound6.a("Marker", true);
            nbtTagCompound6.a("ArmorItems", (NBTBase)list);
            nbtTagCompound5.a("entity", (NBTBase)nbtTagCompound6);
            nbtTagCompound.r("SpawnPotentials");
            nbtTagCompound.a("SpawnData", (NBTBase)nbtTagCompound5);
            ej.uc.b(nbtTagCompound);
        }
        tileEntityMobSpawner.a(nbtTagCompound);
        handle.a((TileEntity)tileEntityMobSpawner);
    }
    
    @Override
    public Sound y(final Material material) {
        if (material == Material.AIR) {
            return null;
        }
        final net.minecraft.world.level.block.Block block = CraftMagicNumbers.getBlock(material);
        return CraftSound.getBukkit(block.m(block.n()).c());
    }
    
    @Override
    public Sound z(final Material material) {
        if (material == Material.AIR) {
            return null;
        }
        final net.minecraft.world.level.block.Block block = CraftMagicNumbers.getBlock(material);
        return CraftSound.getBukkit(block.m(block.n()).e());
    }
    
    @Override
    public Sound A(final Material material) {
        if (material == Material.AIR) {
            return null;
        }
        final net.minecraft.world.level.block.Block block = CraftMagicNumbers.getBlock(material);
        return CraftSound.getBukkit(block.m(block.n()).f());
    }
    
    @Override
    public Sound B(final Material material) {
        if (material == Material.AIR) {
            return null;
        }
        final net.minecraft.world.level.block.Block block = CraftMagicNumbers.getBlock(material);
        return CraftSound.getBukkit(block.m(block.n()).d());
    }
    
    @Override
    public Sound C(final Material material) {
        if (material == Material.AIR) {
            return null;
        }
        final net.minecraft.world.level.block.Block block = CraftMagicNumbers.getBlock(material);
        return CraftSound.getBukkit(block.m(block.n()).g());
    }
    
    @Override
    public boolean a(final Player player, final Location location, final Material material) {
        final net.minecraft.world.level.block.Block block = CraftMagicNumbers.getBlock(material);
        try {
            final EntityPlayer handle = ((CraftPlayer)player).getHandle();
            final BlockActionContext blockActionContext = new BlockActionContext((EntityHuman)handle, EnumHand.a, block.l().T_(), new MovingObjectPositionBlock(new Vec3D(0.0, 0.0, 0.0), EnumDirection.a((Entity)handle)[0], new BlockPosition(location.getBlockX(), location.getBlockY(), location.getBlockZ()), false));
            FieldUtils.writeField((Object)blockActionContext, "a", (Object)true, true);
            return block.l().a((ItemActionContext)blockActionContext) != EnumInteractionResult.e;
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
        final IBlockData a_ = handle.a_(blockPosition);
        a_.b().a(a_, handle.D().getMinecraftWorld(), blockPosition, handle.D().w);
    }
    
    @Override
    public void bg(final Block block) {
        final Chunk handle = ((CraftChunk)block.getChunk()).getHandle();
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        final IBlockData a_ = handle.a_(blockPosition);
        final BlockPosition$MutableBlockPosition blockPosition$MutableBlockPosition = new BlockPosition$MutableBlockPosition();
        final World d = handle.D();
        for (final EnumDirection enumDirection : jX.Hw) {
            blockPosition$MutableBlockPosition.a((BaseBlockPosition)blockPosition, enumDirection);
            final IBlockData a_2 = ((GeneratorAccess)d).a_((BlockPosition)blockPosition$MutableBlockPosition);
            final Material material = CraftMagicNumbers.getMaterial(a_2.b());
            if (material != Material.CHORUS_PLANT && material != Material.MUSHROOM_STEM && material != Material.BROWN_MUSHROOM_BLOCK) {
                if (material != Material.RED_MUSHROOM_BLOCK) {
                    net.minecraft.world.level.block.Block.a(a_2, a_2.a(enumDirection.g(), a_, (GeneratorAccess)d, (BlockPosition)blockPosition$MutableBlockPosition, blockPosition), (GeneratorAccess)d, (BlockPosition)blockPosition$MutableBlockPosition, 0, 512);
                }
            }
        }
    }
    
    @Override
    public void bh(final Block block) {
        final Chunk handle = ((CraftChunk)block.getChunk()).getHandle();
        final WorldServer handle2 = ((CraftChunk)block.getChunk()).getCraftWorld().getHandle();
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        ((GeneratorAccess)handle2).a(blockPosition, handle.a_(blockPosition).b(), 2);
    }
    
    @Override
    public void l(final Block block, final boolean b) {
        ((CraftChunk)block.getChunk()).getHandle().a_(new BlockPosition(block.getX(), block.getY(), block.getZ())).a((IBlockState)BlockObserver.b, (Comparable)b);
    }
    
    @Override
    public void bi(final Block block) {
        final Chunk handle = ((CraftChunk)block.getChunk()).getHandle();
        final WorldServer minecraftWorld = handle.D().getMinecraftWorld();
        final WorldServer handle2 = ((CraftChunk)block.getChunk()).getCraftWorld().getHandle();
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        final IBlockData a_ = handle.a_(blockPosition);
        final net.minecraft.world.level.block.Block b = a_.b();
        ((GeneratorAccess)handle2).a(blockPosition, b, 2);
        if (a_.c((IBlockState)BlockObserver.b)) {
            if (CraftEventFactory.callRedstoneChange((World)minecraftWorld, blockPosition, 15, 0).getNewCurrent() != 0) {
                return;
            }
            minecraftWorld.a(blockPosition, (IBlockData)a_.a((IBlockState)BlockObserver.b, (Comparable)false), 2);
        }
        else {
            if (CraftEventFactory.callRedstoneChange((World)minecraftWorld, blockPosition, 0, 15).getNewCurrent() != 15) {
                return;
            }
            minecraftWorld.a(blockPosition, (IBlockData)a_.a((IBlockState)BlockObserver.b, (Comparable)true), 2);
            minecraftWorld.a(blockPosition, b, 2);
        }
    }
    
    @Override
    public boolean bj(final Block block) {
        final WorldServer handle = ((CraftWorld)block.getWorld()).getHandle();
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        boolean b = false;
        final UnmodifiableIterator iterator = BlockFluids.d.iterator();
        while (((Iterator)iterator).hasNext()) {
            final BlockPosition a = blockPosition.a((EnumDirection)((Iterator)iterator).next());
            final Fluid b_ = handle.b_(a);
            if (!b_.c()) {
                final FluidType a2 = b_.a();
                handle.a(a, a2, a2.a((IWorldReader)handle));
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
            final EnumDirection[] hx = jX.Hx;
            for (int length = hx.length, i = 0; i < length; ++i) {
                final BlockPosition a2 = blockPosition.a(hx[i]);
                final IBlockData a_ = handle.a_(a2);
                if (a_.h() || a_.b() == Blocks.hD) {
                    handle.a(a2, false);
                }
            }
        }
        else {
            final IBlockData blockData = (IBlockData)Blocks.hD.n().a((IBlockState)LightBlock.b, (Comparable)Math.min(a, 15));
            final EnumDirection[] hx2 = jX.Hx;
            for (int length2 = hx2.length, j = 0; j < length2; ++j) {
                final BlockPosition a3 = blockPosition.a(hx2[j]);
                final IBlockData a_2 = handle.a_(a3);
                if (a_2.h() || a_2.b() == Blocks.hD) {
                    handle.a(a3, blockData, 2, 0);
                }
            }
        }
    }
    
    static {
        Hw = new EnumDirection[] { EnumDirection.e, EnumDirection.f, EnumDirection.c, EnumDirection.d, EnumDirection.a, EnumDirection.b };
        Hx = new EnumDirection[] { EnumDirection.a, EnumDirection.f, EnumDirection.c, EnumDirection.d, EnumDirection.b, EnumDirection.e };
    }
}
