// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.boards;

import com.google.common.cache.RemovalCause;
import com.google.common.cache.RemovalNotification;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.OfflinePlayer;
import java.util.Iterator;
import us.ajg0702.leaderboards.cache.BlockingFetch;
import us.ajg0702.leaderboards.cache.CacheMethod;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.concurrent.BlockingQueue;
import us.ajg0702.leaderboards.nms.legacy.ThreadFactoryProxy;
import java.util.concurrent.ArrayBlockingQueue;
import us.ajg0702.leaderboards.cache.methods.MysqlMethod;
import us.ajg0702.leaderboards.Debug;
import java.util.concurrent.ConcurrentHashMap;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import org.jetbrains.annotations.NotNull;
import com.google.common.cache.CacheLoader;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.HashMap;
import us.ajg0702.leaderboards.utils.Cached;
import us.ajg0702.leaderboards.boards.keys.ExtraKey;
import us.ajg0702.leaderboards.boards.keys.PlayerBoardType;
import us.ajg0702.leaderboards.boards.keys.BoardType;
import java.util.UUID;
import com.google.common.cache.LoadingCache;
import java.util.List;
import us.ajg0702.leaderboards.boards.keys.PositionBoardType;
import java.util.Map;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.ThreadPoolExecutor;

public class TopManager
{
    private final ThreadPoolExecutor fetchService;
    private boolean shutdown;
    private final AtomicInteger fetching;
    private final LeaderboardPlugin plugin;
    Map<PositionBoardType, Long> positionLastRefresh;
    List<PositionBoardType> positionFetching;
    LoadingCache<PositionBoardType, StatEntry> positionCache;
    public final Map<UUID, Map<BoardType, Integer>> positionPlayerCache;
    Map<PlayerBoardType, Long> statEntryLastRefresh;
    LoadingCache<PlayerBoardType, StatEntry> statEntryCache;
    Map<String, Long> boardSizeLastRefresh;
    LoadingCache<String, Integer> boardSizeCache;
    List<String> boardCache;
    long lastGetBoard;
    List<Integer> rolling;
    LoadingCache<BoardType, Long> lastResetCache;
    Map<ExtraKey, Cached<String>> extraCache;
    long lastLargeAverage;
    
    public void shutdown() {
        this.fetchService.shutdownNow();
        this.positionLastRefresh.clear();
        this.positionFetching.clear();
        this.statEntryLastRefresh.clear();
        this.statEntryCache.invalidateAll();
        this.shutdown = true;
    }
    
