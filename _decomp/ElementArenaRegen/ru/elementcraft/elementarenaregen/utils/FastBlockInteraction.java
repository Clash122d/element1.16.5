// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.utils;

import java.util.function.Consumer;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import net.minecraft.server.v1_16_R3.IBlockData;
import org.bukkit.craftbukkit.v1_16_R3.block.data.CraftBlockData;
import net.minecraft.server.v1_16_R3.BlockPosition;
import org.bukkit.block.data.BlockData;
import org.bukkit.World;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.PacketPlayOutMapChunk;
import org.bukkit.craftbukkit.v1_16_R3.CraftChunk;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.Chunk;
import org.bukkit.entity.Player;

public final class FastBlockInteraction
{
    public static void sendChunkUpdate(final Player player, final Chunk chunk) {
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutMapChunk(((CraftChunk)chunk).getHandle(), 65535));
    }
    
    public static void setBlockFast(final World world, final int x, final int y, final int z, final BlockData blockData) {
        final BlockPosition position = new BlockPosition(x, y, z);
        final net.minecraft.server.v1_16_R3.Chunk chunk = ((CraftChunk)world.getChunkAt(x >> 4, z >> 4)).getHandle();
        final IBlockData iBlockData = ((CraftBlockData)blockData).getState();
        chunk.setType(position, iBlockData, true);
    }
    
    public static void updateLighting(final World world, final int x, final int y, final int z) {
        final BlockPosition position = new BlockPosition(x, y, z);
        final net.minecraft.server.v1_16_R3.World nmsWorld = (net.minecraft.server.v1_16_R3.World)((CraftWorld)world).getHandle();
        nmsWorld.getChunkProvider().getLightEngine().a(position);
    }
    
    public static boolean isSurrounded(final Block block) {
        final Block east = block.getRelative(BlockFace.EAST);
        final Block west = block.getRelative(BlockFace.WEST);
        final Block south = block.getRelative(BlockFace.SOUTH);
        final Block north = block.getRelative(BlockFace.NORTH);
        final Block up = block.getRelative(BlockFace.UP);
        final Block down = block.getRelative(BlockFace.DOWN);
        return !east.getType().isAir() && !west.getType().isAir() && !up.getType().isAir() && !down.getType().isAir() && !south.getType().isAir() && !north.getType().isAir();
    }
    
    public static void runCuboid(final World world, final ru.elementcraft.elementarenaregen.blocks.BlockPosition min, final ru.elementcraft.elementarenaregen.blocks.BlockPosition max, final Consumer<Block> consumer) {
        for (int x = min.getX(); x <= max.getX(); ++x) {
            for (int y = min.getY(); y <= max.getY(); ++y) {
                for (int z = min.getZ(); z <= max.getZ(); ++z) {
                    consumer.accept(world.getBlockAt(x, y, z));
                }
            }
        }
    }
}
