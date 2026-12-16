// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.profile;

import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import org.bukkit.scheduler.BukkitTask;

public class ProfileFetcher
{
    private static ProfileFetchThread PROFILE_THREAD;
    private static BukkitTask THREAD_TASK;
    
    ProfileFetcher() {
    }
    
    public static void fetch(final String name, @Nullable final ProfileFetchHandler handler) {
        Preconditions.checkNotNull((Object)name);
        if (ProfileFetcher.PROFILE_THREAD == null) {
            initThread();
        }
        ProfileFetcher.PROFILE_THREAD.fetch(name, handler);
    }
    
    public static void fetchForced(final String name, final ProfileFetchHandler handler) {
        Preconditions.checkNotNull((Object)name);
        if (ProfileFetcher.PROFILE_THREAD == null) {
            initThread();
        }
        ProfileFetcher.PROFILE_THREAD.fetchForced(name, handler);
    }
    
    private static void initThread() {
        if (ProfileFetcher.THREAD_TASK != null) {
            ProfileFetcher.THREAD_TASK.cancel();
        }
        ProfileFetcher.PROFILE_THREAD = new ProfileFetchThread();
        ProfileFetcher.THREAD_TASK = Bukkit.getScheduler().runTaskTimerAsynchronously(CitizensAPI.getPlugin(), (Runnable)ProfileFetcher.PROFILE_THREAD, 21L, 20L);
    }
    
    public static void reset() {
        initThread();
    }
    
    public static void shutdown() {
        if (ProfileFetcher.THREAD_TASK != null) {
            ProfileFetcher.THREAD_TASK.cancel();
            ProfileFetcher.THREAD_TASK = null;
        }
    }
}
