// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.sync;

import java.util.function.Function;
import net.william278.husksync.util.Task;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;
import net.william278.husksync.data.DataSnapshot;
import net.william278.husksync.user.User;
import net.william278.husksync.user.OnlineUser;
import net.william278.husksync.api.HuskSyncAPI;
import net.william278.husksync.libraries.annotations.ApiStatus;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public abstract class DataSyncer
{
    private static final long BASE_LISTEN_ATTEMPTS = 16L;
    private static final long LISTEN_DELAY = 10L;
    protected final HuskSync plugin;
    private final long maxListenAttempts;
    
    @ApiStatus.Internal
    protected DataSyncer(@NotNull final HuskSync plugin) {
        this.plugin = plugin;
        this.maxListenAttempts = this.getMaxListenAttempts();
    }
    
    public DataSyncer(@NotNull final HuskSyncAPI api) {
        this(api.getPlugin());
    }
    
    public void initialize() {
    }
    
    public void terminate() {
    }
    
    public abstract void setUserData(@NotNull final OnlineUser p0);
    
    public abstract void saveUserData(@NotNull final OnlineUser p0);
    
    private long getMaxListenAttempts() {
        return 16L + Math.max(100, this.plugin.getSettings().getNetworkLatencyMilliseconds()) / 1000 * 20 / 10L;
    }
    
    @ApiStatus.Internal
    protected void setUserFromDatabase(@NotNull final OnlineUser user) {
        this.plugin.getDatabase().getLatestSnapshot(user).ifPresentOrElse(snapshot -> user.applySnapshot(snapshot, DataSnapshot.UpdateCause.SYNCHRONIZED), () -> user.completeSync(true, DataSnapshot.UpdateCause.NEW_USER, this.plugin));
    }
    
    @ApiStatus.Internal
    protected void listenForRedisData(@NotNull final OnlineUser user, @NotNull final Supplier<Boolean> completionSupplier) {
        final AtomicLong timesRun = new AtomicLong(0L);
        final AtomicReference<Task.Repeating> task = new AtomicReference<Task.Repeating>();
        final Runnable runnable = () -> {
            if (user.isOffline()) {
                task.get().cancel();
                return;
            }
            else if (this.plugin.isDisabling() || timesRun.getAndIncrement() > this.maxListenAttempts) {
                task.get().cancel();
                this.plugin.debug(String.format("[%s] Redis timed out after %s attempts; setting from database", user.getUsername(), timesRun.get()), new Throwable[0]);
                this.setUserFromDatabase(user);
                return;
            }
            else {
                if (completionSupplier.get()) {
                    task.get().cancel();
                }
                return;
            }
        };
        task.set(this.plugin.getRepeatingTask(runnable, 10L));
        task.get().run();
    }
    
    public enum Mode
    {
        LOCKSTEP((Function<HuskSync, ? extends DataSyncer>)LockstepDataSyncer::new), 
        DELAY((Function<HuskSync, ? extends DataSyncer>)DelayDataSyncer::new);
        
        private final Function<HuskSync, ? extends DataSyncer> supplier;
        
        private Mode(final Function<HuskSync, ? extends DataSyncer> supplier) {
            this.supplier = supplier;
        }
        
        @NotNull
        public DataSyncer create(@NotNull final HuskSync plugin) {
            return (DataSyncer)this.supplier.apply(plugin);
        }
    }
}
