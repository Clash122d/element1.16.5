// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.displays.lpcontext;

import us.ajg0702.leaderboards.Debug;
import us.ajg0702.leaderboards.boards.TimedType;
import java.util.Locale;
import java.util.Collection;
import net.luckperms.api.context.ImmutableContextSet;
import java.util.Iterator;
import org.bukkit.OfflinePlayer;
import net.luckperms.api.context.ContextConsumer;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import org.jetbrains.annotations.NotNull;
import com.google.common.cache.CacheLoader;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import java.util.ArrayList;
import net.luckperms.api.context.ContextSet;
import us.ajg0702.leaderboards.boards.keys.PlayerBoardType;
import com.google.common.cache.LoadingCache;
import us.ajg0702.leaderboards.boards.keys.BoardType;
import java.util.List;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import org.bukkit.entity.Player;
import net.luckperms.api.context.ContextCalculator;

public class PositionContext implements ContextCalculator<Player>
{
    private final LeaderboardPlugin plugin;
    List<BoardType> contextBoardTypes;
    LoadingCache<PlayerBoardType, Integer> positionCache;
    private ContextSet potentialContexts;
    
    public PositionContext(final LeaderboardPlugin leaderboardPlugin) {
        this.contextBoardTypes = new ArrayList<BoardType>();
        this.positionCache = (LoadingCache<PlayerBoardType, Integer>)CacheBuilder.newBuilder().expireAfterAccess(2L, TimeUnit.HOURS).refreshAfterWrite(60L, TimeUnit.SECONDS).maximumSize(10000L).build((CacheLoader)new CacheLoader<PlayerBoardType, Integer>() {
            @NotNull
            public Integer load(@NotNull final PlayerBoardType key) {
                return PositionContext.this.plugin.getTopManager().getStatEntry(key.getPlayer(), key.getBoard(), key.getType()).getPosition();
            }
            
            @NotNull
            public ListenableFuture<Integer> reload(@NotNull final PlayerBoardType key, @NotNull final Integer oldValue) {
                if (PositionContext.this.plugin.isShuttingDown()) {
                    return (ListenableFuture<Integer>)Futures.immediateFuture((Object)oldValue);
                }
                if (PositionContext.this.plugin.getTopManager().getQueuedTasks() + PositionContext.this.plugin.getTopManager().getActiveFetchers() > 50 || PositionContext.this.plugin.getTopManager().getFetchingAverage() > 75) {
                    return (ListenableFuture<Integer>)Futures.immediateFuture((Object)oldValue);
                }
                final ListenableFutureTask<Integer> task = (ListenableFutureTask<Integer>)ListenableFutureTask.create(() -> PositionContext.this.plugin.getTopManager().getStatEntry(key.getPlayer(), key.getBoard(), key.getType()).getPosition());
                if (PositionContext.this.plugin.isShuttingDown()) {
                    return (ListenableFuture<Integer>)Futures.immediateFuture((Object)oldValue);
                }
                PositionContext.this.plugin.getTopManager().submit((Runnable)task);
                return (ListenableFuture<Integer>)task;
            }
        });
        this.plugin = leaderboardPlugin;
        this.calculatePotentialContexts();
    }
    
    public void calculate(final Player target, final ContextConsumer consumer) {
        for (BoardType contextBoardType : this.contextBoardTypes) {
            consumer.accept("ajlb_pos_" + contextBoardType.getBoard() + "_" + contextBoardType.getType().lowerName(), "" + this.positionCache.getUnchecked((Object)new PlayerBoardType((OfflinePlayer)target, contextBoardType.getBoard(), contextBoardType.getType())));
        }
    }
    
    public ContextSet estimatePotentialContexts() {
        return this.potentialContexts;
    }
    
    public void calculatePotentialContexts() {
        final ImmutableContextSet.Builder builder = ImmutableContextSet.builder();
        for (BoardType contextBoardType : this.contextBoardTypes) {
            for (int i = 1; i <= 10; ++i) {
                builder.add("ajlb_pos_" + contextBoardType.getBoard() + "_" + contextBoardType.getType().lowerName(), "" + i);
            }
        }
        this.potentialContexts = (ContextSet)builder.build();
    }
    
    public void reloadConfig() {
        this.contextBoardTypes.clear();
        if (this.plugin.getAConfig().getStringList("only-register-lpc-for").isEmpty()) {
            this.plugin.getLogger().warning("Luckperms Contexts are enabled, but only-register-lpc-for has not been configured! Configuring only-register-lpc-for is strongly recommended to improve performance!");
            for (final String board : this.plugin.getTopManager().getBoards()) {
                this.contextBoardTypes.addAll(this.allBoardTypes(board));
            }
        }
        else {
            final List<String> btRaws = this.plugin.getAConfig().getStringList("only-register-lpc-for");
            for (String board2 : btRaws) {
                final String btRaw = board2;
                if (board2.contains(":")) {
                    final int colonPosition = board2.lastIndexOf(":");
                    board2 = board2.substring(0, colonPosition);
                    final String typeRaw = btRaw.substring(colonPosition + 1).toUpperCase(Locale.ROOT);
                    try {
                        final TimedType type = TimedType.valueOf(typeRaw);
                        this.contextBoardTypes.add(new BoardType(board2, type));
                    }
                    catch (final IllegalArgumentException e) {
                        Debug.info("[Context filter] Assuming" + btRaw + " is a board name! (the stuff after colon is not a timed type: '" + typeRaw);
                        this.contextBoardTypes.addAll(this.allBoardTypes(btRaw));
                    }
                }
                else {
                    this.contextBoardTypes.addAll(this.allBoardTypes(board2));
                }
            }
        }
        this.calculatePotentialContexts();
    }
    
    private List<BoardType> allBoardTypes(final String board) {
        final List<BoardType> r = new ArrayList<BoardType>();
        for (final TimedType type : TimedType.values()) {
            r.add(new BoardType(board, type));
        }
        return r;
    }
}
