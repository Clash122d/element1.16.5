// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code;

import xuan.cat.fartherviewdistance.api.branch.packet.PacketMapChunkEvent;
import xuan.cat.fartherviewdistance.api.branch.packet.PacketEvent;
import org.bukkit.Location;
import java.util.function.Consumer;
import java.util.Objects;
import org.bukkit.block.data.BlockData;
import org.bukkit.event.Event;
import xuan.cat.fartherviewdistance.api.event.PlayerSendExtendChunkEvent;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;
import java.util.Iterator;
import xuan.cat.fartherviewdistance.api.branch.BranchNBT;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import org.bukkit.Chunk;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;
import xuan.cat.fartherviewdistance.code.data.viewmap.ViewMap;
import java.util.HashMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Executors;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import xuan.cat.fartherviewdistance.code.data.viewmap.ViewShape;
import xuan.cat.fartherviewdistance.code.data.LangFiles;
import xuan.cat.fartherviewdistance.code.data.CumulativeReport;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.List;
import org.bukkit.World;
import xuan.cat.fartherviewdistance.code.data.NetworkTraffic;
import xuan.cat.fartherviewdistance.code.data.PlayerChunkView;
import org.bukkit.entity.Player;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.ScheduledExecutorService;
import java.util.Random;
import org.bukkit.scheduler.BukkitTask;
import java.util.Set;
import xuan.cat.fartherviewdistance.api.branch.BranchPacket;
import xuan.cat.fartherviewdistance.api.branch.BranchMinecraft;
import org.bukkit.plugin.Plugin;
import xuan.cat.fartherviewdistance.code.data.ConfigData;

public final class ChunkServer
{
    private final ConfigData configData;
    private final Plugin plugin;
    private boolean running;
    public final BranchMinecraft branchMinecraft;
    public final BranchPacket branchPacket;
    private final Set<BukkitTask> bukkitTasks;
    public static final Random random;
    private ScheduledExecutorService multithreadedService;
    private AtomicBoolean multithreadedCanRun;
    public final Map<Player, PlayerChunkView> playersViewMap;
    private final NetworkTraffic serverNetworkTraffic;
    private final Map<World, NetworkTraffic> worldsNetworkTraffic;
    private List<World> lastWorldList;
    private final AtomicInteger serverGeneratedChunk;
    public final CumulativeReport serverCumulativeReport;
    private final Map<World, AtomicInteger> worldsGeneratedChunk;
    public final Map<World, CumulativeReport> worldsCumulativeReport;
    private final Set<Runnable> waitMoveSyncQueue;
    public final Map<Integer, CumulativeReport> threadsCumulativeReport;
    public final Set<Thread> threadsSet;
    public volatile boolean globalPause;
    public final LangFiles lang;
    private final ViewShape viewShape;
    
    public ChunkServer(final ConfigData configData, final Plugin plugin, final ViewShape viewShape, final BranchMinecraft branchMinecraft, final BranchPacket branchPacket) {
        this.running = true;
        this.bukkitTasks = (Set<BukkitTask>)ConcurrentHashMap.newKeySet();
        this.playersViewMap = new ConcurrentHashMap<Player, PlayerChunkView>();
        this.serverNetworkTraffic = new NetworkTraffic();
        this.worldsNetworkTraffic = new ConcurrentHashMap<World, NetworkTraffic>();
        this.lastWorldList = new ArrayList<World>();
        this.serverGeneratedChunk = new AtomicInteger(0);
        this.serverCumulativeReport = new CumulativeReport();
        this.worldsGeneratedChunk = new ConcurrentHashMap<World, AtomicInteger>();
        this.worldsCumulativeReport = new ConcurrentHashMap<World, CumulativeReport>();
        this.waitMoveSyncQueue = (Set<Runnable>)ConcurrentHashMap.newKeySet();
        this.threadsCumulativeReport = new ConcurrentHashMap<Integer, CumulativeReport>();
        this.threadsSet = (Set<Thread>)ConcurrentHashMap.newKeySet();
        this.globalPause = false;
        this.lang = new LangFiles();
        this.configData = configData;
        this.plugin = plugin;
        this.branchMinecraft = branchMinecraft;
        this.branchPacket = branchPacket;
        this.viewShape = viewShape;
        final BukkitScheduler scheduler = Bukkit.getScheduler();
        this.bukkitTasks.add(scheduler.runTaskTimer(plugin, this::tickSync, 0L, 1L));
        this.bukkitTasks.add(scheduler.runTaskTimerAsynchronously(plugin, this::tickAsync, 0L, 1L));
        this.bukkitTasks.add(scheduler.runTaskTimerAsynchronously(plugin, this::tickReport, 0L, 20L));
        this.reloadMultithreaded();
    }
    
