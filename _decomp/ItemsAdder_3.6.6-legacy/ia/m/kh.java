// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.server.network.PlayerConnection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import java.util.BitSet;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import java.util.Iterator;
import net.minecraft.world.level.chunk.ChunkSection;
import java.util.List;
import org.bukkit.craftbukkit.v1_19_R3.CraftWorld;
import org.bukkit.Location;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.core.BlockPosition;
import org.bukkit.block.Block;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.biome.BiomeBase;
import net.minecraft.core.Holder;
import org.bukkit.Color;
import lonelibs.dev.lone.fastnbt.nms.Version;
import org.bukkit.craftbukkit.v1_19_R3.CraftChunk;

@iS(type = kA.class, version = Version.v1_19_R3)
public class kH implements kA<CraftChunk>
{
    @Deprecated
    @Override
    public void a(final String s, final String s2, final Color color) {
    }
    
    @Override
    public Object s(final String s, final String s2) {
        return this.t(s, s2);
    }
    
    public Holder<BiomeBase> t(final String s, final String s2) {
        return (Holder<BiomeBase>)MinecraftServer.getServer().aX().d(Registries.an).b(ResourceKey.a(Registries.an, new MinecraftKey(s, s2))).orElse(null);
    }
    
    @Deprecated
    @Override
    public Object bm(final Block block) {
        final Chunk u = pr.u(block.getChunk());
        if (u != null) {
            return u.D().v(new BlockPosition(block.getX(), block.getY(), block.getZ()));
        }
        return null;
    }
    
    @Override
    public String bn(final Block block) {
        final Chunk u = pr.u(block.getChunk());
        if (u == null) {
            return null;
        }
        final MinecraftKey b = MinecraftServer.getServer().aX().d(Registries.an).b((Object)u.D().v(new BlockPosition(block.getX(), block.getY(), block.getZ())).a());
        if (b == null) {
            return null;
        }
        return b.toString();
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
        final CraftWorld craftWorld = (CraftWorld)location.getWorld();
        final Holder<BiomeBase> t = this.t(s, s2);
        if (t == null) {
            return;
        }
        if (craftWorld == null) {
            return;
        }
        final Chunk u = pr.u(location.getChunk());
        final ChunkSection b2 = u.b(u.e(location.getBlockY()));
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 4; ++j) {
                for (int k = 0; k < 4; ++k) {
                    b2.setBiome(i, j, k, (Holder)t);
                }
            }
        }
        u.a(true);
        craftWorld.getHandle().k().a.a((List)List.of(u));
    }
    
    @Override
    public void b(final List<Location> list, final String s, final String s2) {
        if (list.size() == 0) {
            return;
        }
        final CraftWorld craftWorld = (CraftWorld)list.get(0).getWorld();
        if (craftWorld != null) {
            final Chunk u = pr.u(list.get(0).getChunk());
            final Holder<BiomeBase> t = this.t(s, s2);
            if (t == null) {
                return;
            }
            for (final Location location : list) {
                craftWorld.setBiome(location.getBlockX(), location.getBlockY(), location.getBlockZ(), (Holder)t);
                u.a(true);
                craftWorld.getHandle().k().a.a((List)List.of(u));
            }
        }
    }
    
    @Override
    public void a(final List<Block> list, final String s, final String s2) {
        if (list.size() == 0) {
            return;
        }
        final CraftWorld craftWorld = (CraftWorld)list.get(0).getWorld();
        final Chunk u = pr.u(list.get(0).getChunk());
        final Holder<BiomeBase> t = this.t(s, s2);
        if (t == null) {
            return;
        }
        for (final Block block : list) {
            craftWorld.setBiome(block.getX(), block.getY(), block.getZ(), (Holder)t);
            u.a(true);
            craftWorld.getHandle().k().a.a((List)List.of(u));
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
        craftChunk.getCraftWorld().getHandle().k().a.a((List)List.of(pr.u((org.bukkit.Chunk)craftChunk)));
    }
    
    @Override
    public void a(final org.bukkit.Chunk chunk, final Player player) {
        final Chunk u = pr.u(chunk);
        final PlayerConnection b = ((CraftPlayer)player).getHandle().b;
        if (b != null && !b.isDisconnected()) {
            b.a((Packet)new ClientboundLevelChunkWithLightPacket(u, u.D().I().p(), (BitSet)null, (BitSet)null, false));
        }
    }
}
