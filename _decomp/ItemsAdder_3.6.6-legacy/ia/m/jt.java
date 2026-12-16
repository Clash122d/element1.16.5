// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.server.v1_16_R3.SoundEffectType;
import org.bukkit.craftbukkit.v1_16_R3.event.CraftEventFactory;
import net.minecraft.server.v1_16_R3.IBlockState;
import net.minecraft.server.v1_16_R3.BlockObserver;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.GeneratorAccess;
import net.minecraft.server.v1_16_R3.BaseBlockPosition;
import net.minecraft.server.v1_16_R3.BlockPosition$MutableBlockPosition;
import net.minecraft.server.v1_16_R3.Chunk;
import org.bukkit.craftbukkit.v1_16_R3.CraftChunk;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.ItemBlock;
import org.apache.commons.lang.reflect.FieldUtils;
import net.minecraft.server.v1_16_R3.EntityHuman;
import net.minecraft.server.v1_16_R3.BlockActionContext;
import net.minecraft.server.v1_16_R3.MovingObjectPositionBlock;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.Vec3D;
import net.minecraft.server.v1_16_R3.EnumHand;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import net.minecraft.server.v1_16_R3.MinecraftKey;
import net.minecraft.server.v1_16_R3.SoundEffect;
import org.bukkit.craftbukkit.v1_16_R3.util.CraftMagicNumbers;
import org.bukkit.Sound;
import org.bukkit.Material;
import org.bukkit.Location;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.minecraft.server.v1_16_R3.NBTBase;
import net.minecraft.server.v1_16_R3.NBTTagList;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.minecraft.server.v1_16_R3.BlockPosition;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import net.minecraft.server.v1_16_R3.TileEntityMobSpawner;
import org.bukkit.block.Block;
import net.minecraft.server.v1_16_R3.EnumDirection;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = jR.class, version = Version.v1_16_R3)
public class jT implements jR
{
    private static Field Hm;
    private static Field Hn;
    static final EnumDirection[] Ho;
    
    @Deprecated
    @Override
    public void f(final Block block, final eJ ej) {
        final Location location = block.getLocation();
        final TileEntityMobSpawner tileEntityMobSpawner = (TileEntityMobSpawner)((CraftWorld)location.getWorld()).getHandle().getTileEntity(new BlockPosition(location.getBlockX(), location.getBlockY(), location.getBlockZ()));
        final NBTTagCompound nbtTagCompound = new NBTTagCompound();
        tileEntityMobSpawner.save(nbtTagCompound);
        final NBTTagList list = new NBTTagList();
        final NBTTagCompound nbtTagCompound2 = new NBTTagCompound();
        final NBTTagCompound nbtTagCompound3 = new NBTTagCompound();
        final NBTTagCompound nbtTagCompound4 = new NBTTagCompound();
        final NBTTagCompound nbtTagCompound5 = new NBTTagCompound();
        nbtTagCompound2.setString("id", "minecraft:" + ej.getType().toString().toLowerCase());
        nbtTagCompound2.setByte("Count", (byte)1);
        final NBTTagCompound nbtTagCompound6 = new NBTTagCompound();
        nbtTagCompound6.setInt("CustomModelData", ej.bS());
        nbtTagCompound2.set("tag", (NBTBase)nbtTagCompound6);
        list.add((Object)nbtTagCompound5);
        list.add((Object)nbtTagCompound4);
        list.add((Object)nbtTagCompound3);
        list.add((Object)nbtTagCompound2);
        final NBTTagCompound nbtTagCompound7 = new NBTTagCompound();
        nbtTagCompound7.setString("id", "minecraft:armor_stand");
        nbtTagCompound7.setByte("Invisible", (byte)1);
        nbtTagCompound7.setByte("NoBasePlate", (byte)1);
        nbtTagCompound7.setByte("Marker", (byte)1);
        nbtTagCompound7.set("ArmorItems", (NBTBase)list);
        nbtTagCompound.remove("SpawnPotentials");
        nbtTagCompound.set("SpawnData", (NBTBase)nbtTagCompound7);
        tileEntityMobSpawner.load((IBlockData)null, nbtTagCompound);
    }
    
