// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.session;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.google.common.util.concurrent.MoreExecutors;
import com.sk89q.worldedit.util.concurrency.EvenMoreExecutors;
import com.sk89q.worldedit.event.platform.SessionIdleEvent;
import com.sk89q.worldedit.util.eventbus.Subscribe;
import com.sk89q.worldedit.session.storage.JsonFileSessionStore;
import java.io.File;
import com.sk89q.worldedit.event.platform.ConfigurationLoadEvent;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.sk89q.worldedit.command.tool.InvalidToolBindException;
import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.world.item.ItemTypes;
import com.sk89q.worldedit.command.tool.Tool;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extension.platform.Locatable;
import com.sk89q.worldedit.world.gamemode.GameModes;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.session.request.Request;
import java.io.IOException;
import javax.annotation.Nullable;
import java.util.Iterator;
import com.sk89q.worldedit.LocalSession;
import java.util.TimerTask;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.session.storage.VoidStore;
import java.util.HashMap;
import com.sk89q.worldedit.session.storage.SessionStore;
import java.util.UUID;
import java.util.Map;
import com.sk89q.worldedit.WorldEdit;
import java.util.Timer;
import org.apache.logging.log4j.Logger;
import com.google.common.util.concurrent.ListeningExecutorService;

public class SessionManager
{
    public static int EXPIRATION_GRACE;
    private static final int FLUSH_PERIOD = 30000;
    private static final ListeningExecutorService executorService;
    private static final Logger LOGGER;
    private final Timer timer;
    private final WorldEdit worldEdit;
    private final Map<UUID, SessionHolder> sessions;
    private SessionStore store;
    
    public SessionManager(final WorldEdit worldEdit) {
        this.timer = new Timer("WorldEdit Session Manager");
        this.sessions = new HashMap<UUID, SessionHolder>();
        this.store = new VoidStore();
        Preconditions.checkNotNull((Object)worldEdit);
        this.worldEdit = worldEdit;
        worldEdit.getEventBus().register(this);
        this.timer.schedule(new SessionTracker(), 30000L, 30000L);
    }
    
    public synchronized boolean contains(final SessionOwner owner) {
        Preconditions.checkNotNull((Object)owner);
        return this.sessions.containsKey(this.getKey(owner));
    }
    
    @Nullable
    public synchronized LocalSession findByName(final String name) {
        Preconditions.checkNotNull((Object)name);
        for (final SessionHolder holder : this.sessions.values()) {
            final String test = holder.key.getName();
            if (name.equals(test)) {
                return holder.session;
            }
        }
        return null;
    }
    
    @Nullable
    public synchronized LocalSession getIfPresent(final SessionOwner owner) {
        Preconditions.checkNotNull((Object)owner);
        final SessionHolder stored = this.sessions.get(this.getKey(owner));
        if (stored != null) {
            if (stored.sessionIdle && stored.key.isActive()) {
                stored.sessionIdle = false;
            }
            return stored.session;
        }
        return null;
    }
    
    public synchronized LocalSession get(final SessionOwner owner) {
        Preconditions.checkNotNull((Object)owner);
        LocalSession session = this.getIfPresent(owner);
        final LocalConfiguration config = this.worldEdit.getConfiguration();
        final SessionKey sessionKey = owner.getSessionKey();
        if (session == null) {
            try {
                session = this.store.load(this.getKey(sessionKey));
                session.postLoad();
            }
            catch (final IOException e) {
                SessionManager.LOGGER.warn("Failed to load saved session", (Throwable)e);
                session = new LocalSession();
            }
            Request.request().setSession(session);
            session.setConfiguration(config);
            session.setBlockChangeLimit(config.defaultChangeLimit);
            session.setTimeout(config.calculationTimeout);
            this.sessions.put(this.getKey(owner), new SessionHolder(sessionKey, session));
        }
        if (this.shouldBoundLimit(owner, "worldedit.limit.unrestricted", session.getBlockChangeLimit(), config.maxChangeLimit)) {
            session.setBlockChangeLimit(config.maxChangeLimit);
        }
        if (this.shouldBoundLimit(owner, "worldedit.timeout.unrestricted", session.getTimeout(), config.maxCalculationTimeout)) {
            session.setTimeout(config.maxCalculationTimeout);
        }
        session.setUseInventory(config.useInventory && (!config.useInventoryOverride || (!owner.hasPermission("worldedit.inventory.unrestricted") && (!config.useInventoryCreativeOverride || (owner instanceof Player && ((Player)owner).getGameMode() != GameModes.CREATIVE)))));
        if (!(owner instanceof Locatable)) {
            session.setPlaceAtPos1(true);
        }
        return session;
    }
    
