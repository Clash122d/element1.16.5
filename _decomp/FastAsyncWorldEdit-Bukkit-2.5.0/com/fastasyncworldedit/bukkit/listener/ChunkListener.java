// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.listener;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import org.bukkit.event.entity.ItemSpawnEvent;
import org.bukkit.util.Vector;
import java.util.Iterator;
import org.bukkit.World;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import com.fastasyncworldedit.core.util.FaweTimer;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockPhysicsEvent;
import org.bukkit.event.block.BlockRedstoneEvent;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.block.NotePlayEvent;
import org.bukkit.event.block.LeavesDecayEvent;
import org.bukkit.event.inventory.FurnaceSmeltEvent;
import org.bukkit.event.inventory.FurnaceBurnEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.BlockIgniteEvent;
import org.bukkit.event.block.BlockGrowEvent;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.event.block.BlockFadeEvent;
import org.bukkit.event.block.BlockExpEvent;
import org.bukkit.event.block.BlockDispenseEvent;
import org.bukkit.event.block.BlockDamageEvent;
import org.bukkit.event.block.BlockCanBuildEvent;
import org.bukkit.event.block.BlockBurnEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.Chunk;
import com.sk89q.worldedit.bukkit.fastutil.objects.ObjectIterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectMap;
import com.fastasyncworldedit.core.util.TaskManager;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.bukkit.FaweBukkit;
import org.bukkit.Bukkit;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectOpenHashMap;
import org.bukkit.Location;
import org.apache.logging.log4j.Logger;
import org.bukkit.event.Listener;

@Deprecated(since = "2.0.0")
public abstract class ChunkListener implements Listener
{
    private static final Logger LOGGER;
    protected int rateLimit;
    protected Location lastCancelPos;
    private final int[] badLimit;
    @Deprecated(since = "2.0.0")
    public static boolean physicsFreeze;
    @Deprecated(since = "2.0.0")
    public static boolean itemFreeze;
    protected final Long2ObjectOpenHashMap<Boolean> badChunks;
    private final Long2ObjectOpenHashMap<int[]> counter;
    private int lastX;
    private int lastZ;
    private int[] lastCount;
    protected int physSkip;
    protected boolean physCancel;
    protected long physCancelPair;
    protected long physStart;
    protected long physTick;
    
    public ChunkListener() {
        this.rateLimit = 0;
        this.badLimit = new int[] { Settings.settings().TICK_LIMITER.PHYSICS_MS, Settings.settings().TICK_LIMITER.FALLING, Settings.settings().TICK_LIMITER.ITEMS };
        this.badChunks = new Long2ObjectOpenHashMap<Boolean>();
        this.counter = new Long2ObjectOpenHashMap<int[]>();
        this.lastX = Integer.MIN_VALUE;
        this.lastZ = Integer.MIN_VALUE;
        if (Settings.settings().TICK_LIMITER.ENABLED) {
            final PluginManager plm = Bukkit.getPluginManager();
            final Plugin plugin = Fawe.platform().getPlugin();
            plm.registerEvents((Listener)this, plugin);
            TaskManager.taskManager().repeat(() -> {
                final Location tmpLoc = this.lastCancelPos;
                if (tmpLoc != null) {
                    ChunkListener.LOGGER.info("[FAWE Tick Limiter] Detected and cancelled physics lag source at {}", (Object)tmpLoc);
                }
                --this.rateLimit;
                ChunkListener.physicsFreeze = false;
                ChunkListener.itemFreeze = false;
                this.lastZ = Integer.MIN_VALUE;
                this.physSkip = 0;
                this.physCancelPair = Long.MIN_VALUE;
                this.physCancel = false;
                this.lastCancelPos = null;
                this.counter.clear();
                this.badChunks.long2ObjectEntrySet().iterator();
                final ObjectIterator objectIterator;
                while (objectIterator.hasNext()) {
                    final Long2ObjectMap.Entry entry = (Long2ObjectMap.Entry)objectIterator.next();
                    final long key = entry.getLongKey();
                    final int x = MathMan.unpairIntX(key);
                    final int z = MathMan.unpairIntY(key);
                    this.counter.put(key, this.badLimit);
                }
                this.badChunks.clear();
            }, Settings.settings().TICK_LIMITER.INTERVAL);
        }
    }
    
