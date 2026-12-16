// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.server.v1_15_R1.IBlockState;
import net.minecraft.server.v1_15_R1.BlockObserver;
import net.minecraft.server.v1_15_R1.WorldServer;
import net.minecraft.server.v1_15_R1.GeneratorAccess;
import net.minecraft.server.v1_15_R1.IBlockData;
import net.minecraft.server.v1_15_R1.Chunk;
import org.bukkit.craftbukkit.v1_15_R1.CraftChunk;
import net.minecraft.server.v1_15_R1.EntityPlayer;
import net.minecraft.server.v1_15_R1.EnumInteractionResult;
import net.minecraft.server.v1_15_R1.ItemBlock;
import net.minecraft.server.v1_15_R1.BlockActionContext;
import org.apache.commons.lang.reflect.FieldUtils;
import net.minecraft.server.v1_15_R1.IMaterial;
import net.minecraft.server.v1_15_R1.ItemStack;
import net.minecraft.server.v1_15_R1.EntityHuman;
import net.minecraft.server.v1_15_R1.ItemActionContext;
import net.minecraft.server.v1_15_R1.MovingObjectPositionBlock;
import net.minecraft.server.v1_15_R1.Entity;
import net.minecraft.server.v1_15_R1.EnumDirection;
import net.minecraft.server.v1_15_R1.Vec3D;
import net.minecraft.server.v1_15_R1.EnumHand;
import org.bukkit.craftbukkit.v1_15_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;
import java.lang.reflect.Field;
import net.minecraft.server.v1_15_R1.MinecraftKey;
import net.minecraft.server.v1_15_R1.SoundEffect;
import net.minecraft.server.v1_15_R1.SoundEffectType;
import org.bukkit.craftbukkit.v1_15_R1.util.CraftMagicNumbers;
import org.bukkit.Sound;
import org.bukkit.Material;
import org.bukkit.Location;
import net.minecraft.server.v1_15_R1.NBTBase;
import net.minecraft.server.v1_15_R1.NBTTagList;
import net.minecraft.server.v1_15_R1.NBTTagCompound;
import net.minecraft.server.v1_15_R1.BlockPosition;
import org.bukkit.craftbukkit.v1_15_R1.CraftWorld;
import net.minecraft.server.v1_15_R1.TileEntityMobSpawner;
import org.bukkit.block.Block;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = jR.class, version = Version.v1_15_R1)
public class jS implements jR
{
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
        tileEntityMobSpawner.load(nbtTagCompound);
    }
    
    @Override
    public Sound y(final Material material) {
        try {
            final net.minecraft.server.v1_15_R1.Block block = CraftMagicNumbers.getBlock(material);
            final SoundEffectType stepSound = block.getStepSound(block.getBlockData());
            final Field declaredField = SoundEffectType.class.getDeclaredField("z");
            declaredField.setAccessible(true);
            final SoundEffect obj = (SoundEffect)declaredField.get(stepSound);
            final Field declaredField2 = SoundEffect.class.getDeclaredField("a");
            declaredField2.setAccessible(true);
            return Sound.valueOf(((MinecraftKey)declaredField2.get(obj)).getKey().replace(".", "_").toUpperCase());
        }
        catch (final IllegalAccessException | NoSuchFieldException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    @Override
    public Sound z(final Material material) {
        try {
            final net.minecraft.server.v1_15_R1.Block block = CraftMagicNumbers.getBlock(material);
            final SoundEffectType stepSound = block.getStepSound(block.getBlockData());
            final Field declaredField = SoundEffectType.class.getDeclaredField("B");
            declaredField.setAccessible(true);
            final SoundEffect obj = (SoundEffect)declaredField.get(stepSound);
            final Field declaredField2 = SoundEffect.class.getDeclaredField("a");
            declaredField2.setAccessible(true);
            return Sound.valueOf(((MinecraftKey)declaredField2.get(obj)).getKey().replace(".", "_").toUpperCase());
        }
        catch (final IllegalAccessException | NoSuchFieldException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    @Override
    public boolean a(final Player player, final Location location, final Material material) {
        final net.minecraft.server.v1_15_R1.Block block = CraftMagicNumbers.getBlock(material);
        try {
            final EntityPlayer handle = ((CraftPlayer)player).getHandle();
            final ItemActionContext itemActionContext = new ItemActionContext((EntityHuman)handle, EnumHand.MAIN_HAND, new MovingObjectPositionBlock(new Vec3D(0.0, 0.0, 0.0), EnumDirection.a((Entity)handle)[0], new BlockPosition(location.getBlockX(), location.getBlockY(), location.getBlockZ()), false));
            FieldUtils.writeField((Object)itemActionContext, "f", (Object)new ItemStack((IMaterial)block.getItem()), true);
            final BlockActionContext blockActionContext = new BlockActionContext(itemActionContext);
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
        type.getBlock().tick(type, handle.world.worldData.world, blockPosition, handle.world.random);
    }
    
    @Override
    public void bg(final Block block) {
        final Chunk handle = ((CraftChunk)block.getChunk()).getHandle();
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        handle.getType(blockPosition).a((GeneratorAccess)handle.getWorld(), blockPosition, 0);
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
}