    public PlayerChunkView initView(final Player player) {
        final PlayerChunkView view = new PlayerChunkView(player, this.configData, this.viewShape, this.branchPacket);
        this.playersViewMap.put(player, view);
        return view;
    }
    
    public void clearView(final Player player) {
        this.playersViewMap.remove(player);
    }
    
    public PlayerChunkView getView(final Player player) {
        return this.playersViewMap.get(player);
    }
    
    public synchronized void reloadMultithreaded() {
        if (this.multithreadedCanRun != null) {
            this.multithreadedCanRun.set(false);
        }
        if (this.multithreadedService != null) {
            this.multithreadedService.shutdown();
        }
        this.threadsCumulativeReport.clear();
        this.threadsSet.clear();
        this.playersViewMap.values().forEach(view -> view.waitSend = false);
        final AtomicBoolean canRun = new AtomicBoolean(true);
        this.multithreadedCanRun = canRun;
        (this.multithreadedService = Executors.newScheduledThreadPool(this.configData.asyncThreadAmount + 1)).schedule(() -> {
            final Thread thread = Thread.currentThread();
            thread.setName("FartherViewDistance View thread");
            thread.setPriority(3);
            this.threadsSet.add(thread);
            this.runView(canRun);
            return;
        }, 0L, TimeUnit.MILLISECONDS);
        for (int index = 0; index < this.configData.asyncThreadAmount; ++index) {
            final int threadNumber = index;
            final CumulativeReport threadCumulativeReport = new CumulativeReport();
            this.threadsCumulativeReport.put(index, threadCumulativeReport);
            this.multithreadedService.schedule(() -> {
                final Thread thread2 = Thread.currentThread();
                thread2.setName("FartherViewDistance AsyncTick thread #" + threadNumber);
                thread2.setPriority(2);
                this.threadsSet.add(thread2);
                this.runThread(canRun, threadCumulativeReport);
                return;
            }, 0L, TimeUnit.MILLISECONDS);
        }
    }
    
    public void initWorld(final World world) {
        this.worldsNetworkTraffic.put(world, new NetworkTraffic());
        this.worldsCumulativeReport.put(world, new CumulativeReport());
        this.worldsGeneratedChunk.put(world, new AtomicInteger(0));
    }
    
    public void clearWorld(final World world) {
        this.worldsNetworkTraffic.remove(world);
        this.worldsCumulativeReport.remove(world);
        this.worldsGeneratedChunk.remove(world);
    }
    
    private void tickSync() {
        final List<World> worldList = Bukkit.getWorlds();
        Collections.shuffle(worldList);
        this.lastWorldList = worldList;
        this.waitMoveSyncQueue.removeIf(runnable -> {
            try {
                runnable.run();
            }
            catch (final Exception exception) {
                exception.printStackTrace();
            }
            return true;
        });
    }
    
    private void tickAsync() {
        this.serverNetworkTraffic.next();
        this.worldsNetworkTraffic.values().forEach(NetworkTraffic::next);
        this.playersViewMap.values().forEach(view -> {
            view.networkTraffic.next();
            view.networkSpeed.next();
            return;
        });
        this.serverGeneratedChunk.set(0);
        this.worldsGeneratedChunk.values().forEach(generatedChunk -> generatedChunk.set(0));
    }
    
    private void tickReport() {
        this.serverCumulativeReport.next();
        this.worldsCumulativeReport.values().forEach(CumulativeReport::next);
        this.playersViewMap.values().forEach(view -> view.cumulativeReport.next());
        this.threadsCumulativeReport.values().forEach(CumulativeReport::next);
    }
    