    protected abstract int getDepth(final Exception ex);
    
    protected abstract StackTraceElement getElement(final Exception ex, final int index);
    
    @Deprecated(since = "2.0.0")
    public int[] getCount(final int cx, final int cz) {
        if (this.lastX == cx && this.lastZ == cz) {
            return this.lastCount;
        }
        this.lastX = cx;
        this.lastZ = cz;
        final long pair = MathMan.pairInt(cx, cz);
        final int[] lastCount = this.counter.get(pair);
        this.lastCount = lastCount;
        int[] tmp = lastCount;
        if (tmp == null) {
            tmp = (this.lastCount = new int[3]);
            this.counter.put(pair, tmp);
        }
        return tmp;
    }
    
    @Deprecated(since = "2.0.0")
    public void cleanup(final Chunk chunk) {
        for (final Entity entity : chunk.getEntities()) {
            if (entity.getType() == EntityType.DROPPED_ITEM) {
                entity.remove();
            }
        }
    }
    
    @Deprecated(since = "2.0.0")
    public final void reset() {
        this.physSkip = 0;
        this.physStart = System.currentTimeMillis();
        this.physCancel = false;
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final BlockExplodeEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final BlockBurnEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final BlockCanBuildEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final BlockDamageEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final BlockDispenseEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final BlockExpEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final BlockFadeEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final BlockFromToEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final BlockGrowEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final BlockIgniteEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final BlockPlaceEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final FurnaceBurnEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final FurnaceSmeltEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final LeavesDecayEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final NotePlayEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final SignChangeEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void event(final BlockRedstoneEvent event) {
        this.reset();
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPhysics(final BlockPhysicsEvent event) {
        if (ChunkListener.physicsFreeze) {
            event.setCancelled(true);
            return;
        }
        if (this.physCancel) {
            final Block block = event.getBlock();
            final long pair = MathMan.pairInt(block.getX() >> 4, block.getZ() >> 4);
            if (this.physCancelPair == pair) {
                event.setCancelled(true);
                return;
            }
            if (this.badChunks.containsKey(pair)) {
                this.physCancelPair = pair;
                event.setCancelled(true);
                return;
            }
        }
        else {
            if ((++this.physSkip & 0x3FF) != 0x0) {
                return;
            }
            final FaweTimer timer = Fawe.instance().getTimer();
            if (timer.getTick() != this.physTick) {
                this.physTick = timer.getTick();
                this.physStart = System.currentTimeMillis();
                return;
            }
            if (System.currentTimeMillis() - this.physStart < Settings.settings().TICK_LIMITER.PHYSICS_MS) {
                return;
            }
        }
        final Exception e = new Exception();
        final int depth = this.getDepth(e);
        if (depth >= 256 && this.containsSetAir(e, event)) {
            final Block block2 = event.getBlock();
            final int cx = block2.getX() >> 4;
            final int cz = block2.getZ() >> 4;
            this.physCancelPair = MathMan.pairInt(cx, cz);
            if (this.rateLimit <= 0) {
                this.rateLimit = 20;
                this.lastCancelPos = block2.getLocation();
            }
            this.cancelNearby(cx, cz);
            event.setCancelled(true);
            this.physCancel = true;
            return;
        }
        this.physSkip = 1;
        this.physCancel = false;
    }
    
    protected boolean containsSetAir(final Exception e, final BlockPhysicsEvent event) {
        for (int frame = 25; frame < 35; ++frame) {
            final StackTraceElement elem = this.getElement(e, frame);
            if (elem != null) {
                final String methodName = elem.getMethodName();
                if ((methodName.charAt(0) == 's' && methodName.length() == 6) || methodName.length() == 14) {
                    return true;
                }
            }
        }
        return false;
    }
    
    protected void cancelNearby(final int cx, final int cz) {
        this.cancel(cx, cz);
        this.cancel(cx + 1, cz);
        this.cancel(cx - 1, cz);
        this.cancel(cx, cz + 1);
        this.cancel(cx, cz - 1);
        this.cancel(cx - 1, cz - 1);
        this.cancel(cx - 1, cz + 1);
        this.cancel(cx + 1, cz - 1);
        this.cancel(cx + 1, cz + 1);
    }
    
    private void cancel(final int cx, final int cz) {
        final long key = MathMan.pairInt(cx, cz);
        this.badChunks.put(key, true);
        this.counter.put(key, this.badLimit);
        final int[] count = this.getCount(cx, cz);
        count[0] = Integer.MAX_VALUE;
        count[2] = (count[1] = Integer.MAX_VALUE);
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onBlockChange(final EntityChangeBlockEvent event) {
        if (ChunkListener.physicsFreeze) {
            event.setCancelled(true);
            return;
        }
        final Block block = event.getBlock();
        final int x = block.getX();
        final int z = block.getZ();
        final int cx = x >> 4;
        final int cz = z >> 4;
        final int[] count = this.getCount(cx, cz);
        if (count[1] >= Settings.settings().TICK_LIMITER.FALLING) {
            event.setCancelled(true);
            return;
        }
        if (event.getEntityType() == EntityType.FALLING_BLOCK && ++count[1] >= Settings.settings().TICK_LIMITER.FALLING) {
            if (Fawe.instance().getTimer().getTPS() < 18.0) {
                this.cancelNearby(cx, cz);
                if (this.rateLimit <= 0) {
                    this.rateLimit = 20;
                    this.lastCancelPos = block.getLocation();
                }
                event.setCancelled(true);
            }
            else {
                count[1] = 0;
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onChunkLoad(final ChunkLoadEvent event) {
        if (!Settings.settings().TICK_LIMITER.FIREWORKS_LOAD_CHUNKS) {
            final Chunk chunk = event.getChunk();
            final Entity[] entities = chunk.getEntities();
            final World world = chunk.getWorld();
            final Exception e = new Exception();
            final int start = 14;
            final int end = 22;
            for (int depth = Math.min(end, this.getDepth(e)), frame = start; frame < depth; ++frame) {
                final StackTraceElement elem = this.getElement(e, frame);
                if (elem == null) {
                    return;
                }
                final String className = elem.getClassName();
                final int len = className.length();
                if (len > 15 && className.charAt(len - 15) == 'E' && className.endsWith("EntityFireworks")) {
                    for (final Entity ent : world.getEntities()) {
                        if (ent.getType() == EntityType.FIREWORK) {
                            final Vector velocity = ent.getVelocity();
                            final double vertical = Math.abs(velocity.getY());
                            if (Math.abs(velocity.getX()) <= vertical && Math.abs(velocity.getZ()) <= vertical) {
                                continue;
                            }
                            ChunkListener.LOGGER.warn("[FAWE `tick-limiter`] Detected and cancelled rogue FireWork at {}", (Object)ent.getLocation());
                            ent.remove();
                        }
                    }
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onItemSpawn(final ItemSpawnEvent event) {
        if (ChunkListener.physicsFreeze) {
            event.setCancelled(true);
            return;
        }
        final Location loc = event.getLocation();
        final int cx = loc.getBlockX() >> 4;
        final int cz = loc.getBlockZ() >> 4;
        final int[] count = this.getCount(cx, cz);
        if (count[2] >= Settings.settings().TICK_LIMITER.ITEMS) {
            event.setCancelled(true);
            return;
        }
        if (++count[2] >= Settings.settings().TICK_LIMITER.ITEMS) {
            this.cleanup(loc.getChunk());
            this.cancelNearby(cx, cz);
            if (this.rateLimit <= 0) {
                this.rateLimit = 20;
                ChunkListener.LOGGER.warn("[FAWE `tick-limiter`] Detected and cancelled item lag source at {}", (Object)loc);
            }
            event.setCancelled(true);
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        ChunkListener.physicsFreeze = false;
        ChunkListener.itemFreeze = false;
    }
}
