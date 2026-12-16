// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.event.EventPriority;
import dev.lone.itemsadder.Core.OtherPlugins.AdvancedSlimePaperWrapper;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.event.world.WorldLoadEvent;
import org.bukkit.event.world.WorldUnloadEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.world.WorldSaveEvent;
import org.bukkit.block.Block;
import org.bukkit.Chunk;
import java.util.function.Consumer;
import org.bukkit.World;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import org.bukkit.plugin.Plugin;
import com.google.common.cache.Cache;
import org.bukkit.event.Listener;

public class cY extends cW<di> implements Listener
{
    Cache<String, Byte> qF;
    
    public cY(final Plugin plugin, final String s) {
        super(plugin, s);
        this.qF = (Cache<String, Byte>)CacheBuilder.newBuilder().expireAfterWrite(30L, TimeUnit.SECONDS).build();
        final int n = 1300;
        rA.a(p0 -> {
            this.qz.entrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final di di = iterator.next().getValue();
                try {
                    switch (cZ.qG[di.fV().ordinal()]) {
                        case 1: {
                            iterator.remove();
                            continue;
                        }
                    }
                }
                catch (final Throwable t2) {
                    ru.a("Error saving region file: " + di.fW(), t2);
                }
            }
            return;
        }, n, n);
        sf.b((Listener)this, plugin);
    }
    
    @Override
    public di b(final World world, final int n, final int n2) {
        final int g = di.g(world, n, n2);
        di a;
        if (!this.n(g)) {
            a = this.a(world, n, n2, (Consumer<di>)null);
            if (a != null) {
                this.qz.put(a.hash, a);
                a.a(n, n2, false);
            }
        }
        else {
            a = this.qz.get(g);
        }
        return a;
    }
    
    public di b(final World world, final int n, final int n2, final Consumer<di> consumer) {
        final int g = di.g(world, n, n2);
        di a;
        if (!this.n(g)) {
            a = this.a(world, n, n2, consumer);
            if (a != null) {
                this.qz.put(a.hash, a);
            }
        }
        else {
            a = this.qz.get(g);
            if (consumer != null) {
                consumer.accept(a);
            }
        }
        return a;
    }
    
    @Override
    public di a(final World world, final int n, final int n2) {
        final int f = di.f(world, n, n2);
        di c;
        if (!this.n(f)) {
            c = this.c(world, n, n2);
            if (c != null) {
                this.qz.put(c.hash, c);
            }
        }
        else {
            c = this.qz.get(f);
        }
        return c;
    }
    
    public void a(final Chunk chunk, final Consumer<di> consumer) {
        this.b(chunk.getWorld(), chunk.getX(), chunk.getZ(), di -> {
            di.a(chunk2.getX(), chunk2.getZ(), false);
            consumer2.accept(di);
        });
    }
    
    public di b(final Block block) {
        return this.b(block.getWorld(), block.getX() >> 4, block.getZ() >> 4);
    }
    
    @EventHandler
    private void b(final WorldSaveEvent worldSaveEvent) {
        if (this.qF.getIfPresent((Object)worldSaveEvent.getWorld().getName()) != null) {
            this.qF.invalidate((Object)worldSaveEvent.getWorld().getName());
            return;
        }
        this.a(worldSaveEvent.getWorld(), true, false);
    }
    
    @EventHandler
    private void b(final WorldUnloadEvent worldUnloadEvent) {
        this.qF.put((Object)worldUnloadEvent.getWorld().getName(), (Object)0);
        this.a(worldUnloadEvent.getWorld(), false, true);
    }
    
    @EventHandler
    private void b(final WorldLoadEvent worldLoadEvent) {
        this.qF.invalidate((Object)worldLoadEvent.getWorld().getName());
    }
    
    @EventHandler(priority = EventPriority.LOW)
    private void a(final ChunkLoadEvent chunkLoadEvent) {
        G.k().aX.a(chunkLoadEvent.getChunk(), p2 -> {
            if (!AdvancedSlimePaperWrapper.isSlimeWorld(chunk.getWorld())) {
                rA.d(() -> cQ.a(chunkLoadEvent2, di));
            }
        });
    }
}