    private boolean shouldBoundLimit(final SessionOwner owner, final String permission, final int currentLimit, final int maxLimit) {
        return maxLimit > -1 && (currentLimit < 0 || currentLimit > maxLimit) && !owner.hasPermission(permission);
    }
    
    private void setDefaultWand(final String sessionItem, final String configItem, final LocalSession session, final Tool wand) throws InvalidToolBindException {
        ItemType wandItem = null;
        if (sessionItem != null) {
            wandItem = ItemTypes.get(sessionItem);
        }
        if (wandItem == null) {
            wandItem = ItemTypes.get(configItem);
        }
        if (wandItem != null) {
            session.setTool(wandItem, wand);
        }
    }
    
    private ListenableFuture<?> commit(final Map<SessionKey, LocalSession> sessions) {
        Preconditions.checkNotNull((Object)sessions);
        if (sessions.isEmpty()) {
            return (ListenableFuture<?>)Futures.immediateFuture((Object)sessions);
        }
        return (ListenableFuture<?>)SessionManager.executorService.submit(() -> {
            Exception exception = null;
            sessions.entrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Map.Entry<SessionKey, LocalSession> entry = iterator.next();
                final SessionKey key = entry.getKey();
                if (key.isPersistent()) {
                    try {
                        this.store.save(this.getKey(key), entry.getValue());
                    }
                    catch (final IOException e) {
                        SessionManager.LOGGER.warn("Failed to write session for UUID " + this.getKey(key), (Throwable)e);
                        exception = e;
                    }
                }
            }
            if (exception != null) {
                throw exception;
            }
            else {
                return sessions;
            }
        });
    }
    
    protected UUID getKey(final SessionOwner owner) {
        return this.getKey(owner.getSessionKey());
    }
    
    protected UUID getKey(final SessionKey key) {
        return key.getUniqueId();
    }
    
    public synchronized void remove(final SessionOwner owner) {
        Preconditions.checkNotNull((Object)owner);
        this.sessions.remove(this.getKey(owner));
    }
    
    public synchronized void unload() {
        this.clear();
        this.timer.cancel();
    }
    
    public synchronized void clear() {
        this.saveChangedSessions();
        this.sessions.clear();
    }
    
    private synchronized void saveChangedSessions() {
        final long now = System.currentTimeMillis();
        final Iterator<SessionHolder> it = this.sessions.values().iterator();
        final Map<SessionKey, LocalSession> saveQueue = new HashMap<SessionKey, LocalSession>();
        while (it.hasNext()) {
            final SessionHolder stored = it.next();
            if (stored.key.isActive()) {
                stored.lastActive = now;
                if (stored.session.compareAndResetDirty()) {
                    continue;
                }
                continue;
            }
            else {
                if (now - stored.lastActive <= SessionManager.EXPIRATION_GRACE) {
                    continue;
                }
                if (stored.session.compareAndResetDirty()) {
                    saveQueue.put(stored.key, stored.session);
                }
                it.remove();
            }
        }
        if (!saveQueue.isEmpty()) {
            this.commit(saveQueue);
        }
    }
    
    @Subscribe
    public void onConfigurationLoad(final ConfigurationLoadEvent event) {
        final LocalConfiguration config = event.getConfiguration();
        final File dir = new File(config.getWorkingDirectoryPath().toFile(), "sessions");
        this.store = new JsonFileSessionStore(dir);
    }
    
    @Subscribe
    public void onSessionIdle(final SessionIdleEvent event) {
        final SessionHolder holder = this.sessions.get(this.getKey(event.getKey()));
        if (holder != null && !holder.sessionIdle) {
            holder.sessionIdle = true;
            final LocalSession session = holder.session;
            session.onIdle();
        }
    }
    
    static {
        SessionManager.EXPIRATION_GRACE = 600000;
        executorService = MoreExecutors.listeningDecorator(EvenMoreExecutors.newBoundedCachedThreadPool(0, 1, 5, "WorldEdit Session Saver - %s"));
        LOGGER = LogManagerCompat.getLogger();
    }
    
    private static final class SessionHolder
    {
        private final SessionKey key;
        private final LocalSession session;
        private long lastActive;
        private boolean sessionIdle;
        
        private SessionHolder(final SessionKey key, final LocalSession session) {
            this.lastActive = System.currentTimeMillis();
            this.sessionIdle = false;
            this.key = key;
            this.session = session;
        }
    }
    
    private class SessionTracker extends TimerTask
    {
        @Override
        public void run() {
            synchronized (SessionManager.this) {
                SessionManager.this.saveChangedSessions();
            }
        }
    }
}