    public TopManager(final LeaderboardPlugin pl, final List<String> initialBoards) {
        this.shutdown = false;
        this.fetching = new AtomicInteger(0);
        this.positionLastRefresh = new HashMap<PositionBoardType, Long>();
        this.positionFetching = new CopyOnWriteArrayList<PositionBoardType>();
        this.positionCache = (LoadingCache<PositionBoardType, StatEntry>)CacheBuilder.newBuilder().expireAfterAccess(1L, TimeUnit.HOURS).refreshAfterWrite(5L, TimeUnit.SECONDS).maximumSize(10000L).removalListener(notification -> {
            if (this.shutdown) {
                return;
            }
            if (!notification.getCause().equals((Object)RemovalCause.REPLACED)) {
                this.positionLastRefresh.remove(notification.getKey());
            }
        }).build((CacheLoader)new CacheLoader<PositionBoardType, StatEntry>() {
            @NotNull
            public StatEntry load(@NotNull final PositionBoardType key) {
                return TopManager.this.plugin.getCache().getStat(key.getPosition(), key.getBoard(), key.getType());
            }
            
            @NotNull
            public ListenableFuture<StatEntry> reload(@NotNull final PositionBoardType key, @NotNull final StatEntry oldValue) {
                if (TopManager.this.shutdown) {
                    return (ListenableFuture<StatEntry>)Futures.immediateFuture((Object)oldValue);
                }
                if (TopManager.this.plugin.isShuttingDown() || System.currentTimeMillis() - TopManager.this.positionLastRefresh.getOrDefault(key, 0L) < TopManager.this.cacheTime()) {
                    return (ListenableFuture<StatEntry>)Futures.immediateFuture((Object)oldValue);
                }
                final ListenableFutureTask<StatEntry> task = (ListenableFutureTask<StatEntry>)ListenableFutureTask.create(() -> {
                    TopManager.this.positionLastRefresh.put(key, System.currentTimeMillis());
                    return TopManager.this.plugin.getCache().getStat(key.getPosition(), key.getBoard(), key.getType());
                });
                if (TopManager.this.plugin.isShuttingDown()) {
                    return (ListenableFuture<StatEntry>)Futures.immediateFuture((Object)oldValue);
                }
                TopManager.this.fetchService.execute((Runnable)task);
                return (ListenableFuture<StatEntry>)task;
            }
        });
        this.positionPlayerCache = new ConcurrentHashMap<UUID, Map<BoardType, Integer>>();
        this.statEntryLastRefresh = new HashMap<PlayerBoardType, Long>();
        this.statEntryCache = (LoadingCache<PlayerBoardType, StatEntry>)CacheBuilder.newBuilder().expireAfterAccess(1L, TimeUnit.HOURS).refreshAfterWrite(1L, TimeUnit.SECONDS).maximumSize(10000L).removalListener(notification -> {
            if (this.shutdown) {
                return;
            }
            if (!notification.getCause().equals((Object)RemovalCause.REPLACED)) {
                this.statEntryLastRefresh.remove(notification.getKey());
            }
        }).build((CacheLoader)new CacheLoader<PlayerBoardType, StatEntry>() {
            @NotNull
            public StatEntry load(@NotNull final PlayerBoardType key) {
                return TopManager.this.plugin.getCache().getStatEntry(key.getPlayer(), key.getBoard(), key.getType());
            }
            
            @NotNull
            public ListenableFuture<StatEntry> reload(@NotNull final PlayerBoardType key, @NotNull final StatEntry oldValue) {
                if (TopManager.this.shutdown) {
                    return (ListenableFuture<StatEntry>)Futures.immediateFuture((Object)oldValue);
                }
                if (TopManager.this.plugin.isShuttingDown() || System.currentTimeMillis() - TopManager.this.statEntryLastRefresh.getOrDefault(key, 0L) < Math.max(TopManager.this.cacheTime() * 1.5, 5000.0)) {
                    return (ListenableFuture<StatEntry>)Futures.immediateFuture((Object)oldValue);
                }
                final ListenableFutureTask<StatEntry> task = (ListenableFutureTask<StatEntry>)ListenableFutureTask.create(() -> {
                    TopManager.this.statEntryLastRefresh.put(key, System.currentTimeMillis());
                    return TopManager.this.plugin.getCache().getStatEntry(key.getPlayer(), key.getBoard(), key.getType());
                });
                if (TopManager.this.plugin.isShuttingDown()) {
                    return (ListenableFuture<StatEntry>)Futures.immediateFuture((Object)oldValue);
                }
                TopManager.this.fetchService.execute((Runnable)task);
                return (ListenableFuture<StatEntry>)task;
            }
        });
        this.boardSizeLastRefresh = new HashMap<String, Long>();
        this.boardSizeCache = (LoadingCache<String, Integer>)CacheBuilder.newBuilder().expireAfterAccess(24L, TimeUnit.HOURS).refreshAfterWrite(1L, TimeUnit.SECONDS).maximumSize(10000L).removalListener(notification -> {
            if (this.shutdown) {
                return;
            }
            if (!notification.getCause().equals((Object)RemovalCause.REPLACED)) {
                this.boardSizeLastRefresh.remove(notification.getKey());
            }
        }).build((CacheLoader)new CacheLoader<String, Integer>() {
            @NotNull
            public Integer load(@NotNull final String key) {
                return TopManager.this.plugin.getCache().getBoardSize(key);
            }
            
            @NotNull
            public ListenableFuture<Integer> reload(@NotNull final String key, @NotNull final Integer oldValue) {
                if (TopManager.this.shutdown) {
                    return (ListenableFuture<Integer>)Futures.immediateFuture((Object)oldValue);
                }
                if (TopManager.this.plugin.isShuttingDown() || System.currentTimeMillis() - TopManager.this.boardSizeLastRefresh.getOrDefault(key, 0L) < Math.max(TopManager.this.cacheTime() * 2, 5000)) {
                    return (ListenableFuture<Integer>)Futures.immediateFuture((Object)oldValue);
                }
                final ListenableFutureTask<Integer> task = (ListenableFutureTask<Integer>)ListenableFutureTask.create(() -> {
                    TopManager.this.boardSizeLastRefresh.put(key, System.currentTimeMillis());
                    return Integer.valueOf(TopManager.this.plugin.getCache().getBoardSize(key));
                });
                if (TopManager.this.plugin.isShuttingDown()) {
                    return (ListenableFuture<Integer>)Futures.immediateFuture((Object)oldValue);
                }
                TopManager.this.fetchService.execute((Runnable)task);
                return (ListenableFuture<Integer>)task;
            }
        });
        this.lastGetBoard = 0L;
        this.rolling = new CopyOnWriteArrayList<Integer>();
        this.lastResetCache = (LoadingCache<BoardType, Long>)CacheBuilder.newBuilder().expireAfterAccess(12L, TimeUnit.HOURS).refreshAfterWrite(30L, TimeUnit.SECONDS).build((CacheLoader)new CacheLoader<BoardType, Long>() {
            @NotNull
            public Long load(@NotNull final BoardType key) {
                final long start = System.nanoTime();
                final long lastReset = TopManager.this.plugin.getCache().getLastReset(key.getBoard(), key.getType()) / 1000L;
                final long took = System.nanoTime() - start;
                final long tookms = took / 1000000L;
                if (tookms > 500L) {
                    Debug.info("lastReset fetch took " + tookms + "ms");
                }
                return lastReset;
            }
        });
        this.extraCache = new HashMap<ExtraKey, Cached<String>>();
        this.lastLargeAverage = 0L;
        this.plugin = pl;
        final CacheMethod method = this.plugin.getCache().getMethod();
        final int t = (method instanceof MysqlMethod) ? Math.max(10, method.getMaxConnections()) : this.plugin.getAConfig().getInt("max-fetching-threads");
        final int keepAlive = this.plugin.getAConfig().getInt("fetching-thread-pool-keep-alive");
        (this.fetchService = new ThreadPoolExecutor(t, t, keepAlive, TimeUnit.MILLISECONDS, new ArrayBlockingQueue<Runnable>(1000000, true), ThreadFactoryProxy.getDefaultThreadFactory("AJLBFETCH"))).allowCoreThreadTimeOut(true);
        Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)this.plugin, () -> {
            this.rolling.add(this.getQueuedTasks() + this.getActiveFetchers());
            if (this.rolling.size() > 50) {
                this.rolling.remove(0);
            }
            return;
        }, 0L, 2L);
        this.boardCache = initialBoards;
    }
    
    public StatEntry getStat(final int position, final String board, final TimedType type) {
        final PositionBoardType key = new PositionBoardType(position, board, type);
        StatEntry cached = (StatEntry)this.positionCache.getIfPresent((Object)key);
        if (this.shutdown) {
            return StatEntry.loading(this.plugin, position, board, type);
        }
        if (cached == null) {
            if (!BlockingFetch.shouldBlock(this.plugin)) {
                if (!this.positionFetching.contains(key)) {
                    if (this.plugin.getAConfig().getBoolean("fetching-de-bug")) {
                        Debug.info("Starting fetch on " + key);
                    }
                    this.positionFetching.add(key);
                    if (this.fetchService != null) {
                        this.fetchService.submit(() -> {
                            this.positionCache.getUnchecked((Object)key);
                            this.positionFetching.remove(key);
                            if (this.plugin.getAConfig().getBoolean("fetching-de-bug")) {
                                Debug.info("Fetch finished on " + key);
                            }
                            return;
                        });
                    }
                }
                if (this.plugin.getAConfig().getBoolean("fetching-de-bug")) {
                    Debug.info("Returning loading for " + key);
                }
                this.cacheStatPosition(position, new BoardType(board, type), null);
                return StatEntry.loading(this.plugin, position, board, type);
            }
            cached = (StatEntry)this.positionCache.getUnchecked((Object)key);
        }
        this.cacheStatPosition(position, new BoardType(board, type), cached.playerID);
        return cached;
    }
    
    private void cacheStatPosition(final int position, final BoardType boardType, final UUID playerUUID) {
        for (final Map.Entry<UUID, Map<BoardType, Integer>> entry : this.positionPlayerCache.entrySet()) {
            if (entry.getKey().equals(playerUUID)) {
                continue;
            }
            entry.getValue().remove(boardType, position);
        }
        if (playerUUID == null) {
            return;
        }
        final Map<BoardType, Integer> newMap = this.positionPlayerCache.getOrDefault(playerUUID, new HashMap<BoardType, Integer>());
        newMap.put(boardType, position);
        this.positionPlayerCache.put(playerUUID, newMap);
    }
    
    public StatEntry getStatEntry(final OfflinePlayer player, final String board, final TimedType type) {
        final PlayerBoardType key = new PlayerBoardType(player, board, type);
        StatEntry cached = (StatEntry)this.statEntryCache.getIfPresent((Object)key);
        if (this.shutdown) {
            return StatEntry.loading(player, key.getBoardType());
        }
        if (cached == null) {
            if (!BlockingFetch.shouldBlock(this.plugin)) {
                this.fetchService.submit(() -> this.statEntryCache.getUnchecked((Object)key));
                return StatEntry.loading(player, key.getBoardType());
            }
            cached = (StatEntry)this.statEntryCache.getUnchecked((Object)key);
        }
        return cached;
    }
    
    public StatEntry getCachedStatEntry(final OfflinePlayer player, final String board, final TimedType type) {
        return this.getCachedStatEntry(player, board, type, true);
    }
    
    public StatEntry getCachedStatEntry(final OfflinePlayer player, final String board, final TimedType type, final boolean fetchIfAbsent) {
        final PlayerBoardType key = new PlayerBoardType(player, board, type);
        final StatEntry r = (StatEntry)this.statEntryCache.getIfPresent((Object)key);
        if (this.shutdown) {
            return r;
        }
        if (fetchIfAbsent && r == null) {
            this.fetchService.submit(() -> this.statEntryCache.getUnchecked((Object)key));
        }
        return r;
    }
    
    public StatEntry getCachedStat(final int position, final String board, final TimedType type) {
        return this.getCachedStat(new PositionBoardType(position, board, type));
    }
    
    public StatEntry getCachedStat(final PositionBoardType positionBoardType) {
        final StatEntry r = (StatEntry)this.positionCache.getIfPresent((Object)positionBoardType);
        if (this.shutdown) {
            return r;
        }
        if (r == null) {
            this.fetchService.submit(() -> this.positionCache.getUnchecked((Object)positionBoardType));
        }
        return r;
    }
    
    public int getBoardSize(final String board) {
        if (this.shutdown) {
            return 0;
        }
        Integer cached = (Integer)this.boardSizeCache.getIfPresent((Object)board);
        if (cached == null) {
            if (!BlockingFetch.shouldBlock(this.plugin)) {
                if (this.fetchService != null) {
                    this.fetchService.submit(() -> this.boardSizeCache.getUnchecked((Object)board));
                }
                return -2;
            }
            cached = (Integer)this.boardSizeCache.getUnchecked((Object)board);
        }
        return cached;
    }
    
    public List<String> getBoards() {
        if (this.shutdown) {
            return List.of();
        }
        if (this.boardCache != null) {
            if (System.currentTimeMillis() - this.lastGetBoard > this.cacheTime()) {
                this.lastGetBoard = System.currentTimeMillis();
                this.fetchBoardsAsync();
            }
            return this.boardCache;
        }
        if (BlockingFetch.shouldBlock(this.plugin)) {
            return this.fetchBoards();
        }
        if (this.plugin.getAConfig().getBoolean("fetching-de-bug")) {
            Debug.info("need to fetch boards");
        }
        this.fetchBoardsAsync();
        this.lastGetBoard = System.currentTimeMillis();
        return new ArrayList<String>();
    }
    
    public void fetchBoardsAsync() {
        if (this.shutdown) {
            return;
        }
        this.checkWrong();
        if (this.fetchService != null) {
            this.fetchService.submit(this::fetchBoards);
        }
    }
    
    public List<String> fetchBoards() {
        if (this.shutdown) {
            return List.of();
        }
        final int f = this.fetching.getAndIncrement();
        if (this.plugin.getAConfig().getBoolean("fetching-de-bug")) {
            Debug.info("Fetching (" + ((this.fetchService != null) ? Integer.valueOf(this.fetchService.getPoolSize()) : "0") + ") (boards): " + f);
        }
        this.boardCache = this.plugin.getCache().getBoards();
        if (this.plugin.getAConfig().getBoolean("fetching-de-bug")) {
            Debug.info("Finished fetching boards");
        }
        this.removeFetching();
        return this.boardCache;
    }
    
    private void removeFetching() {
        this.fetching.decrementAndGet();
    }
    
    public int getFetching() {
        if (this.shutdown) {
            return 0;
        }
        return this.fetching.get();
    }
    
    public int getFetchingAverage() {
        if (this.shutdown) {
            return 0;
        }
        final List<Integer> snap = new ArrayList<Integer>(this.rolling);
        if (snap.isEmpty()) {
            return 0;
        }
        int sum = 0;
        for (final Integer n : snap) {
            if (n == null) {
                break;
            }
            sum += n;
        }
        return sum / snap.size();
    }
    
    public long getLastReset(final String board, final TimedType type) {
        return (long)this.lastResetCache.getUnchecked((Object)new BoardType(board, type));
    }
    
    public String getExtra(final UUID id, final String placeholder) {
        final ExtraKey key = new ExtraKey(id, placeholder);
        final Cached<String> cached = this.extraCache.get(key);
        if (cached != null) {
            if (System.currentTimeMillis() - cached.getLastGet() > this.cacheTime()) {
                cached.setLastGet(System.currentTimeMillis());
                this.fetchExtraAsync(id, placeholder);
            }
            return cached.getThing();
        }
        if (BlockingFetch.shouldBlock(this.plugin)) {
            return this.fetchExtra(id, placeholder);
        }
        this.extraCache.put(key, new Cached<String>(System.currentTimeMillis(), this.plugin.getMessages().getRawString("loading.text", new String[0])));
        this.fetchExtraAsync(id, placeholder);
        return this.plugin.getMessages().getRawString("loading.text", new String[0]);
    }
    
    public String fetchExtra(final UUID id, final String placeholder) {
        final String value = this.plugin.getExtraManager().getExtra(id, placeholder);
        if (this.shutdown) {
            return value;
        }
        this.extraCache.put(new ExtraKey(id, placeholder), new Cached<String>(System.currentTimeMillis(), value));
        return value;
    }
    
    public void fetchExtraAsync(final UUID id, final String placeholder) {
        if (this.shutdown) {
            return;
        }
        this.fetchService.submit(() -> this.fetchExtra(id, placeholder));
    }
    
    public String getCachedExtra(final UUID id, final String placeholder) {
        final Cached<String> r = this.extraCache.get(new ExtraKey(id, placeholder));
        if (r == null) {
            this.fetchExtraAsync(id, placeholder);
            return null;
        }
        return r.getThing();
    }
    
    public StatEntry getRelative(final OfflinePlayer player, final int difference, final String board, final TimedType type) {
        final StatEntry playerStatEntry = this.getCachedStatEntry(player, board, type);
        if (this.shutdown) {
            return StatEntry.loading(this.plugin, board, type);
        }
        if (playerStatEntry == null || !playerStatEntry.hasPlayer()) {
            return StatEntry.loading(this.plugin, board, type);
        }
        final int position = playerStatEntry.getPosition() + difference;
        if (position < 1) {
            return StatEntry.noRelData(this.plugin, position, board, type);
        }
        return this.getStat(position, board, type);
    }
    
    private void checkWrong() {
        if (this.shutdown) {
            return;
        }
        if (this.fetching.get() > 5000) {
            this.plugin.getLogger().warning("Something might be going wrong, printing some useful info");
            Thread.dumpStack();
        }
    }
    
    public int cacheTime() {
        final boolean recentLargeAverage = System.currentTimeMillis() - this.lastLargeAverage < 30000L;
        int r = recentLargeAverage ? 5000 : 1000;
        final int fetchingAverage = this.getFetchingAverage();
        if (fetchingAverage == Integer.MAX_VALUE) {
            return r;
        }
        final int activeFetchers = this.getActiveFetchers();
        final int totalTasks = activeFetchers + this.getQueuedTasks();
        if (!recentLargeAverage) {
            if (fetchingAverage == 0 && activeFetchers == 0) {
                return 500;
            }
            if (fetchingAverage > 0) {
                r = 2000;
            }
            if (fetchingAverage >= 2) {
                r = 5000;
            }
        }
        if ((fetchingAverage >= 5 || totalTasks > 25) && activeFetchers > 0) {
            r = 10000;
        }
        if ((fetchingAverage > 10 || totalTasks > 59) && activeFetchers > 0) {
            r = 15000;
        }
        if ((fetchingAverage > 20 || totalTasks > 75) && activeFetchers > 0) {
            r = 30000;
        }
        if ((fetchingAverage > 30 || totalTasks > 100) && activeFetchers > 0) {
            r = 60000;
        }
        if (fetchingAverage > 50 || totalTasks > 125) {
            this.lastLargeAverage = System.currentTimeMillis();
            if (activeFetchers > 0) {
                r = 120000;
            }
        }
        if ((fetchingAverage > 100 || totalTasks > 150) && activeFetchers > 0) {
            r = 180000;
        }
        if ((fetchingAverage > 300 || totalTasks > 175) && activeFetchers > 0) {
            r = 3600000;
        }
        if ((fetchingAverage > 400 || totalTasks > 200) && activeFetchers > 0) {
            r = 7200000;
        }
        return r;
    }
    
    public List<Integer> getRolling() {
        if (this.shutdown) {
            return List.of();
        }
        return this.rolling;
    }
    
    public int getActiveFetchers() {
        if (this.shutdown) {
            return 0;
        }
        return this.fetchService.getActiveCount();
    }
    
    public int getMaxFetchers() {
        if (this.shutdown) {
            return 0;
        }
        return this.fetchService.getMaximumPoolSize();
    }
    
    public int getQueuedTasks() {
        if (this.shutdown) {
            return 0;
        }
        return this.fetchService.getQueue().size();
    }
    
    public int getWorkers() {
        if (this.shutdown) {
            return 0;
        }
        return this.fetchService.getPoolSize();
    }
    
    public boolean boardExists(final String board) {
        final boolean result = this.getBoards().contains(board);
        if (this.plugin.getAConfig().getBoolean("fetching-de-bug")) {
            Debug.info("Checking " + board + ": " + result);
        }
        if (!result && this.plugin.getAConfig().getBoolean("fetching-de-bug")) {
            Debug.info("Boards: " + String.join(", ", this.getBoards()));
        }
        return result;
    }
    
    public Future<?> submit(final Runnable task) {
        if (this.shutdown) {
            return CompletableFuture.completedFuture(Void.TYPE);
        }
        return this.fetchService.submit(task);
    }
}
