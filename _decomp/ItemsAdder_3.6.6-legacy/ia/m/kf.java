// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.server.network.PlayerConnection;
import net.minecraft.network.protocol.Packet;
import org.bukkit.entity.Player;
import org.bukkit.craftbukkit.v1_19_R1.entity.CraftPlayer;
import java.util.BitSet;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.network.protocol.game.PacketPlayOutUnloadChunk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.core.Holder;
import org.bukkit.Location;
import net.minecraft.world.level.chunk.Chunk;
import org.bukkit.block.Block;
import java.util.Optional;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.core.IRegistry;
import org.bukkit.Color;
import net.minecraft.world.level.biome.BiomeBase;
import net.minecraft.resources.ResourceKey;
import java.util.HashMap;
import lonelibs.dev.lone.fastnbt.nms.Version;
import org.bukkit.craftbukkit.v1_19_R1.CraftChunk;

@iS(type = kA.class, version = Version.v1_19_R1)
public class kF implements kA<CraftChunk>
{
    HashMap<String, ResourceKey<BiomeBase>> Ky;
    HashMap<String, BiomeBase> Kz;
    
    public kF() {
        this.Ky = new HashMap<String, ResourceKey<BiomeBase>>();
        this.Kz = new HashMap<String, BiomeBase>();
    }
    
    @Deprecated
    @Override
    public void a(final String s, final String s2, final Color color) {
    }
    
    @Override
    public Object s(final String s, final String s2) {
        MinecraftServer.getServer().N.c(IRegistry.aR).get().b(new MinecraftKey(s, s2));
        final Optional c = MinecraftServer.getServer().N.c(IRegistry.aR);
        if (c.isPresent()) {
            return ((IRegistry)c.get()).d(ResourceKey.a(IRegistry.aR, new MinecraftKey(s, s2)));
        }
        return null;
    }
    
    @Deprecated
    @Override
    public Object bm(final Block block) {
        final Chunk handle = ((CraftChunk)block.getChunk()).getHandle();
        if (handle != null) {
            return handle.D().getNoiseBiome(block.getX() >> 2, block.getY() >> 2, block.getZ() >> 2);
        }
        return null;
    }
    
    @Override
    public void d(final Block block, final String s, final String s2) {
        this.a(block.getLocation(), s, s2, true);
    }
    
    @Override
    public void b(final Location location, final String s, final String s2) {
        this.a(location, s, s2, true);
    }
    
    @Override
    public void a(final Location location, final String s, final String s2, final boolean b) {
        final Chunk handle = ((CraftChunk)location.getChunk()).getHandle();
        final Holder holder = (Holder)this.s(s, s2);
        if (holder == null) {
            return;
        }
        if (handle != null) {
            handle.setBiome(location.getBlockX() >> 2, location.getBlockY() >> 2, location.getBlockZ() >> 2, holder);
            handle.a(true);
        }
        if (b) {
            this.E(location);
        }
    }
    
    @Override
    public void b(final List<Location> list, final String s, final String s2) {
        if (list.size() == 0) {
            return;
        }
        final Holder holder = (Holder)this.s(s, s2);
        if (holder == null) {
            return;
        }
        for (final Location location : list) {
            final Chunk handle = ((CraftChunk)location.getChunk()).getHandle();
            if (handle != null) {
                handle.setBiome(location.getBlockX() >> 2, location.getBlockY() >> 2, location.getBlockZ() >> 2, holder);
                handle.a(true);
            }
        }
        this.E(list.get(0));
    }
    
    @Override
    public void a(final List<Block> list, final String s, final String s2) {
        if (list.size() == 0) {
            return;
        }
        final Holder holder = (Holder)this.s(s, s2);
        if (holder == null) {
            return;
        }
        final ArrayList list2 = new ArrayList();
        for (final Block block : list) {
            final Chunk handle = ((CraftChunk)block.getChunk()).getHandle();
            if (handle != null) {
                handle.setBiome(block.getX() >> 2, block.getY() >> 2, block.getZ() >> 2, holder);
                handle.a(true);
            }
            if (!list2.contains(handle)) {
                list2.add(handle);
                this.a((CraftChunk)handle.getBukkitChunk(), block.getLocation());
            }
        }
    }
    
    @Override
    public void E(final Location location) {
        this.a((CraftChunk)location.getChunk(), location);
    }
    
    @Override
    public void a(final org.bukkit.Chunk chunk, final Location location) {
        this.a((CraftChunk)chunk, location);
    }
    
    @Override
    public void a(final CraftChunk craftChunk, final Location location) {
        final PacketPlayOutUnloadChunk packetPlayOutUnloadChunk = new PacketPlayOutUnloadChunk(craftChunk.getX(), craftChunk.getZ());
        final ClientboundLevelChunkWithLightPacket clientboundLevelChunkWithLightPacket = new ClientboundLevelChunkWithLightPacket(craftChunk.getHandle(), craftChunk.getHandle().D().l_(), (BitSet)null, (BitSet)null, true);
        final Iterator<Player> iterator = rs.a(location, 35).iterator();
        while (iterator.hasNext()) {
            final PlayerConnection b = ((CraftPlayer)iterator.next()).getHandle().b;
            b.a((Packet)packetPlayOutUnloadChunk);
            b.a((Packet)clientboundLevelChunkWithLightPacket);
        }
    }
    
    @Override
    public void a(final org.bukkit.Chunk chunk, final Player player) {
        final Chunk handle = ((CraftChunk)chunk).getHandle();
        final PlayerConnection b = ((CraftPlayer)player).getHandle().b;
        if (b != null && !b.isDisconnected()) {
            b.a((Packet)new ClientboundLevelChunkWithLightPacket(handle, handle.D().I().o(), (BitSet)null, (BitSet)null, true));
        }
    }
}