    @Override
    public Sound y(final Material material) {
        try {
            final net.minecraft.server.v1_16_R3.Block block = CraftMagicNumbers.getBlock(material);
            final SoundEffect obj = (SoundEffect)jT.Hm.get(block.getStepSound(block.getBlockData()));
            final Field declaredField = SoundEffect.class.getDeclaredField("b");
            declaredField.setAccessible(true);
            return Sound.valueOf(((MinecraftKey)declaredField.get(obj)).getKey().replace(".", "_").toUpperCase());
        }
        catch (final IllegalAccessException | NoSuchFieldException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    @Override
    public Sound z(final Material material) {
        try {
            final net.minecraft.server.v1_16_R3.Block block = CraftMagicNumbers.getBlock(material);
            final SoundEffect obj = (SoundEffect)jT.Hn.get(block.getStepSound(block.getBlockData()));
            final Field declaredField = SoundEffect.class.getDeclaredField("b");
            declaredField.setAccessible(true);
            return Sound.valueOf(((MinecraftKey)declaredField.get(obj)).getKey().replace(".", "_").toUpperCase());
        }
        catch (final IllegalAccessException | NoSuchFieldException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    @Override
    public boolean a(final Player player, final Location location, final Material material) {
        final net.minecraft.server.v1_16_R3.Block block = CraftMagicNumbers.getBlock(material);
        try {
            final EntityPlayer handle = ((CraftPlayer)player).getHandle();
            final BlockActionContext blockActionContext = new BlockActionContext((EntityHuman)handle, EnumHand.MAIN_HAND, block.getItem().createItemStack(), new MovingObjectPositionBlock(new Vec3D(0.0, 0.0, 0.0), EnumDirection.a((Entity)handle)[0], new BlockPosition(location.getBlockX(), location.getBlockY(), location.getBlockZ()), false));
            FieldUtils.writeField((Object)blockActionContext, "a", (Object)true, true);
            return ((ItemBlock)block.getItem()).a(blockActionContext) != EnumInteractionResult.FAIL;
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
        type.getBlock().tickAlways(type, handle.world, blockPosition, handle.world.random);
    }
    
    @Override
    public void bg(final Block block) {
        final Chunk handle = ((CraftChunk)block.getChunk()).getHandle();
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        final IBlockData type = handle.getType(blockPosition);
        final BlockPosition$MutableBlockPosition blockPosition$MutableBlockPosition = new BlockPosition$MutableBlockPosition();
        final World world = handle.getWorld();
        for (final EnumDirection enumDirection : jT.Ho) {
            blockPosition$MutableBlockPosition.a((BaseBlockPosition)blockPosition, enumDirection);
            final IBlockData type2 = ((GeneratorAccess)world).getType((BlockPosition)blockPosition$MutableBlockPosition);
            final Material material = CraftMagicNumbers.getMaterial(type2.getBlock());
            if (material != Material.CHORUS_PLANT && material != Material.MUSHROOM_STEM && material != Material.BROWN_MUSHROOM_BLOCK) {
                if (material != Material.RED_MUSHROOM_BLOCK) {
                    net.minecraft.server.v1_16_R3.Block.a(type2, type2.updateState(enumDirection.opposite(), type, (GeneratorAccess)world, (BlockPosition)blockPosition$MutableBlockPosition, blockPosition), (GeneratorAccess)world, (BlockPosition)blockPosition$MutableBlockPosition, 0, 512);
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
        final WorldServer world = handle.world;
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        final IBlockData type = handle.getType(blockPosition);
        final net.minecraft.server.v1_16_R3.Block block2 = handle.getType(blockPosition).getBlock();
        if (type.get((IBlockState)BlockObserver.b)) {
            if (CraftEventFactory.callRedstoneChange((World)world, blockPosition, 15, 0).getNewCurrent() != 0) {
                return;
            }
            world.setTypeAndData(blockPosition, (IBlockData)type.set((IBlockState)BlockObserver.b, (Comparable)false), 2);
        }
        else {
            if (CraftEventFactory.callRedstoneChange((World)world, blockPosition, 0, 15).getNewCurrent() != 15) {
                return;
            }
            world.setTypeAndData(blockPosition, (IBlockData)type.set((IBlockState)BlockObserver.b, (Comparable)true), 2);
            world.getBlockTickList().a(blockPosition, (Object)block2, 2);
        }
    }
    
    @Override
    public boolean bj(final Block block) {
        final WorldServer handle = ((CraftWorld)block.getWorld()).getHandle();
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        boolean b = false;
        final EnumDirection[] values = EnumDirection.values();
        for (int length = values.length, i = 0; i < length; ++i) {
            final BlockPosition a = a(blockPosition, values[i]);
            if (!handle.getFluid(a).isEmpty()) {
                handle.getFluidTickList().a(a, (Object)handle.getFluid(a).getType(), 5);
                b = true;
            }
        }
        return b;
    }
    
    @Override
    public void c(final Block block, final int n) {
    }
    
    private static BlockPosition a(final BlockPosition blockPosition, final EnumDirection enumDirection) {
        return new BlockPosition(blockPosition.getX() + enumDirection.getAdjacentX(), blockPosition.getY() + enumDirection.getAdjacentY(), blockPosition.getZ() + enumDirection.getAdjacentZ());
    }
    
    static {
        Ho = new EnumDirection[] { EnumDirection.WEST, EnumDirection.EAST, EnumDirection.NORTH, EnumDirection.SOUTH, EnumDirection.DOWN, EnumDirection.UP };
        try {
            jT.Hm = SoundEffectType.class.getDeclaredField("X");
            jT.Hn = SoundEffectType.class.getDeclaredField("Z");
            jT.Hm.setAccessible(true);
            jT.Hn.setAccessible(true);
        }
        catch (final NoSuchFieldException ex) {
            try {
                jT.Hm = SoundEffectType.class.getDeclaredField("breakSound");
                jT.Hn = SoundEffectType.class.getDeclaredField("placeSound");
                jT.Hm.setAccessible(true);
                jT.Hn.setAccessible(true);
            }
            catch (final NoSuchFieldException ex2) {
                ex2.printStackTrace();
            }
        }
    }
}
