// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session;

import java.util.UUID;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import com.sk89q.worldguard.session.handler.WaterBreathing;
import com.sk89q.worldguard.session.handler.GodMode;
import com.sk89q.worldguard.session.handler.WeatherLockFlag;
import com.sk89q.worldguard.session.handler.TimeLockFlag;
import com.sk89q.worldguard.session.handler.InvincibilityFlag;
import com.sk89q.worldguard.session.handler.GameModeFlag;
import com.sk89q.worldguard.session.handler.GreetingFlag;
import com.sk89q.worldguard.session.handler.FarewellFlag;
import com.sk89q.worldguard.session.handler.ExitFlag;
import com.sk89q.worldguard.session.handler.EntryFlag;
import com.sk89q.worldguard.session.handler.NotifyExitFlag;
import com.sk89q.worldguard.session.handler.NotifyEntryFlag;
import com.sk89q.worldguard.session.handler.FeedFlag;
import com.sk89q.worldguard.session.handler.HealFlag;
import java.util.Iterator;
import com.google.common.base.Preconditions;
import java.util.logging.Level;
import com.sk89q.worldguard.WorldGuard;
import javax.annotation.Nullable;
import java.util.Collection;
import java.util.LinkedList;
import java.util.HashMap;
import com.google.common.cache.CacheLoader;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import java.util.List;
import com.sk89q.worldguard.session.handler.Handler;
import java.util.Map;
import com.google.common.cache.LoadingCache;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldedit.world.World;
import java.util.function.BiPredicate;

public abstract class AbstractSessionManager implements SessionManager
{
    public static final int RUN_DELAY = 20;
    public static final long SESSION_LIFETIME = 10L;
    private static final BiPredicate<World, LocalPlayer> BYPASS_PERMISSION_TEST;
    private final LoadingCache<WorldPlayerTuple, Boolean> bypassCache;
    private final LoadingCache<CacheKey, Session> sessions;
    private boolean hasCustom;
    private Map<Handler.Factory<? extends Handler>, Handler.Factory<? extends Handler>> wrappedHandlers;
    private List<Handler.Factory<? extends Handler>> handlers;
    private static final List<Handler.Factory<? extends Handler>> defaultHandlers;
    
    protected AbstractSessionManager() {
        this.bypassCache = (LoadingCache<WorldPlayerTuple, Boolean>)CacheBuilder.newBuilder().maximumSize(1000L).expireAfterWrite(2L, TimeUnit.SECONDS).build(CacheLoader.from(tuple -> AbstractSessionManager.BYPASS_PERMISSION_TEST.test(tuple.getWorld(), tuple.getPlayer())));
        this.sessions = (LoadingCache<CacheKey, Session>)CacheBuilder.newBuilder().expireAfterAccess(10L, TimeUnit.MINUTES).build(CacheLoader.from(key -> this.createSession(key.playerRef.get())));
        this.hasCustom = false;
        this.wrappedHandlers = new HashMap<Handler.Factory<? extends Handler>, Handler.Factory<? extends Handler>>();
        (this.handlers = new LinkedList<Handler.Factory<? extends Handler>>()).addAll(AbstractSessionManager.defaultHandlers);
    }
    
    @Override
    public boolean customHandlersRegistered() {
        return this.hasCustom;
    }
    
    protected Handler.Factory<? extends Handler> wrapForRegistration(final Handler.Factory<? extends Handler> factory) {
        return factory;
    }
    
    @Override
    public boolean registerHandler(final Handler.Factory<? extends Handler> factory, @Nullable final Handler.Factory<? extends Handler> after) {
        if (factory == null) {
            return false;
        }
        WorldGuard.logger.log(Level.INFO, "Registering session handler " + factory.getClass().getEnclosingClass().getName());
        this.hasCustom = true;
        final Handler.Factory<? extends Handler> wrappedFactory = this.wrapForRegistration(factory);
        if (after == null) {
            this.handlers.add(wrappedFactory);
        }
        else {
            final Handler.Factory<? extends Handler> wrappedAfter = this.wrappedHandlers.get(after);
            final int index = this.handlers.indexOf((wrappedAfter != null) ? wrappedAfter : after);
            if (index == -1) {
                return false;
            }
            this.handlers.add(index, factory);
        }
        this.wrappedHandlers.put(factory, wrappedFactory);
        return true;
    }
    