    private void runView(final AtomicBoolean canRun) {
        while (canRun.get()) {
            final long startTime = System.currentTimeMillis();
            try {
                this.playersViewMap.forEach((player, view) -> {
                    if (!view.install()) {
                        view.updateDistance();
                    }
                    view.moveTooFast = view.overSpeed();
                    return;
                });
            }
            catch (final Exception exception) {
                exception.printStackTrace();
            }
            final long endTime = System.currentTimeMillis();
            final long needSleep = 50L - (endTime - startTime);
            if (needSleep > 0L) {
                try {
                    Thread.sleep(needSleep);
                }
                catch (final InterruptedException ex) {}
            }
        }
    }
    
    private void runThread(final AtomicBoolean canRun, final CumulativeReport threadCumulativeReport) {
        while (canRun.get()) {
            final long startTime = System.currentTimeMillis();
            final long effectiveTime = startTime + 50L;
            if (!this.globalPause) {
                try {
                    final List<World> worldList = this.lastWorldList;
                    final List<PlayerChunkView> viewList = Arrays.asList((PlayerChunkView[])this.playersViewMap.values().toArray((T[])new PlayerChunkView[0]));
                    Collections.shuffle(viewList);
                    for (final PlayerChunkView view : viewList) {
                        view.move();
                    }
                    final Map<World, List<PlayerChunkView>> worldsViews = new HashMap<World, List<PlayerChunkView>>();
                    for (final PlayerChunkView view2 : viewList) {
                        worldsViews.computeIfAbsent(view2.getLastWorld(), key -> new ArrayList()).add(view2);
                    }
                Label_1368:
                    for (final World world : worldList) {
                        final ConfigData.World configWorld = this.configData.getWorld(world.getName());
                        if (!configWorld.enable) {
                            continue;
                        }
                        final CumulativeReport worldCumulativeReport = this.worldsCumulativeReport.get(world);
                        if (worldCumulativeReport == null) {
                            continue;
                        }
                        final NetworkTraffic worldNetworkTraffic = this.worldsNetworkTraffic.get(world);
                        if (worldNetworkTraffic == null) {
                            continue;
                        }
                        if (this.serverNetworkTraffic.exceed(this.configData.getServerSendTickMaxBytes())) {
                            break;
                        }
                        if (worldNetworkTraffic.exceed(configWorld.getWorldSendTickMaxBytes())) {
                            continue;
                        }
                        final AtomicInteger worldGeneratedChunk = this.worldsGeneratedChunk.getOrDefault(world, new AtomicInteger(Integer.MAX_VALUE));
                        boolean playersFull = false;
                    Label_1365:
                        while (!playersFull && effectiveTime >= System.currentTimeMillis()) {
                            playersFull = true;
                            for (final PlayerChunkView view3 : worldsViews.getOrDefault(world, new ArrayList<PlayerChunkView>(0))) {
                                if (this.serverNetworkTraffic.exceed(this.configData.getServerSendTickMaxBytes())) {
                                    break Label_1368;
                                }
                                if (worldNetworkTraffic.exceed(configWorld.getWorldSendTickMaxBytes())) {
                                    break Label_1365;
                                }
                                synchronized (view3.networkTraffic) {
                                    final Integer forciblySendSecondMaxBytes = view3.forciblySendSecondMaxBytes;
                                    if (view3.networkTraffic.exceed((forciblySendSecondMaxBytes != null) ? ((int)(forciblySendSecondMaxBytes * this.configData.playerNetworkSpeedUseDegree) / 20) : configWorld.getPlayerSendTickMaxBytes())) {
                                        continue;
                                    }
                                    if (this.configData.autoAdaptPlayerNetworkSpeed && view3.networkTraffic.exceed(Math.max(1, view3.networkSpeed.avg() * 50))) {
                                        continue;
                                    }
                                }
                                if (view3.waitSend) {
                                    playersFull = false;
                                }
                                else {
                                    if (view3.moveTooFast) {
                                        continue;
                                    }
                                    view3.waitSend = true;
                                    final long syncKey = view3.syncKey;
                                    final Long chunkKey = view3.next();
                                    if (chunkKey == null) {
                                        view3.waitSend = false;
                                    }
                                    else {
                                        playersFull = false;
                                        final int chunkX = ViewMap.getX(chunkKey);
                                        final int chunkZ = ViewMap.getZ(chunkKey);
                                        Label_1344: {
                                            List<Runnable> asyncRunnable = null;
                                            BranchChunkLight chunkLight = null;
                                            if (!this.configData.disableFastProcess) {
                                                try {
                                                    if (configWorld.readServerLoadedChunk) {
                                                        final BranchChunk chunk = this.branchMinecraft.getChunkFromMemoryCache(world, chunkX, chunkZ);
                                                        if (chunk != null) {
                                                            this.serverCumulativeReport.increaseLoadFast();
                                                            worldCumulativeReport.increaseLoadFast();
                                                            view3.cumulativeReport.increaseLoadFast();
                                                            threadCumulativeReport.increaseLoadFast();
                                                            asyncRunnable = new ArrayList<Runnable>();
                                                            chunkLight = this.branchMinecraft.fromLight(world);
                                                            final BranchNBT chunkNBT = chunk.toNBT(chunkLight, asyncRunnable);
                                                            asyncRunnable.forEach(Runnable::run);
                                                            this.sendChunk(world, configWorld, worldNetworkTraffic, view3, chunkX, chunkZ, chunkNBT, chunkLight, syncKey, worldCumulativeReport, threadCumulativeReport);
                                                            break Label_1344;
                                                        }
                                                    }
                                                }
                                                catch (final NullPointerException | NoClassDefFoundError | NoSuchMethodError | NoSuchFieldError exception) {
                                                    exception.printStackTrace();
                                                }
                                                catch (final Exception ex2) {}
                                                try {
                                                    final BranchNBT chunkNBT2 = this.branchMinecraft.getChunkNBTFromDisk(world, chunkX, chunkZ);
                                                    if (chunkNBT2 != null && this.branchMinecraft.fromStatus(chunkNBT2).isAbove(BranchChunk.Status.FULL)) {
                                                        this.serverCumulativeReport.increaseLoadFast();
                                                        worldCumulativeReport.increaseLoadFast();
                                                        view3.cumulativeReport.increaseLoadFast();
                                                        threadCumulativeReport.increaseLoadFast();
                                                        this.sendChunk(world, configWorld, worldNetworkTraffic, view3, chunkX, chunkZ, chunkNBT2, this.branchMinecraft.fromLight(world, chunkNBT2), syncKey, worldCumulativeReport, threadCumulativeReport);
                                                        break Label_1344;
                                                    }
                                                }
                                                catch (final NullPointerException | NoClassDefFoundError | NoSuchMethodError | NoSuchFieldError exception) {
                                                    exception.printStackTrace();
                                                }
                                                catch (final Exception ex3) {}
                                            }
                                            final boolean canGenerated = this.serverGeneratedChunk.get() < this.configData.serverTickMaxGenerateAmount && worldGeneratedChunk.get() < configWorld.worldTickMaxGenerateAmount;
                                            if (canGenerated) {
                                                this.serverGeneratedChunk.incrementAndGet();
                                                worldGeneratedChunk.incrementAndGet();
                                            }
                                            try {
                                                final Chunk chunk2 = world.getChunkAtAsync(chunkX, chunkZ, canGenerated, true).get();
                                                Label_1160: {
                                                    if (chunk2 != null) {
                                                        this.serverCumulativeReport.increaseLoadSlow();
                                                        worldCumulativeReport.increaseLoadSlow();
                                                        view3.cumulativeReport.increaseLoadSlow();
                                                        threadCumulativeReport.increaseLoadSlow();
                                                        try {
                                                            final List<Runnable> asyncRunnable2 = new ArrayList<Runnable>();
                                                            final BranchChunkLight chunkLight2 = this.branchMinecraft.fromLight(world);
                                                            final BranchNBT chunkNBT3 = this.branchMinecraft.fromChunk(world, chunk2).toNBT(chunkLight2, asyncRunnable2);
                                                            asyncRunnable2.forEach(Runnable::run);
                                                            this.sendChunk(world, configWorld, worldNetworkTraffic, view3, chunkX, chunkZ, chunkNBT3, chunkLight2, syncKey, worldCumulativeReport, threadCumulativeReport);
                                                            break Label_1344;
                                                        }
                                                        catch (final NullPointerException | NoClassDefFoundError | NoSuchMethodError | NoSuchFieldError exception2) {
                                                            exception2.printStackTrace();
                                                            break Label_1160;
                                                        }
                                                        catch (final Exception ex4) {
                                                            break Label_1160;
                                                        }
                                                    }
                                                    if (this.configData.serverTickMaxGenerateAmount > 0 && configWorld.worldTickMaxGenerateAmount > 0) {
                                                        view3.remove(chunkX, chunkZ);
                                                    }
                                                }
                                            }
                                            catch (final ExecutionException ignored) {
                                                view3.remove(chunkX, chunkZ);
                                            }
                                            catch (final NoSuchMethodError methodError) {
                                                if (canGenerated) {
                                                    this.serverCumulativeReport.increaseLoadSlow();
                                                    worldCumulativeReport.increaseLoadSlow();
                                                    view3.cumulativeReport.increaseLoadSlow();
                                                    threadCumulativeReport.increaseLoadSlow();
                                                    try {
                                                        final List<Runnable> asyncRunnable2 = new ArrayList<Runnable>();
                                                        final BranchChunkLight chunkLight2 = this.branchMinecraft.fromLight(world);
                                                        final CompletableFuture<BranchNBT> syncNBT = new CompletableFuture<BranchNBT>();
                                                        this.waitMoveSyncQueue.add(() -> syncNBT.complete(this.branchMinecraft.fromChunk(world, world.getChunkAt(chunkX, chunkZ)).toNBT(chunkLight, asyncRunnable)));
                                                        final BranchNBT chunkNBT4 = syncNBT.get();
                                                        asyncRunnable2.forEach(Runnable::run);
                                                        this.sendChunk(world, configWorld, worldNetworkTraffic, view3, chunkX, chunkZ, chunkNBT4, chunkLight2, syncKey, worldCumulativeReport, threadCumulativeReport);
                                                    }
                                                    catch (final NullPointerException | NoClassDefFoundError | NoSuchMethodError | NoSuchFieldError exception2) {
                                                        exception2.printStackTrace();
                                                    }
                                                    catch (final Exception ex5) {}
                                                }
                                            }
                                            catch (final InterruptedException ex6) {}
                                            catch (final Exception ex) {
                                                ex.printStackTrace();
                                            }
                                        }
                                        view3.waitSend = false;
                                    }
                                }
                            }
                            try {
                                Thread.sleep(0L);
                            }
                            catch (final InterruptedException ex7) {}
                        }
                    }
                }
                catch (final Exception exception3) {
                    exception3.printStackTrace();
                }
            }
            final long endTime = System.currentTimeMillis();
            final long needSleep = 50L - (endTime - startTime);
            if (needSleep > 0L) {
                try {
                    Thread.sleep(needSleep);
                }
                catch (final InterruptedException ex8) {}
            }
        }
    }
    
