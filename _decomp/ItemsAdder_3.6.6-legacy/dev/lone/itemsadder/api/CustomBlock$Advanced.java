// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api;

import java.util.function.BiConsumer;
import java.util.Map;
import java.util.List;
import java.util.Iterator;
import ia.m.rA;
import org.bukkit.entity.Player;
import ia.m.kz;
import org.bukkit.Chunk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ia.m.di;
import ia.m.G;
import org.bukkit.Location;

public class CustomBlock$Advanced
{
    @Nullable
    public static String getInCustomRegion(final Location location) {
        final di a = G.k().a(location);
        if (!a.isCustomBlock(location.getBlock())) {
            return null;
        }
        return a.o(location);
    }
    
    public static void placeInCustomRegion(@NotNull final CustomBlock customBlock, final Location location) {
        G.k().a(location).a(location, customBlock.getNamespacedID());
    }
    
    public static boolean placeInCustomRegion(final String s, final Location location) {
        if (!G.k().q(s)) {
            return false;
        }
        G.k().a(location).a(location, s);
        return true;
    }
    
    public static boolean removeFromCustomRegion(final Location location) {
        final di a = G.k().a(location);
        if (!a.isCustomBlock(location.getBlock())) {
            return false;
        }
        a.ae(location.getBlock());
        return true;
    }
    
    public static void deleteAllCustomBlocksInChunk(final Chunk chunk) {
        final di a = G.k().a(chunk);
        if (a == null) {
            return;
        }
        a.j(chunk);
    }
    
    public static void deleteAllCustomBlocksInChunk(final Chunk chunk, final boolean b, final boolean b2) {
        if (!b) {
            deleteAllCustomBlocksInChunk(chunk);
            return;
        }
        if (G.k().a(chunk) == null) {
            return;
        }
        rA.d(() -> {
            runActionOnBlocks(chunk2, (p2, location) -> di2.c(location.getBlock(), b4));
            di.j(chunk2);
            if (b3) {
                chunk2.getWorld().getPlayers().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    kz.kp().a(chunk2, iterator.next());
                }
            }
        });
    }
    
    @Nullable
    public static List<Location> getAllBlocksLocationsList(final Chunk chunk) {
        final di a = G.k().a(chunk);
        if (a == null) {
            return null;
        }
        return a.getAllBlocksLocationsList(chunk);
    }
    
    @Nullable
    public static Map<Location, String> getAllBlocksLocations(final Chunk chunk) {
        final di a = G.k().a(chunk);
        if (a == null) {
            return null;
        }
        return a.getAllBlocksLocations(chunk);
    }
    
    public static void runActionOnBlocks(final Chunk chunk, final BiConsumer<String, Location> biConsumer) {
        final di a = G.k().a(chunk);
        if (a == null) {
            return;
        }
        a.a(chunk, biConsumer);
    }
}