    @Override
    public boolean unregisterHandler(Handler.Factory<? extends Handler> factory) {
        if (AbstractSessionManager.defaultHandlers.contains(factory)) {
            WorldGuard.logger.log(Level.WARNING, "Someone is unregistering a default WorldGuard handler: " + factory.getClass().getEnclosingClass().getName() + ". This may cause parts of WorldGuard to stop functioning");
        }
        else {
            WorldGuard.logger.log(Level.INFO, "Unregistering session handler " + factory.getClass().getEnclosingClass().getName());
            factory = this.wrappedHandlers.remove(factory);
        }
        return this.handlers.remove(factory);
    }
    
    @Override
    public boolean hasBypass(final LocalPlayer player, final World world) {
        final Session sess = this.getIfPresent(player);
        if (sess == null || sess.hasBypassDisabled()) {
            return false;
        }
        if (WorldGuard.getInstance().getPlatform().getGlobalStateManager().disablePermissionCache) {
            return AbstractSessionManager.BYPASS_PERMISSION_TEST.test(world, player);
        }
        return (boolean)this.bypassCache.getUnchecked((Object)new WorldPlayerTuple(world, player));
    }
    
    @Override
    public void resetState(final LocalPlayer player) {
        Preconditions.checkNotNull((Object)player, (Object)"player");
        final Session session = (Session)this.sessions.getIfPresent((Object)new CacheKey(player));
        if (session != null) {
            session.resetState(player);
        }
    }
    
    @Nullable
    @Override
    public Session getIfPresent(final LocalPlayer player) {
        return (Session)this.sessions.getIfPresent((Object)new CacheKey(player));
    }
    
    @Override
    public Session get(final LocalPlayer player) {
        return (Session)this.sessions.getUnchecked((Object)new CacheKey(player));
    }
    
    @Override
    public Session createSession(final LocalPlayer player) {
        final Session session = new Session(this);
        for (final Handler.Factory<? extends Handler> factory : this.handlers) {
            session.register((Handler)factory.create(session));
        }
        session.initialize(player);
        return session;
    }
    
    static {
        BYPASS_PERMISSION_TEST = ((world, player) -> player.hasPermission("worldguard.region.bypass." + world.getName()));
        defaultHandlers = new LinkedList<Handler.Factory<? extends Handler>>();
        final Handler.Factory<?>[] factories = { HealFlag.FACTORY, FeedFlag.FACTORY, NotifyEntryFlag.FACTORY, NotifyExitFlag.FACTORY, EntryFlag.FACTORY, ExitFlag.FACTORY, FarewellFlag.FACTORY, GreetingFlag.FACTORY, GameModeFlag.FACTORY, InvincibilityFlag.FACTORY, TimeLockFlag.FACTORY, WeatherLockFlag.FACTORY, GodMode.FACTORY, WaterBreathing.FACTORY };
        AbstractSessionManager.defaultHandlers.addAll((Collection<? extends Handler.Factory<? extends Handler>>)Arrays.asList(factories));
    }
    
    protected static final class CacheKey
    {
        final WeakReference<LocalPlayer> playerRef;
        final UUID uuid;
        
        CacheKey(final LocalPlayer player) {
            this.playerRef = new WeakReference<LocalPlayer>(player);
            this.uuid = player.getUniqueId();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final CacheKey cacheKey = (CacheKey)o;
            return this.uuid.equals(cacheKey.uuid);
        }
        
        @Override
        public int hashCode() {
            return this.uuid.hashCode();
        }
    }
}