    private void sendChunk(final World world, final ConfigData.World configWorld, final NetworkTraffic worldNetworkTraffic, final PlayerChunkView view, final int chunkX, final int chunkZ, final BranchNBT chunkNBT, final BranchChunkLight chunkLight, final long syncKey, final CumulativeReport worldCumulativeReport, final CumulativeReport threadCumulativeReport) {
        final BranchChunk chunk = this.branchMinecraft.fromChunk(world, chunkX, chunkZ, chunkNBT, this.configData.calculateMissingHeightMap);
        final PlayerSendExtendChunkEvent event = new PlayerSendExtendChunkEvent(view.viewAPI, chunk, world);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        if (configWorld.preventXray != null && configWorld.preventXray.size() > 0) {
            for (final Map.Entry<BlockData, BlockData[]> conversionMap : configWorld.preventXray.entrySet()) {
                chunk.replaceAllMaterial(conversionMap.getValue(), conversionMap.getKey());
            }
        }
        final AtomicInteger consumeTraffic = new AtomicInteger(0);
        final BranchPacket branchPacket = this.branchPacket;
        final BranchChunk branchChunk = chunk;
        final boolean sendTitleData = configWorld.sendTitleData;
        final AtomicInteger obj = consumeTraffic;
        Objects.requireNonNull(obj);
        final Consumer<Player> chunkAndLightPacket = branchPacket.sendChunkAndLight(branchChunk, chunkLight, sendTitleData, obj::addAndGet);
        synchronized (view.networkSpeed) {
            final Location nowLoc = view.getPlayer().getLocation();
            final int nowChunkX = nowLoc.getBlockX() >> 4;
            final int nowChunkZ = nowLoc.getBlockZ() >> 4;
            final ViewMap viewMap = view.getMap();
            if (world != nowLoc.getWorld()) {
                view.getMap().markWaitPosition(chunkX, chunkZ);
                return;
            }
            if (view.getMap().isWaitPosition(chunkX, chunkZ)) {
                return;
            }
            if (this.viewShape.isInsideEdge(nowChunkX, nowChunkZ, chunkX, chunkZ, viewMap.serverDistance)) {
                return;
            }
            if (view.syncKey != syncKey) {
                return;
            }
            if (!this.running) {
                return;
            }
            final boolean needMeasure = this.configData.autoAdaptPlayerNetworkSpeed && ((view.networkSpeed.speedID == null && view.networkSpeed.speedTimestamp + 1000L <= System.currentTimeMillis()) || view.networkSpeed.speedTimestamp + 30000L <= System.currentTimeMillis());
            if (needMeasure) {
                if (view.networkSpeed.speedID != null) {
                    view.networkSpeed.add(30000, 0);
                }
                final long pingID = ChunkServer.random.nextLong();
                view.networkSpeed.pingID = pingID;
                view.networkSpeed.pingTimestamp = System.currentTimeMillis();
                this.branchPacket.sendKeepAlive(view.getPlayer(), pingID);
            }
            chunkAndLightPacket.accept(view.getPlayer());
            this.serverNetworkTraffic.use(consumeTraffic.get());
            worldNetworkTraffic.use(consumeTraffic.get());
            view.networkTraffic.use(consumeTraffic.get());
            this.serverCumulativeReport.addConsume(consumeTraffic.get());
            worldCumulativeReport.addConsume(consumeTraffic.get());
            view.cumulativeReport.addConsume(consumeTraffic.get());
            threadCumulativeReport.addConsume(consumeTraffic.get());
            if (needMeasure) {
                final long speedID = ChunkServer.random.nextLong();
                view.networkSpeed.speedID = speedID;
                view.networkSpeed.speedConsume = consumeTraffic.get();
                view.networkSpeed.speedTimestamp = System.currentTimeMillis();
                this.branchPacket.sendKeepAlive(view.getPlayer(), speedID);
            }
        }
    }
    
    public void packetEvent(final Player player, final PacketEvent event) {
        final PlayerChunkView view = this.getView(player);
        if (view == null) {
            return;
        }
        if (event instanceof PacketMapChunkEvent) {
            final PacketMapChunkEvent chunkEvent = (PacketMapChunkEvent)event;
            view.send(chunkEvent.getChunkX(), chunkEvent.getChunkZ());
        }
    }
    
    public void respawnView(final Player player) {
        final PlayerChunkView view = this.getView(player);
        if (view == null) {
            return;
        }
        view.delay();
        this.waitMoveSyncQueue.add(() -> this.branchPacket.sendViewDistance(player, view.getMap().extendDistance));
    }
    
    public void unloadView(final Player player, final Location from, final Location move) {
        final PlayerChunkView view = this.getView(player);
        if (view == null) {
            return;
        }
        final int blockDistance = view.getMap().extendDistance << 4;
        if (from.getWorld() != move.getWorld()) {
            view.unload();
        }
        else if (Math.abs(from.getX() - move.getX()) >= blockDistance || Math.abs(from.getZ() - move.getZ()) >= blockDistance) {
            view.unload();
        }
    }
    
    void close() {
        this.running = false;
        for (final BukkitTask task : this.bukkitTasks) {
            task.cancel();
        }
        this.multithreadedService.shutdown();
    }
    
    static {
        random = new Random();
    }
}
